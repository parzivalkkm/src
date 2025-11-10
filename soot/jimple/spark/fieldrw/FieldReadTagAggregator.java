// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldReadTagAggregator.java

package soot.jimple.spark.fieldrw;

import soot.G;
import soot.Singletons;
import soot.tagkit.ImportantTagAggregator;
import soot.tagkit.Tag;

// Referenced classes of package soot.jimple.spark.fieldrw:
//            FieldReadTag

public class FieldReadTagAggregator extends ImportantTagAggregator
{

    public FieldReadTagAggregator(soot.Singletons.Global g)
    {
    }

    public static FieldReadTagAggregator v()
    {
        return G.v().soot_jimple_spark_fieldrw_FieldReadTagAggregator();
    }

    public boolean wantTag(Tag t)
    {
        return t instanceof FieldReadTag;
    }

    public String aggregatedName()
    {
        return "FieldRead";
    }
}
