// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThisInliner.java

package soot.jimple.toolkits.base;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalNameStandardizer;
import soot.shimple.ShimpleBody;
import soot.util.Chain;

public class ThisInliner extends BodyTransformer
{

    public ThisInliner()
    {
    }

    public void internalTransform(Body b, String phaseName, Map options)
    {
        if(!$assertionsDisabled && !(b instanceof JimpleBody) && !(b instanceof ShimpleBody))
            throw new AssertionError();
        if(!"<init>".equals(b.getMethod().getName()))
            return;
        InvokeStmt invokeStmt = getFirstSpecialInvoke(b);
        if(invokeStmt == null)
            return;
        SpecialInvokeExpr specInvokeExpr = (SpecialInvokeExpr)invokeStmt.getInvokeExpr();
        SootMethod specInvokeMethod = specInvokeExpr.getMethod();
        if(specInvokeMethod.getDeclaringClass().equals(b.getMethod().getDeclaringClass()))
        {
            Body specInvokeBody = specInvokeMethod.retrieveActiveBody();
            if(!$assertionsDisabled && b.getClass() != specInvokeBody.getClass())
                throw new AssertionError();
            HashMap oldLocalsToNew = new HashMap();
            Local l;
            Local newLocal;
            for(Iterator iterator = specInvokeBody.getLocals().iterator(); iterator.hasNext(); oldLocalsToNew.put(l, newLocal))
            {
                l = (Local)iterator.next();
                newLocal = (Local)l.clone();
                b.getLocals().add(newLocal);
            }

            Value origIdStmtLHS = findIdentityStmt(b).getLeftOp();
            HashMap oldStmtsToNew = new HashMap();
            Chain containerUnits = b.getUnits();
            Iterator iterator1 = specInvokeBody.getUnits().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit u = (Unit)iterator1.next();
                Stmt inlineeStmt = (Stmt)u;
                if(inlineeStmt instanceof IdentityStmt)
                {
                    IdentityStmt idStmt = (IdentityStmt)inlineeStmt;
                    Value rightOp = idStmt.getRightOp();
                    if(rightOp instanceof ThisRef)
                    {
                        Stmt newThis = Jimple.v().newAssignStmt((Value)oldLocalsToNew.get((Local)idStmt.getLeftOp()), origIdStmtLHS);
                        containerUnits.insertBefore(newThis, invokeStmt);
                        oldStmtsToNew.put(inlineeStmt, newThis);
                    } else
                    if(rightOp instanceof CaughtExceptionRef)
                    {
                        Stmt newInlinee = (Stmt)inlineeStmt.clone();
                        Iterator iterator3 = newInlinee.getUseAndDefBoxes().iterator();
                        do
                        {
                            if(!iterator3.hasNext())
                                break;
                            ValueBox vb = (ValueBox)iterator3.next();
                            Value val = vb.getValue();
                            if(val instanceof Local)
                                vb.setValue((Value)oldLocalsToNew.get((Local)val));
                        } while(true);
                        containerUnits.insertBefore(newInlinee, invokeStmt);
                        oldStmtsToNew.put(inlineeStmt, newInlinee);
                    } else
                    if(rightOp instanceof ParameterRef)
                    {
                        Stmt newParam = Jimple.v().newAssignStmt((Value)oldLocalsToNew.get((Local)idStmt.getLeftOp()), specInvokeExpr.getArg(((ParameterRef)rightOp).getIndex()));
                        containerUnits.insertBefore(newParam, invokeStmt);
                        oldStmtsToNew.put(inlineeStmt, newParam);
                    }
                } else
                if(inlineeStmt instanceof ReturnVoidStmt)
                {
                    Stmt newRet = Jimple.v().newGotoStmt((Unit)containerUnits.getSuccOf(invokeStmt));
                    containerUnits.insertBefore(newRet, invokeStmt);
                    oldStmtsToNew.put(inlineeStmt, newRet);
                } else
                {
                    Stmt newInlinee = (Stmt)inlineeStmt.clone();
                    Iterator iterator2 = newInlinee.getUseAndDefBoxes().iterator();
                    do
                    {
                        if(!iterator2.hasNext())
                            break;
                        ValueBox vb = (ValueBox)iterator2.next();
                        Value val = vb.getValue();
                        if(val instanceof Local)
                            vb.setValue((Value)oldLocalsToNew.get((Local)val));
                    } while(true);
                    containerUnits.insertBefore(newInlinee, invokeStmt);
                    oldStmtsToNew.put(inlineeStmt, newInlinee);
                }
            } while(true);
            Trap t;
            Unit newBegin;
            Unit newEnd;
            Unit newHandler;
            for(iterator1 = specInvokeBody.getTraps().iterator(); iterator1.hasNext(); b.getTraps().add(Jimple.v().newTrap(t.getException(), newBegin, newEnd, newHandler)))
            {
                t = (Trap)iterator1.next();
                newBegin = (Unit)oldStmtsToNew.get(t.getBeginUnit());
                newEnd = (Unit)oldStmtsToNew.get(t.getEndUnit());
                newHandler = (Unit)oldStmtsToNew.get(t.getHandlerUnit());
                if(newBegin == null || newEnd == null || newHandler == null)
                    throw new RuntimeException("couldn't map trap!");
            }

            iterator1 = specInvokeBody.getUnits().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit u = (Unit)iterator1.next();
                if(u instanceof GotoStmt)
                {
                    GotoStmt inlineeStmt = (GotoStmt)u;
                    ((GotoStmt)oldStmtsToNew.get(inlineeStmt)).setTarget((Unit)oldStmtsToNew.get(inlineeStmt.getTarget()));
                }
            } while(true);
            containerUnits.remove(invokeStmt);
            LocalNameStandardizer.v().transform(b, "ji.lns");
        }
    }

    private InvokeStmt getFirstSpecialInvoke(Body b)
    {
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(u instanceof InvokeStmt)
            {
                InvokeStmt s = (InvokeStmt)u;
                if(s.getInvokeExpr() instanceof SpecialInvokeExpr)
                    return s;
            }
        }

        return null;
    }

    private IdentityStmt findIdentityStmt(Body b)
    {
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt s = (IdentityStmt)u;
                if(s.getRightOp() instanceof ThisRef)
                    return s;
            }
        }

        return null;
    }

    private static final boolean DEBUG = false;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/base/ThisInliner.desiredAssertionStatus();

}
