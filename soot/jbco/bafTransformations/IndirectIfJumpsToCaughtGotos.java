// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndirectIfJumpsToCaughtGotos.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.jimpleTransformations.FieldRenamer;
import soot.jbco.util.*;
import soot.jimple.IntConstant;
import soot.jimple.NullConstant;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class IndirectIfJumpsToCaughtGotos extends BodyTransformer
    implements IJbcoTransform
{

    public IndirectIfJumpsToCaughtGotos()
    {
        count = 0;
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Indirected Ifs through Traps: ").append(count).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight;
        PatchingChain units;
        Unit nonTrap;
label0:
        {
            weight = Main.getWeight(phaseName, b.getMethod().getSignature());
            if(weight == 0)
                return;
            units = b.getUnits();
            nonTrap = findNonTrappedUnit(units, b.getTraps());
            if(nonTrap != null)
                break label0;
            Unit last = null;
            nonTrap = Baf.v().newNopInst();
            Iterator it = units.iterator();
            do
            {
                if(!it.hasNext())
                    break label0;
                Unit u = (Unit)it.next();
                if(!(u instanceof IdentityInst) || !(((IdentityInst)u).getLeftOp() instanceof Local))
                    break;
                last = u;
            } while(true);
            if(last != null)
                units.insertAfter(nonTrap, last);
            else
                units.addFirst(nonTrap);
        }
        Stack stack = StackTypeHeightCalculator.getAfterStack(b, nonTrap);
        ArrayList addedUnits = new ArrayList();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(isIf(u) && Rand.getInt(10) <= weight)
            {
                TargetArgInst ifu = (TargetArgInst)u;
                Unit newTarg = Baf.v().newGotoInst(ifu.getTarget());
                units.add(newTarg);
                ifu.setTarget(newTarg);
                addedUnits.add(newTarg);
            }
        } while(true);
        if(addedUnits.size() <= 0)
            return;
        Unit nop = Baf.v().newNopInst();
        units.add(nop);
        ArrayList toinsert = new ArrayList();
        SootField field = null;
        try
        {
            field = FieldRenamer.v().getRandomOpaques()[Rand.getInt(2)];
        }
        catch(NullPointerException npe)
        {
            logger.debug(npe.getMessage(), npe);
        }
        if(field != null && Rand.getInt(3) > 0)
        {
            toinsert.add(Baf.v().newStaticGetInst(field.makeRef()));
            if(field.getType() instanceof IntegerType)
            {
                toinsert.add(Baf.v().newIfGeInst(units.getSuccOf(nonTrap)));
            } else
            {
                SootMethod boolInit = ((RefType)field.getType()).getSootClass().getMethod("boolean booleanValue()");
                toinsert.add(Baf.v().newVirtualInvokeInst(boolInit.makeRef()));
                toinsert.add(Baf.v().newIfGeInst(units.getSuccOf(nonTrap)));
            }
        } else
        {
            toinsert.add(Baf.v().newPushInst(IntConstant.v(BodyBuilder.getIntegerNine())));
            toinsert.add(Baf.v().newPrimitiveCastInst(IntType.v(), ByteType.v()));
            toinsert.add(Baf.v().newPushInst(IntConstant.v(Rand.getInt() % 2 != 0 ? 3 : 9)));
            toinsert.add(Baf.v().newRemInst(ByteType.v()));
            toinsert.add(Baf.v().newIfEqInst(units.getSuccOf(nonTrap)));
        }
        ArrayList toinserttry = new ArrayList();
        for(; stack.size() > 0; toinserttry.add(Baf.v().newPopInst((Type)stack.pop())));
        toinserttry.add(Baf.v().newPushInst(NullConstant.v()));
        Unit handler = Baf.v().newThrowInst();
        for(int rand = Rand.getInt(toinserttry.size()); rand++ < toinserttry.size(); toinserttry.remove(0))
            toinsert.add(toinserttry.get(0));

        if(toinserttry.size() > 0)
        {
            toinserttry.add(Baf.v().newGotoInst(handler));
            toinsert.add(Baf.v().newGotoInst((Unit)toinserttry.get(0)));
            units.insertBefore(toinserttry, nop);
        }
        toinsert.add(handler);
        units.insertAfter(toinsert, nonTrap);
        b.getTraps().add(Baf.v().newTrap(ThrowSet.getRandomThrowable(), (Unit)addedUnits.get(0), nop, handler));
        count += addedUnits.size();
        if(addedUnits.size() > 0 && debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    private Unit findNonTrappedUnit(PatchingChain units, Chain traps)
    {
        int intrap = 0;
        ArrayList untrapped = new ArrayList();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            Iterator tit = traps.iterator();
            do
            {
                if(!tit.hasNext())
                    break;
                Trap t = (Trap)tit.next();
                if(u == t.getBeginUnit())
                    intrap++;
                if(u == t.getEndUnit())
                    intrap--;
            } while(true);
            if(intrap == 0)
                untrapped.add(u);
        } while(true);
        Unit result = null;
        if(untrapped.size() > 0)
        {
            int count = 0;
            do
            {
                if(result != null || count >= 10)
                    break;
                count++;
                result = (Unit)untrapped.get(Rand.getInt(0xf423f) % untrapped.size());
                if(!result.fallsThrough() || units.getSuccOf(result) == null || (units.getSuccOf(result) instanceof ThrowInst))
                    result = null;
            } while(true);
        }
        return result;
    }

    private boolean isIf(Unit u)
    {
        return (u instanceof TargetArgInst) && !(u instanceof GotoInst) && !(u instanceof JSRInst);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jbco/bafTransformations/IndirectIfJumpsToCaughtGotos);
    int count;
    public static String dependancies[] = {
        "bb.jbco_iii", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_iii";

}
