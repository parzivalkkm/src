// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSortedSetFauxverideShim.java

package com.google.common.collect;


// Referenced classes of package com.google.common.collect:
//            ImmutableSet, ImmutableSortedSet

abstract class ImmutableSortedSetFauxverideShim extends ImmutableSet
{

    ImmutableSortedSetFauxverideShim()
    {
    }

    /**
     * @deprecated Method builder is deprecated
     */

    public static ImmutableSortedSet.Builder builder()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method builderWithExpectedSize is deprecated
     */

    public static ImmutableSortedSet.Builder builderWithExpectedSize(int expectedSize)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedSet of(Object element)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedSet of(Object e1, Object e2)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedSet of(Object e1, Object e2, Object e3)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedSet of(Object e1, Object e2, Object e3, Object e4)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static ImmutableSortedSet of(Object e1, Object e2, Object e3, Object e4, Object e5)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method of is deprecated
     */

    public static transient ImmutableSortedSet of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object remaining[])
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method copyOf is deprecated
     */

    public static ImmutableSortedSet copyOf(Object elements[])
    {
        throw new UnsupportedOperationException();
    }
}
