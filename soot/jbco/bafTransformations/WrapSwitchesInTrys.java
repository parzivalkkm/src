// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrapSwitchesInTrys.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.*;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class WrapSwitchesInTrys extends BodyTransformer
    implements IJbcoTransform
{

    public WrapSwitchesInTrys()
    {
        totaltraps = 0;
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
        out.println((new StringBuilder()).append("Switches wrapped in Tries: ").append(totaltraps).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        int i = 0;
        Unit handler = null;
        Chain traps = b.getTraps();
        PatchingChain units = b.getUnits();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(!(u instanceof TableSwitchInst))
                continue;
            TableSwitchInst twi = (TableSwitchInst)u;
            if(BodyBuilder.isExceptionCaughtAt(units, twi, traps.iterator()) || Rand.getInt(10) > weight)
                continue;
            if(handler == null)
            {
                Iterator uit = units.snapshotIterator();
                do
                {
                    if(!uit.hasNext())
                        break;
                    Unit uthrow = (Unit)uit.next();
                    if(!(uthrow instanceof ThrowInst) || BodyBuilder.isExceptionCaughtAt(units, uthrow, traps.iterator()))
                        continue;
                    handler = uthrow;
                    break;
                } while(true);
                if(handler == null)
                {
                    handler = Baf.v().newThrowInst();
                    units.add(handler);
                }
            }
            int size = 4;
            Unit succ = units.getSuccOf(twi);
            do
            {
                if(BodyBuilder.isExceptionCaughtAt(units, succ, traps.iterator()) || size-- <= 0)
                    break;
                Object o = units.getSuccOf(succ);
                if(o == null)
                    break;
                succ = (Unit)o;
            } while(true);
            traps.add(Baf.v().newTrap(ThrowSet.getRandomThrowable(), twi, succ, handler));
            i++;
        } while(true);
        totaltraps += i;
        if(i > 0 && debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    int totaltraps;
    public static String dependancies[] = {
        "bb.jbco_ptss", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_ptss";

}
