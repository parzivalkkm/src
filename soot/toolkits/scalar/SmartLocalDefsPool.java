// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmartLocalDefsPool.java

package soot.toolkits.scalar;

import com.google.common.collect.Maps;
import java.util.Map;
import soot.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;

// Referenced classes of package soot.toolkits.scalar:
//            Pair, SmartLocalDefs, SimpleLiveLocals

public class SmartLocalDefsPool
{

    public SmartLocalDefs getSmartLocalDefsFor(Body b)
    {
        Pair modCountAndSLD = (Pair)pool.get(b);
        if(modCountAndSLD != null && ((Long)modCountAndSLD.o1).longValue() == b.getModificationCount())
        {
            return (SmartLocalDefs)modCountAndSLD.o2;
        } else
        {
            soot.toolkits.graph.ExceptionalUnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
            SmartLocalDefs newSLD = new SmartLocalDefs(g, new SimpleLiveLocals(g));
            pool.put(b, new Pair(Long.valueOf(b.getModificationCount()), newSLD));
            return newSLD;
        }
    }

    public void clear()
    {
        pool.clear();
    }

    public static SmartLocalDefsPool v()
    {
        return G.v().soot_toolkits_scalar_SmartLocalDefsPool();
    }

    public SmartLocalDefsPool(soot.Singletons.Global g)
    {
        pool = Maps.newHashMap();
    }

    public void invalidate(Body b)
    {
        pool.remove(b);
    }

    protected Map pool;
}
