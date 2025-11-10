// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UpdateConstantsToFields.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.Baf;
import soot.baf.PushInst;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.jimpleTransformations.CollectConstants;
import soot.jbco.util.BodyBuilder;
import soot.jbco.util.Rand;

public class UpdateConstantsToFields extends BodyTransformer
    implements IJbcoTransform
{

    public UpdateConstantsToFields()
    {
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
        out.println((new StringBuilder()).append("Updated constant references: ").append(updated).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(b.getMethod().getName().indexOf("<clinit>") >= 0)
            return;
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        PatchingChain units = b.getUnits();
        Iterator iter = units.snapshotIterator();
        do
        {
            if(!iter.hasNext())
                break;
            Unit u = (Unit)iter.next();
            if(u instanceof PushInst)
            {
                SootField f = (SootField)CollectConstants.constantsToFields.get(((PushInst)u).getConstant());
                if(f != null && Rand.getInt(10) <= weight)
                {
                    Unit get = Baf.v().newStaticGetInst(f.makeRef());
                    units.insertBefore(get, u);
                    BodyBuilder.updateTraps(get, u, b.getTraps());
                    units.remove(u);
                    updated++;
                }
            }
        } while(true);
    }

    public static String dependancies[] = {
        "wjtp.jbco_cc", "bb.jbco_ecvf", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_ecvf";
    static int updated = 0;

}
