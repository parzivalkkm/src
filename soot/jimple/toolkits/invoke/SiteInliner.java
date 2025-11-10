// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiteInliner.java

package soot.jimple.toolkits.invoke;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalNameStandardizer;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.invoke:
//            ThrowManager, SynchronizerManager

public class SiteInliner
{

    public SiteInliner()
    {
    }

    public String getDefaultOptions()
    {
        return "insert-null-checks insert-redundant-casts";
    }

    public static void inlineSites(List sites)
    {
        inlineSites(sites, Collections.emptyMap());
    }

    public static void inlineSites(List sites, Map options)
    {
        SootMethod inlinee;
        Stmt toInline;
        SootMethod container;
        for(Iterator iterator = sites.iterator(); iterator.hasNext(); inlineSite(inlinee, toInline, container, options))
        {
            List l = (List)iterator.next();
            if(!$assertionsDisabled && l.size() != 3)
                throw new AssertionError();
            inlinee = (SootMethod)l.get(0);
            toInline = (Stmt)l.get(1);
            container = (SootMethod)l.get(2);
        }

    }

    public static List inlineSite(SootMethod inlinee, Stmt toInline, SootMethod container)
    {
        return inlineSite(inlinee, toInline, container, Collections.emptyMap());
    }

    public static List inlineSite(SootMethod inlinee, Stmt toInline, SootMethod container, Map options)
    {
        SootClass declaringClass = inlinee.getDeclaringClass();
        if(!declaringClass.isApplicationClass() && !declaringClass.isLibraryClass())
            return null;
        Body containerB = container.getActiveBody();
        Chain containerUnits = containerB.getUnits();
        if(!$assertionsDisabled && !containerUnits.contains(toInline))
            throw new AssertionError((new StringBuilder()).append(toInline).append(" is not in body ").append(containerB).toString());
        InvokeExpr ie = toInline.getInvokeExpr();
        Value thisToAdd = (ie instanceof InstanceInvokeExpr) ? ((InstanceInvokeExpr)ie).getBase() : null;
        if(ie instanceof InstanceInvokeExpr)
        {
            if(PhaseOptions.getBoolean(options, "insert-redundant-casts"))
            {
                Value base = ((InstanceInvokeExpr)ie).getBase();
                SootClass localType = ((RefType)base.getType()).getSootClass();
                if(localType.isInterface() || Scene.v().getActiveHierarchy().isClassSuperclassOf(localType, declaringClass))
                {
                    Jimple jimp = Jimple.v();
                    RefType type = declaringClass.getType();
                    Local castee = jimp.newLocal("__castee", type);
                    containerB.getLocals().add(castee);
                    containerUnits.insertBefore(jimp.newAssignStmt(castee, jimp.newCastExpr(base, type)), toInline);
                    thisToAdd = castee;
                }
            }
            if(PhaseOptions.getBoolean(options, "insert-null-checks"))
            {
                Jimple jimp = Jimple.v();
                if(TrapManager.isExceptionCaughtAt(Scene.v().getSootClass("java.lang.NullPointerException"), toInline, containerB))
                {
                    IfStmt insertee = jimp.newIfStmt(jimp.newNeExpr(((InstanceInvokeExpr)ie).getBase(), NullConstant.v()), toInline);
                    containerUnits.insertBefore(insertee, toInline);
                    insertee.setTarget(toInline);
                    ThrowManager.addThrowAfter(containerB.getLocals(), containerUnits, insertee);
                } else
                {
                    containerUnits.insertBefore(jimp.newIfStmt(jimp.newEqExpr(((InstanceInvokeExpr)ie).getBase(), NullConstant.v()), ThrowManager.getNullPointerExceptionThrower(containerB)), toInline);
                }
            }
        }
        if(inlinee.isSynchronized())
            if(ie instanceof InstanceInvokeExpr)
            {
                Local base = (Local)((InstanceInvokeExpr)ie).getBase();
                SynchronizerManager.v().synchronizeStmtOn(toInline, containerB, base);
            } else
            if(!container.getDeclaringClass().isInterface())
            {
                SynchronizerManager mgr = SynchronizerManager.v();
                mgr.synchronizeStmtOn(toInline, containerB, mgr.addStmtsToFetchClassBefore(containerB, toInline));
            }
        Body inlineeB = inlinee.getActiveBody();
        Chain inlineeUnits = inlineeB.getUnits();
        Unit exitPoint = (Unit)containerUnits.getSuccOf(toInline);
        HashMap oldLocalsToNew = new HashMap();
        HashMap oldUnitsToNew = new HashMap();
        Unit cursor = toInline;
        for(Iterator iterator = inlineeUnits.iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Unit currPrime = (Unit)u.clone();
            if(currPrime == null)
                throw new RuntimeException("getting null from clone!");
            currPrime.addAllTagsOf(u);
            containerUnits.insertAfter(currPrime, cursor);
            oldUnitsToNew.put(u, currPrime);
            cursor = currPrime;
        }

        Local l;
        Local lPrime;
        for(Iterator iterator1 = inlineeB.getLocals().iterator(); iterator1.hasNext(); oldLocalsToNew.put(l, lPrime))
        {
            l = (Local)iterator1.next();
            lPrime = (Local)l.clone();
            if(lPrime == null)
                throw new RuntimeException("getting null from local clone!");
            containerB.getLocals().add(lPrime);
        }

        for(Iterator it = containerUnits.iterator(containerUnits.getSuccOf(toInline), containerUnits.getPredOf(exitPoint)); it.hasNext();)
        {
            Unit patchee = (Unit)it.next();
            Iterator iterator2 = patchee.getUseAndDefBoxes().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator2.next();
                Value value = box.getValue();
                if(value instanceof Local)
                {
                    Local lPrime = (Local)oldLocalsToNew.get((Local)value);
                    if(lPrime == null)
                        throw new RuntimeException("local has no clone!");
                    box.setValue(lPrime);
                }
            } while(true);
            iterator2 = patchee.getUnitBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                UnitBox box = (UnitBox)iterator2.next();
                Unit uPrime = (Unit)oldUnitsToNew.get(box.getUnit());
                if(uPrime == null)
                    throw new RuntimeException("inlined stmt has no clone!");
                box.setUnit(uPrime);
            }
        }

        Chain traps = containerB.getTraps();
        Trap prevTrap = null;
        for(Iterator iterator3 = inlineeB.getTraps().iterator(); iterator3.hasNext();)
        {
            Trap t = (Trap)iterator3.next();
            Unit newBegin = (Unit)oldUnitsToNew.get(t.getBeginUnit());
            Unit newEnd = (Unit)oldUnitsToNew.get(t.getEndUnit());
            Unit newHandler = (Unit)oldUnitsToNew.get(t.getHandlerUnit());
            if(newBegin == null || newEnd == null || newHandler == null)
                throw new RuntimeException("couldn't map trap!");
            Trap trap = Jimple.v().newTrap(t.getException(), newBegin, newEnd, newHandler);
            if(prevTrap == null)
                traps.addFirst(trap);
            else
                traps.insertAfter(trap, prevTrap);
            prevTrap = trap;
        }

        ArrayList cuCopy = new ArrayList();
        for(Iterator it = containerUnits.iterator(containerUnits.getSuccOf(toInline), containerUnits.getPredOf(exitPoint)); it.hasNext(); cuCopy.add(it.next()));
        it = cuCopy.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt idStmt = (IdentityStmt)u;
                IdentityRef rhs = (IdentityRef)idStmt.getRightOp();
                if(!(rhs instanceof CaughtExceptionRef))
                    if(rhs instanceof ThisRef)
                    {
                        if(!(ie instanceof InstanceInvokeExpr))
                            throw new RuntimeException("thisref with no receiver!");
                        containerUnits.swapWith(u, Jimple.v().newAssignStmt(idStmt.getLeftOp(), thisToAdd));
                    } else
                    if(rhs instanceof ParameterRef)
                    {
                        ParameterRef pref = (ParameterRef)rhs;
                        containerUnits.swapWith(u, Jimple.v().newAssignStmt(idStmt.getLeftOp(), ie.getArg(pref.getIndex())));
                    }
            } else
            if(u instanceof ReturnStmt)
            {
                if(toInline instanceof InvokeStmt)
                    containerUnits.swapWith(u, Jimple.v().newGotoStmt(exitPoint));
                else
                if(toInline instanceof AssignStmt)
                {
                    Jimple jimp = Jimple.v();
                    AssignStmt as = jimp.newAssignStmt(((AssignStmt)toInline).getLeftOp(), ((ReturnStmt)u).getOp());
                    containerUnits.insertBefore(as, u);
                    containerUnits.swapWith(u, jimp.newGotoStmt(exitPoint));
                } else
                {
                    throw new RuntimeException("invoking stmt neither InvokeStmt nor AssignStmt!??!?!");
                }
            } else
            if(u instanceof ReturnVoidStmt)
                containerUnits.swapWith(u, Jimple.v().newGotoStmt(exitPoint));
        } while(true);
        List newStmts = new ArrayList();
        for(Iterator i = containerUnits.iterator(containerUnits.getSuccOf(toInline), containerUnits.getPredOf(exitPoint)); i.hasNext(); newStmts.add(i.next()));
        containerUnits.remove(toInline);
        LocalNameStandardizer.v().transform(containerB, "ji.lns");
        return newStmts;
    }

    static final boolean $assertionsDisabled = !soot/jimple/toolkits/invoke/SiteInliner.desiredAssertionStatus();

}
