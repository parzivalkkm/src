// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionChecker.java

package soot.jimple.toolkits.base;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.tagkit.SourceLnPosTag;
import soot.tagkit.ThrowCreatedByCompilerTag;
import soot.util.Chain;
import soot.util.NumberedString;

// Referenced classes of package soot.jimple.toolkits.base:
//            ExceptionCheckerError, ExceptionCheckerErrorReporter

public class ExceptionChecker extends BodyTransformer
{

    public ExceptionChecker(ExceptionCheckerErrorReporter r)
    {
        reporter = r;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt s = (Stmt)u;
            if(s instanceof ThrowStmt)
                checkThrow(b, (ThrowStmt)s);
            else
            if(s instanceof InvokeStmt)
                checkInvoke(b, (InvokeStmt)s);
            else
            if(s instanceof AssignStmt)
            {
                Value rightOp = ((AssignStmt)s).getRightOp();
                if(rightOp instanceof InvokeExpr)
                    checkInvokeExpr(b, (InvokeExpr)rightOp, s);
            }
        } while(true);
    }

    protected void checkThrow(Body b, ThrowStmt ts)
    {
        RefType opType = (RefType)ts.getOp().getType();
        if(isThrowDeclared(b, opType.getSootClass()) || isThrowFromCompiler(ts) || isExceptionCaught(b, ts, opType))
            return;
        if(reporter != null)
            reporter.reportError(new ExceptionCheckerError(b.getMethod(), opType.getSootClass(), ts, (SourceLnPosTag)ts.getOpBox().getTag("SourceLnPosTag")));
    }

    protected boolean isThrowDeclared(Body b, SootClass throwClass)
    {
label0:
        {
            if(hierarchy == null)
                hierarchy = new FastHierarchy();
            SootClass sootClassRuntimeException = Scene.v().getSootClass("java.lang.RuntimeException");
            SootClass sootClassError = Scene.v().getSootClass("java.lang.Error");
            if(throwClass.equals(sootClassRuntimeException) || throwClass.equals(sootClassError) || hierarchy.isSubclass(throwClass, sootClassRuntimeException) || hierarchy.isSubclass(throwClass, sootClassError))
                return true;
            if(b.getMethod().throwsException(throwClass))
                return true;
            List exceptions = b.getMethod().getExceptionsUnsafe();
            if(exceptions == null)
                break label0;
            Iterator iterator = exceptions.iterator();
            SootClass nextEx;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                nextEx = (SootClass)iterator.next();
            } while(!hierarchy.isSubclass(throwClass, nextEx));
            return true;
        }
        return false;
    }

    protected boolean isThrowFromCompiler(ThrowStmt ts)
    {
        return ts.hasTag("ThrowCreatedByCompilerTag");
    }

    protected boolean isExceptionCaught(Body b, Stmt s, RefType throwType)
    {
        if(hierarchy == null)
            hierarchy = new FastHierarchy();
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext();)
        {
            Trap trap = (Trap)iterator.next();
            RefType type = trap.getException().getType();
            if((type.equals(throwType) || hierarchy.isSubclass(throwType.getSootClass(), type.getSootClass())) && isThrowInStmtRange(b, (Stmt)trap.getBeginUnit(), (Stmt)trap.getEndUnit(), s))
                return true;
        }

        return false;
    }

    protected boolean isThrowInStmtRange(Body b, Stmt begin, Stmt end, Stmt s)
    {
        for(Iterator it = b.getUnits().iterator(begin, end); it.hasNext();)
        {
            Unit u = (Unit)it.next();
            if(u.equals(s))
                return true;
        }

        return false;
    }

    protected void checkInvoke(Body b, InvokeStmt is)
    {
        checkInvokeExpr(b, is.getInvokeExpr(), is);
    }

    private List getExceptionSpec(SootClass intrface, NumberedString sig)
    {
        SootMethod sm = intrface.getMethodUnsafe(sig);
        if(sm != null)
            return sm.getExceptions();
        sm = Scene.v().getSootClass(Scene.v().getObjectType().toString()).getMethodUnsafe(sig);
        if(sm != null && sm.getExceptionsUnsafe() == null)
            return Collections.emptyList();
        List result = sm != null ? ((List) (new ArrayList(sm.getExceptions()))) : null;
        Iterator iterator = intrface.getInterfaces().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass suprintr = (SootClass)iterator.next();
            List other = getExceptionSpec(suprintr, sig);
            if(other != null)
                if(result == null)
                    result = other;
                else
                    result.retainAll(other);
        } while(true);
        return result;
    }

    protected void checkInvokeExpr(Body b, InvokeExpr ie, Stmt s)
    {
        SootMethodRef methodRef = ie.getMethodRef();
        if("clone".equals(methodRef.name()) && methodRef.parameterTypes().isEmpty() && (ie instanceof InstanceInvokeExpr) && (((InstanceInvokeExpr)ie).getBase().getType() instanceof ArrayType))
            return;
        List exceptions = (ie instanceof InterfaceInvokeExpr) ? getExceptionSpec(methodRef.declaringClass(), methodRef.getSubSignature()) : ie.getMethod().getExceptionsUnsafe();
        if(exceptions != null)
        {
            Iterator iterator = exceptions.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootClass sc = (SootClass)iterator.next();
                if(!isThrowDeclared(b, sc) && !isExceptionCaught(b, s, sc.getType()) && reporter != null)
                    if(s instanceof InvokeStmt)
                        reporter.reportError(new ExceptionCheckerError(b.getMethod(), sc, s, (SourceLnPosTag)s.getTag("SourceLnPosTag")));
                    else
                    if(s instanceof AssignStmt)
                        reporter.reportError(new ExceptionCheckerError(b.getMethod(), sc, s, (SourceLnPosTag)((AssignStmt)s).getRightOpBox().getTag("SourceLnPosTag")));
            } while(true);
        }
    }

    protected final ExceptionCheckerErrorReporter reporter;
    protected FastHierarchy hierarchy;
}
