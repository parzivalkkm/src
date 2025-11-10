// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowManager.java

package soot.jimple.toolkits.invoke;

import java.util.Iterator;
import java.util.Set;
import soot.*;
import soot.jimple.*;
import soot.shimple.ShimpleBody;
import soot.util.Chain;

public class ThrowManager
{

    public ThrowManager()
    {
    }

    public static Stmt getNullPointerExceptionThrower(JimpleBody b)
    {
        return getNullPointerExceptionThrower(((Body) (b)));
    }

    public static Stmt getNullPointerExceptionThrower(ShimpleBody b)
    {
        return getNullPointerExceptionThrower(((Body) (b)));
    }

    static Stmt getNullPointerExceptionThrower(Body b)
    {
        if(!$assertionsDisabled && !(b instanceof JimpleBody) && !(b instanceof ShimpleBody))
            throw new AssertionError();
        Set trappedUnits = TrapManager.getTrappedUnitsOf(b);
        Chain units = b.getUnits();
        Unit first = (Unit)units.getFirst();
        Stmt last = (Stmt)units.getLast();
        for(Stmt s = last; s != first; s = (Stmt)units.getPredOf(s))
        {
            if(trappedUnits.contains(s) || !(s instanceof ThrowStmt))
                continue;
            Value throwee = ((ThrowStmt)s).getOp();
            if(throwee instanceof Constant)
                continue;
            if(s == first)
                break;
            Stmt prosInvoke = (Stmt)units.getPredOf(s);
            if(!(prosInvoke instanceof InvokeStmt))
                continue;
            if(prosInvoke == first)
                break;
            Stmt prosNew = (Stmt)units.getPredOf(prosInvoke);
            if(!(prosNew instanceof AssignStmt))
                continue;
            InvokeExpr ie = ((InvokeStmt)prosInvoke).getInvokeExpr();
            if(!(ie instanceof SpecialInvokeExpr) || ((SpecialInvokeExpr)ie).getBase() != throwee || !"<init>".equals(ie.getMethodRef().name()))
                continue;
            Value ro = ((AssignStmt)prosNew).getRightOp();
            if(((AssignStmt)prosNew).getLeftOp() == throwee && (ro instanceof NewExpr) && ((NewExpr)ro).getBaseType().equals(RefType.v("java.lang.NullPointerException")))
                return prosNew;
        }

        return addThrowAfter(b.getLocals(), units, last);
    }

    static Stmt addThrowAfter(JimpleBody b, Stmt target)
    {
        return addThrowAfter(b.getLocals(), ((Chain) (b.getUnits())), target);
    }

    static Stmt addThrowAfter(ShimpleBody b, Stmt target)
    {
        return addThrowAfter(b.getLocals(), ((Chain) (b.getUnits())), target);
    }

    static Stmt addThrowAfter(Chain locals, Chain units, Stmt target)
    {
        int i = 0;
        boolean canAddI;
        do
        {
            canAddI = true;
            String name = (new StringBuilder()).append("__throwee").append(i).toString();
            Iterator iterator = locals.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Local l = (Local)iterator.next();
                if(name.equals(l.getName()))
                    canAddI = false;
            } while(true);
            if(!canAddI)
                i++;
        } while(!canAddI);
        Jimple jimp = Jimple.v();
        Local l = jimp.newLocal((new StringBuilder()).append("__throwee").append(i).toString(), RefType.v("java.lang.NullPointerException"));
        locals.add(l);
        Stmt newStmt = jimp.newAssignStmt(l, jimp.newNewExpr(RefType.v("java.lang.NullPointerException")));
        Stmt invStmt = jimp.newInvokeStmt(jimp.newSpecialInvokeExpr(l, Scene.v().getMethod("<java.lang.NullPointerException: void <init>()>").makeRef()));
        Stmt throwStmt = jimp.newThrowStmt(l);
        units.insertAfter(newStmt, target);
        units.insertAfter(invStmt, newStmt);
        units.insertAfter(throwStmt, invStmt);
        return newStmt;
    }

    static boolean isExceptionCaughtAt(SootClass e, Stmt stmt, Body b)
    {
        Hierarchy h;
        Iterator iterator;
        h = new Hierarchy();
        iterator = b.getTraps().iterator();
_L2:
        Iterator it;
        Trap t;
        do
        {
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_108;
            t = (Trap)iterator.next();
        } while(!h.isClassSubclassOfIncluding(e, t.getException()));
        it = b.getUnits().iterator(t.getBeginUnit(), t.getEndUnit());
_L4:
        if(!it.hasNext()) goto _L2; else goto _L1
_L1:
        if(!stmt.equals(it.next())) goto _L4; else goto _L3
_L3:
        return true;
        return false;
    }

    static final boolean $assertionsDisabled = !soot/jimple/toolkits/invoke/ThrowManager.desiredAssertionStatus();

}
