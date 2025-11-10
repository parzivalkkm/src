// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldWriteTagAggregator.java

package soot.jimple.spark.fieldrw;

import soot.G;
import soot.Singletons;
import soot.tagkit.ImportantTagAggregator;
import soot.tagkit.Tag;

// Referenced classes of package soot.jimple.spark.fieldrw:
//            FieldWriteTag

public class FieldWriteTagAggregator extends ImportantTagAggregator
{

    public FieldWriteTagAggregator(soot.Singletons.Global g)
    {
    }

    public static FieldWriteTagAggregator v()
    {
        return G.v().soot_jimple_spark_fieldrw_FieldWriteTagAggregator();
    }

    public boolean wantTag(Tag t)
    {
        return t instanceof FieldWriteTag;
    }

    public String aggregatedName()
    {
        return "FieldWrite";
    }
}
