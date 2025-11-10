// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSortedMapFauxverideShim.java

package com.google.common.collect;


// Referenced classes of package com.google.common.collect:
//            ImmutableMap, ImmutableSortedMap

abstract class ImmutableSortedMapFauxverideShim extends ImmutableMap
{

    ImmutableSortedMapFauxverideShim()
    {
    }

    /**
     * @deprecated Method builder is deprecated
     */

    public static ImmutableSortedMap.Builder builder()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method builderWithExpectedSize is deprecated
     */

    public static ImmutableSortedMap.Builder builderWithExpectedSize(int expectedSize)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedMap of(Object k1, Object v1)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedMap of(Object k1, Object v1, Object k2, Object v2)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
            Object k5, Object v5)
    {
        throw new UnsupportedOperationException();
    }
}
