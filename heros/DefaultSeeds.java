// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSeeds.java

package heros;

import java.util.*;

public class DefaultSeeds
{

    public DefaultSeeds()
    {
    }

    public static Map make(Iterable units, Object zeroNode)
    {
        Map res = new HashMap();
        Object n;
        for(Iterator iterator = units.iterator(); iterator.hasNext(); res.put(n, Collections.singleton(zeroNode)))
            n = iterator.next();

        return res;
    }
}
