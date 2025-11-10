// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SharedBitSetCache.java

package soot.util;

import soot.G;
import soot.Singletons;

// Referenced classes of package soot.util:
//            BitVector

public final class SharedBitSetCache
{

    public SharedBitSetCache(soot.Singletons.Global g)
    {
        cache = new BitVector[32749];
        orAndAndNotCache = new BitVector[32749];
    }

    public static SharedBitSetCache v()
    {
        return G.v().soot_util_SharedBitSetCache();
    }

    public BitVector canonicalize(BitVector set)
    {
        int hash = set.hashCode();
        if(hash < 0)
            hash = -hash;
        hash %= 32749;
        BitVector hashed = cache[hash];
        if(hashed != null && hashed.equals(set))
        {
            return hashed;
        } else
        {
            cache[hash] = set;
            return set;
        }
    }

    public static final int size = 32749;
    public BitVector cache[];
    public BitVector orAndAndNotCache[];
}
