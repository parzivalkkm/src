// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldTagAggregator.java

package soot.jimple.spark.fieldrw;

import java.util.LinkedList;
import java.util.Map;
import soot.*;
import soot.tagkit.Tag;
import soot.tagkit.TagAggregator;

// Referenced classes of package soot.jimple.spark.fieldrw:
//            FieldReadTagAggregator, FieldWriteTagAggregator

public class FieldTagAggregator extends TagAggregator
{

    public FieldTagAggregator(soot.Singletons.Global g)
    {
    }

    public static FieldTagAggregator v()
    {
        return G.v().soot_jimple_spark_fieldrw_FieldTagAggregator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        FieldReadTagAggregator.v().transform(b, phaseName, options);
        FieldWriteTagAggregator.v().transform(b, phaseName, options);
    }

    public boolean wantTag(Tag t)
    {
        throw new RuntimeException();
    }

    public void considerTag(Tag t, Unit u, LinkedList tags, LinkedList units)
    {
        throw new RuntimeException();
    }

    public String aggregatedName()
    {
        throw new RuntimeException();
    }
}
