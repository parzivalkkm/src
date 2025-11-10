// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MoveLoadsAboveIfs.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.baf.internal.BLoadInst;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.toolkits.graph.BriefUnitGraph;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class MoveLoadsAboveIfs extends BodyTransformer
    implements IJbcoTransform
{

    public MoveLoadsAboveIfs()
    {
        movedloads = 0;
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
        out.println((new StringBuilder()).append("Moved Loads Above Ifs: ").append(movedloads).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        BriefUnitGraph bug = new BriefUnitGraph(b);
        List candidates = new ArrayList();
        List visited = new ArrayList();
        List worklist = new ArrayList();
        worklist.addAll(bug.getHeads());
        do
        {
            if(worklist.size() <= 0)
                break;
            Unit u = (Unit)worklist.remove(0);
            if(!visited.contains(u))
            {
                visited.add(u);
                List succs = bug.getSuccsOf(u);
                if((u instanceof TargetArgInst) && checkCandidate(succs, bug))
                    candidates.add(u);
                int i = 0;
                while(i < succs.size()) 
                {
                    Unit o = (Unit)succs.get(i);
                    if(!visited.contains(o))
                        worklist.add(o);
                    i++;
                }
            }
        } while(true);
        int orig = movedloads;
        boolean changed = false;
        PatchingChain units = b.getUnits();
        for(int i = 0; i < candidates.size(); i++)
        {
            Unit u = (Unit)candidates.get(i);
            List succs = bug.getSuccsOf(u);
            BLoadInst clone = (BLoadInst)((BLoadInst)succs.get(0)).clone();
            if((u instanceof IfNonNullInst) || (u instanceof IfNullInst))
            {
                if(category(clone.getOpType()) == 2 || Rand.getInt(10) > weight)
                    continue;
                units.insertBefore(clone, u);
                units.insertBefore(Baf.v().newSwapInst(RefType.v(), clone.getOpType()), u);
            } else
            if(u instanceof OpTypeArgInst)
            {
                Type t = ((OpTypeArgInst)u).getOpType();
                if(category(t) == 2 || Rand.getInt(10) > weight)
                    continue;
                units.insertBefore(clone, u);
                Type t2 = clone.getOpType();
                Unit dup;
                if(category(t2) == 2)
                    dup = Baf.v().newDup2_x2Inst(t2, null, t, t);
                else
                    dup = Baf.v().newDup1_x2Inst(t2, t, t);
                units.insertBefore(dup, u);
                units.insertBefore(Baf.v().newPopInst(t2), u);
            } else
            {
                if(category(clone.getOpType()) == 2 || Rand.getInt(10) > weight)
                    continue;
                units.insertBefore(clone, u);
                units.insertBefore(Baf.v().newSwapInst(IntType.v(), clone.getOpType()), u);
            }
            movedloads++;
            for(int j = 0; j < succs.size(); j++)
            {
                Unit suc = (Unit)succs.get(j);
                List sucPreds = bug.getPredsOf(suc);
                if(sucPreds.size() > 1)
                {
                    if(suc == ((TargetArgInst)u).getTarget())
                        ((TargetArgInst)u).setTarget((Unit)bug.getSuccsOf(suc).get(0));
                    else
                        units.insertAfter(Baf.v().newGotoInst((Unit)bug.getSuccsOf(suc).get(0)), u);
                } else
                {
                    units.remove(suc);
                }
            }

            if(i < candidates.size() - 1)
                bug = new BriefUnitGraph(b);
            changed = true;
        }

        if(changed)
        {
            if(output)
                out.println((new StringBuilder()).append(movedloads - orig).append(" loads moved above ifs in ").append(b.getMethod().getSignature()).toString());
            if(debug)
                StackTypeHeightCalculator.calculateStackHeights(b);
        }
    }

    private boolean checkCandidate(List succs, BriefUnitGraph bug)
    {
        if(succs.size() < 2)
            return false;
        Object o = succs.get(0);
        for(int i = 1; i < succs.size(); i++)
            if(((Unit)succs.get(i)).getClass() != o.getClass())
                return false;

        if(o instanceof BLoadInst)
        {
            BLoadInst bl = (BLoadInst)o;
            Local l = bl.getLocal();
            for(int i = 1; i < succs.size(); i++)
            {
                BLoadInst bld = (BLoadInst)succs.get(i);
                if(bld.getLocal() != l || bug.getPredsOf(bld).size() > 1)
                    return false;
            }

            return true;
        } else
        {
            return false;
        }
    }

    private int category(Type t)
    {
        return !(t instanceof LongType) && !(t instanceof DoubleType) ? 1 : 2;
    }

    int movedloads;
    public static String dependancies[] = {
        "bb.jbco_rlaii", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_rlaii";

}
