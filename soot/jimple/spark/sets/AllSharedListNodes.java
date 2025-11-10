// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllSharedListNodes.java

package soot.jimple.spark.sets;

import java.util.HashMap;
import java.util.Map;
import soot.G;
import soot.Singletons;

// Referenced classes of package soot.jimple.spark.sets:
//            SharedListSet

public class AllSharedListNodes
{

    public AllSharedListNodes(soot.Singletons.Global g)
    {
        allNodes = new HashMap();
    }

    public static AllSharedListNodes v()
    {
        return G.v().soot_jimple_spark_sets_AllSharedListNodes();
    }

    public Map allNodes;
}
