// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableUtils.java

package org.jf.util;

import com.google.common.collect.*;

public class ImmutableUtils
{

    public ImmutableUtils()
    {
    }

    public static ImmutableList nullToEmptyList(ImmutableList list)
    {
        if(list == null)
            return ImmutableList.of();
        else
            return list;
    }

    public static ImmutableSet nullToEmptySet(ImmutableSet set)
    {
        if(set == null)
            return ImmutableSet.of();
        else
            return set;
    }

    public static ImmutableSortedSet nullToEmptySortedSet(ImmutableSortedSet set)
    {
        if(set == null)
            return ImmutableSortedSet.of();
        else
            return set;
    }
}
