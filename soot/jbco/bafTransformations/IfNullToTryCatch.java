// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfNullToTryCatch.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.BodyBuilder;
import soot.jbco.util.Rand;
import soot.jimple.NullConstant;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class IfNullToTryCatch extends BodyTransformer
    implements IJbcoTransform
{

    public IfNullToTryCatch()
    {
        count = 0;
        totalifs = 0;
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
        out.println((new StringBuilder()).append("If(Non)Nulls changed to traps: ").append(count).toString());
        out.println((new StringBuilder()).append("Total ifs found: ").append(totalifs).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        SootClass exc = G.v().soot_Scene().getSootClass("java.lang.NullPointerException");
        SootClass obj = G.v().soot_Scene().getSootClass("java.lang.Object");
        SootMethod toStrg = obj.getMethodByName("toString");
        SootMethod eq = obj.getMethodByName("equals");
        boolean change = false;
        PatchingChain units = b.getUnits();
        Iterator uit = units.snapshotIterator();
        do
        {
            if(!uit.hasNext())
                break;
            Unit u = (Unit)uit.next();
            if(BodyBuilder.isBafIf(u))
                totalifs++;
            if((u instanceof IfNullInst) && Rand.getInt(10) <= weight)
            {
                Unit targ = ((IfNullInst)u).getTarget();
                Unit succ = units.getSuccOf(u);
                Unit pop = Baf.v().newPopInst(RefType.v());
                Unit popClone = (Unit)pop.clone();
                units.insertBefore(pop, targ);
                Unit gotoTarg = Baf.v().newGotoInst(targ);
                units.insertBefore(gotoTarg, pop);
                if(Rand.getInt(2) == 0)
                {
                    Unit methCall = Baf.v().newVirtualInvokeInst(toStrg.makeRef());
                    units.insertBefore(methCall, u);
                    if(Rand.getInt(2) == 0)
                    {
                        units.remove(u);
                        units.insertAfter(popClone, methCall);
                    }
                    b.getTraps().add(Baf.v().newTrap(exc, methCall, succ, pop));
                } else
                {
                    Unit throwu = Baf.v().newThrowInst();
                    units.insertBefore(throwu, u);
                    units.remove(u);
                    units.insertBefore(Baf.v().newPushInst(NullConstant.v()), throwu);
                    Unit ifunit = Baf.v().newIfCmpNeInst(RefType.v(), succ);
                    units.insertBefore(ifunit, throwu);
                    units.insertBefore(Baf.v().newPushInst(NullConstant.v()), throwu);
                    b.getTraps().add(Baf.v().newTrap(exc, throwu, succ, pop));
                }
                count++;
                change = true;
            } else
            if((u instanceof IfNonNullInst) && Rand.getInt(10) <= weight)
            {
                Unit targ = ((IfNonNullInst)u).getTarget();
                Unit methCall = Baf.v().newVirtualInvokeInst(eq.makeRef());
                units.insertBefore(methCall, u);
                units.insertBefore(Baf.v().newPushInst(NullConstant.v()), methCall);
                if(Rand.getInt(2) == 0)
                {
                    Unit pop = Baf.v().newPopInst(BooleanType.v());
                    units.insertBefore(pop, u);
                    Unit gotoTarg = Baf.v().newGotoInst(targ);
                    units.insertBefore(gotoTarg, u);
                    pop = Baf.v().newPopInst(RefType.v());
                    units.insertAfter(pop, u);
                    units.remove(u);
                    b.getTraps().addFirst(Baf.v().newTrap(exc, methCall, gotoTarg, pop));
                } else
                {
                    Unit iffalse = Baf.v().newIfEqInst(targ);
                    units.insertBefore(iffalse, u);
                    units.insertBefore(Baf.v().newPushInst(NullConstant.v()), u);
                    Unit pop = Baf.v().newPopInst(RefType.v());
                    units.insertAfter(pop, u);
                    units.remove(u);
                    b.getTraps().addFirst(Baf.v().newTrap(exc, methCall, iffalse, pop));
                }
                count++;
                change = true;
            }
        } while(true);
        if(change && debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    int count;
    int totalifs;
    public static String dependancies[] = {
        "bb.jbco_riitcb", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_riitcb";

}
