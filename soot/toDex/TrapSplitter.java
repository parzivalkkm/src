// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapSplitter.java

package soot.toDex;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.UnreachableCodeEliminator;
import soot.util.Chain;

public class TrapSplitter extends BodyTransformer
{
    private class TrapOverlap
    {

        private Trap t1;
        private Trap t2;
        private Unit t2Start;
        final TrapSplitter this$0;




        public TrapOverlap(Trap t1, Trap t2, Unit t2Start)
        {
            this$0 = TrapSplitter.this;
            super();
            this.t1 = t1;
            this.t2 = t2;
            this.t2Start = t2Start;
        }
    }


    public TrapSplitter(soot.Singletons.Global g)
    {
    }

    public static TrapSplitter v()
    {
        return G.v().soot_toDex_TrapSplitter();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(b.getTraps().size() < 2)
            return;
        Set potentiallyUselessTrapHandlers = null;
        do
        {
            TrapOverlap to;
            if((to = getNextOverlap(b)) == null)
                break;
            if(to.t1.getBeginUnit() == to.t1.getEndUnit())
            {
                b.getTraps().remove(to.t1);
                if(potentiallyUselessTrapHandlers == null)
                    potentiallyUselessTrapHandlers = new HashSet();
                potentiallyUselessTrapHandlers.add(to.t1.getHandlerUnit());
            } else
            if(to.t2.getBeginUnit() == to.t2.getEndUnit())
            {
                b.getTraps().remove(to.t2);
                if(potentiallyUselessTrapHandlers == null)
                    potentiallyUselessTrapHandlers = new HashSet();
                potentiallyUselessTrapHandlers.add(to.t2.getHandlerUnit());
            } else
            if(to.t1.getBeginUnit() != to.t2Start)
            {
                Trap newTrap = Jimple.v().newTrap(to.t1.getException(), to.t1.getBeginUnit(), to.t2Start, to.t1.getHandlerUnit());
                safeAddTrap(b, newTrap, to.t1);
                to.t1.setBeginUnit(to.t2Start);
            } else
            if(to.t1.getBeginUnit() == to.t2.getBeginUnit())
            {
                Unit firstEndUnit;
                for(firstEndUnit = to.t1.getBeginUnit(); firstEndUnit != to.t1.getEndUnit() && firstEndUnit != to.t2.getEndUnit(); firstEndUnit = b.getUnits().getSuccOf(firstEndUnit));
                if(firstEndUnit == to.t1.getEndUnit())
                {
                    if(to.t1.getException() != to.t2.getException())
                    {
                        Trap newTrap = Jimple.v().newTrap(to.t2.getException(), to.t1.getBeginUnit(), firstEndUnit, to.t2.getHandlerUnit());
                        safeAddTrap(b, newTrap, to.t2);
                    } else
                    if(to.t1.getHandlerUnit() != to.t2.getHandlerUnit())
                    {
                        Trap newTrap = Jimple.v().newTrap(to.t1.getException(), to.t1.getBeginUnit(), firstEndUnit, to.t1.getHandlerUnit());
                        safeAddTrap(b, newTrap, to.t1);
                    }
                    to.t2.setBeginUnit(firstEndUnit);
                } else
                if(firstEndUnit == to.t2.getEndUnit())
                    if(to.t1.getException() != to.t2.getException())
                    {
                        Trap newTrap2 = Jimple.v().newTrap(to.t1.getException(), to.t1.getBeginUnit(), firstEndUnit, to.t1.getHandlerUnit());
                        safeAddTrap(b, newTrap2, to.t1);
                        to.t1.setBeginUnit(firstEndUnit);
                    } else
                    if(to.t1.getHandlerUnit() != to.t2.getHandlerUnit())
                    {
                        b.getTraps().remove(to.t2);
                        if(potentiallyUselessTrapHandlers == null)
                            potentiallyUselessTrapHandlers = new HashSet();
                        potentiallyUselessTrapHandlers.add(to.t2.getHandlerUnit());
                    } else
                    {
                        to.t1.setBeginUnit(firstEndUnit);
                    }
            }
        } while(true);
        removePotentiallyUselassTraps(b, potentiallyUselessTrapHandlers);
    }

    public static void removePotentiallyUselassTraps(Body b, Set potentiallyUselessTrapHandlers)
    {
        if(potentiallyUselessTrapHandlers == null)
            return;
        Trap t;
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext(); potentiallyUselessTrapHandlers.remove(t.getHandlerUnit()))
            t = (Trap)iterator.next();

        boolean removedUselessTrap = false;
        Iterator iterator1 = potentiallyUselessTrapHandlers.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit uselessTrapHandler = (Unit)iterator1.next();
            if(uselessTrapHandler instanceof IdentityStmt)
            {
                IdentityStmt assign = (IdentityStmt)uselessTrapHandler;
                if(assign.getRightOp() instanceof CaughtExceptionRef)
                {
                    Unit newStmt = Jimple.v().newAssignStmt(assign.getLeftOp(), NullConstant.v());
                    b.getUnits().swapWith(assign, newStmt);
                    removedUselessTrap = true;
                }
            }
        } while(true);
        if(removedUselessTrap)
            UnreachableCodeEliminator.v().transform(b);
    }

    private void safeAddTrap(Body b, Trap newTrap, Trap position)
    {
        if(newTrap.getBeginUnit() != newTrap.getEndUnit())
            if(position != null)
                b.getTraps().insertAfter(newTrap, position);
            else
                b.getTraps().add(newTrap);
    }

    private TrapOverlap getNextOverlap(Body b)
    {
        Map trapsContainingThisUnit = new HashMap();
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext();)
        {
            Trap t1 = (Trap)iterator.next();
            Unit splitUnit = t1.getBeginUnit();
            while(splitUnit != t1.getEndUnit() && splitUnit != null) 
            {
                LinkedHashSet otherTrapsContainingUnit = (LinkedHashSet)trapsContainingThisUnit.get(splitUnit);
                if(otherTrapsContainingUnit != null)
                {
                    for(Iterator iterator1 = otherTrapsContainingUnit.iterator(); iterator1.hasNext();)
                    {
                        Trap t2 = (Trap)iterator1.next();
                        if(t2.getEndUnit() != t1.getEndUnit() || t2.getException() == t1.getException())
                            if(splitUnit == t1.getBeginUnit())
                                return new TrapOverlap(t2, t1, splitUnit);
                            else
                                return new TrapOverlap(t1, t2, splitUnit);
                    }

                    otherTrapsContainingUnit.add(t1);
                } else
                {
                    LinkedHashSet newSet = new LinkedHashSet();
                    newSet.add(t1);
                    trapsContainingThisUnit.put(splitUnit, newSet);
                }
                splitUnit = b.getUnits().getSuccOf(splitUnit);
            }
        }

        return null;
    }
}
