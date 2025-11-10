// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StoreChainOptimizer.java

package soot.baf.toolkits.base;

import java.util.*;
import soot.*;
import soot.baf.PushInst;
import soot.baf.StoreInst;
import soot.toolkits.scalar.Pair;

public class StoreChainOptimizer extends BodyTransformer
{

    public StoreChainOptimizer(soot.Singletons.Global g)
    {
    }

    public static StoreChainOptimizer v()
    {
        return G.v().soot_baf_toolkits_base_StoreChainOptimizer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Map stores = new HashMap();
        Set toRemove = new HashSet();
        Unit lastPush = null;
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(!u.getBoxesPointingToThis().isEmpty())
            {
                stores.clear();
                lastPush = null;
            } else
            if(u instanceof PushInst)
                lastPush = u;
            else
            if((u instanceof StoreInst) && lastPush != null)
            {
                StoreInst si = (StoreInst)u;
                Pair pushStorePair = (Pair)stores.get(si.getLocal());
                if(pushStorePair != null)
                {
                    toRemove.add(pushStorePair.getO1());
                    toRemove.add(pushStorePair.getO2());
                }
                stores.put(si.getLocal(), new Pair(lastPush, u));
            } else
            {
                stores.clear();
                lastPush = null;
            }
        }

        b.getUnits().removeAll(toRemove);
    }
}
