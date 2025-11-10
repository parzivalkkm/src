// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGapManager.java

package soot.jimple.infoflow.methodSummary.generator.gaps;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

// Referenced classes of package soot.jimple.infoflow.methodSummary.generator.gaps:
//            IGapManager

public abstract class AbstractGapManager
    implements IGapManager
{

    public AbstractGapManager()
    {
    }

    public boolean isLocalReferencedInGap(Local local)
    {
        Iterator iterator = getAllGapStmts().iterator();
        Stmt stmt;
label0:
        do
            if(iterator.hasNext())
            {
                stmt = (Stmt)iterator.next();
                Iterator iterator1 = stmt.getUseBoxes().iterator();
                ValueBox vb;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    vb = (ValueBox)iterator1.next();
                } while(vb.getValue() != local);
                return true;
            } else
            {
                return false;
            }
        while(!(stmt instanceof DefinitionStmt) || ((DefinitionStmt)stmt).getLeftOp() != local);
        return true;
    }

    public Set getGapDefinitionsForLocalDef(Local local)
    {
        Set res = null;
        Iterator iterator = getAllGapStmts().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Stmt stmt = (Stmt)iterator.next();
            if((stmt instanceof DefinitionStmt) && ((DefinitionStmt)stmt).getLeftOp() == local)
            {
                if(res == null)
                    res = new HashSet();
                res.add(getGapForCall(stmt));
            }
        } while(true);
        return res;
    }

    public Set getGapDefinitionsForLocalUse(Local local)
    {
        Set res = null;
        Iterator iterator = getAllGapStmts().iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            Stmt stmt = (Stmt)iterator.next();
            Iterator iterator1 = stmt.getUseBoxes().iterator();
            ValueBox vb;
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                vb = (ValueBox)iterator1.next();
            } while(vb.getValue() != local);
            if(res == null)
                res = new HashSet();
            res.add(getGapForCall(stmt));
        } while(true);
        return res;
    }

    public boolean needsGapConstruction(Stmt stmt, Abstraction abs, IInfoflowCFG icfg)
    {
        SootMethod targetMethod = stmt.getInvokeExpr().getMethod();
        if(!abs.isAbstractionActive())
            return false;
        if(targetMethod.isNative())
            return false;
        if(targetMethod.isConstructor() || targetMethod.isStaticInitializer())
            return false;
        if(abs.getSourceContext() != null && abs.getSourceContext().getStmt() == stmt)
            return false;
        if(!isValueUsedInStmt(stmt, abs))
            return false;
        SootMethod sm = (SootMethod)icfg.getMethodOf(stmt);
        Collection callees = icfg.getCalleesOfCallAt(stmt);
        if(callees != null && !callees.isEmpty() && (callees.size() != 1 || !callees.contains(sm) || !stmt.getInvokeExpr().getMethod().isAbstract()))
            return false;
        if(sm.getDeclaringClass().getName().equals("java.lang.System"))
            return false;
        return !targetMethod.getDeclaringClass().getName().startsWith("sun.");
    }

    protected boolean isValueUsedInStmt(Stmt stmt, Abstraction abs)
    {
        if(!stmt.containsInvokeExpr())
            return false;
        InvokeExpr iexpr = stmt.getInvokeExpr();
        for(int i = 0; i < iexpr.getArgCount(); i++)
            if(abs.getAccessPath().getPlainValue() == iexpr.getArg(i))
                return true;

        return (iexpr instanceof InstanceInvokeExpr) && ((InstanceInvokeExpr)iexpr).getBase() == abs.getAccessPath().getPlainValue();
    }
}
