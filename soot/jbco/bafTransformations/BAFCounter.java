// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BAFCounter.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;

public class BAFCounter extends BodyTransformer
    implements IJbcoTransform
{

    public BAFCounter()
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
        out.println((new StringBuilder()).append("Count: ").append(count).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if((u instanceof TargetArgInst) && !(u instanceof GotoInst) && !(u instanceof JSRInst))
                count++;
        } while(true);
    }

    static int count = 0;
    public static String dependancies[] = {
        "bb.jbco_counter"
    };
    public static String name = "bb.jbco_counter";

}
