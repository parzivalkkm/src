// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllSharedHybridNodes.java

package soot.jimple.spark.sets;

import java.util.LinkedList;
import soot.G;
import soot.Singletons;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToBitVector

public class AllSharedHybridNodes
{
    public class BitVectorLookupMap
    {

        public void add(int size, PointsToBitVector toAdd)
        {
            if(map.length < size + 1)
            {
                LinkedList newMap[] = new LinkedList[size * 2];
                System.arraycopy(map, 0, newMap, 0, map.length);
                map = newMap;
            }
            if(map[size] == null)
                map[size] = new LinkedList();
            map[size].add(toAdd);
        }

        public void remove(int size, PointsToBitVector toRemove)
        {
            map[size].remove(toRemove);
        }

        public LinkedList map[];
        private static final int INCREASE_FACTOR = 2;
        final AllSharedHybridNodes this$0;

        public BitVectorLookupMap()
        {
            this.this$0 = AllSharedHybridNodes.this;
            super();
            map = new LinkedList[1];
        }
    }


    public AllSharedHybridNodes(soot.Singletons.Global g)
    {
        lookupMap = new BitVectorLookupMap();
    }

    public static AllSharedHybridNodes v()
    {
        return G.v().soot_jimple_spark_sets_AllSharedHybridNodes();
    }

    public BitVectorLookupMap lookupMap;
}
