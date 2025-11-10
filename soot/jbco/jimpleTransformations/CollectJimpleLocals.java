// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectJimpleLocals.java

package soot.jbco.jimpleTransformations;

import java.util.ArrayList;
import java.util.Map;
import soot.Body;
import soot.BodyTransformer;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;

public class CollectJimpleLocals extends BodyTransformer
    implements IJbcoTransform
{

    public CollectJimpleLocals()
    {
    }

    public void outputSummary()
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

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        Main.methods2JLocals.put(body.getMethod(), new ArrayList(body.getLocals()));
    }

    public static String dependancies[] = {
        "jtp.jbco_jl"
    };
    public static String name = "jtp.jbco_jl";

}
