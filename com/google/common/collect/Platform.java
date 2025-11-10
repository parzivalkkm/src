// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.java

package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            CompactHashMap, CompactLinkedHashMap, CompactHashSet, CompactLinkedHashSet, 
//            MapMaker

final class Platform
{

    static Map newHashMapWithExpectedSize(int expectedSize)
    {
        return CompactHashMap.createWithExpectedSize(expectedSize);
    }

    static Map newLinkedHashMapWithExpectedSize(int expectedSize)
    {
        return CompactLinkedHashMap.createWithExpectedSize(expectedSize);
    }

    static Set newHashSetWithExpectedSize(int expectedSize)
    {
        return CompactHashSet.createWithExpectedSize(expectedSize);
    }

    static Set newLinkedHashSetWithExpectedSize(int expectedSize)
    {
        return CompactLinkedHashSet.createWithExpectedSize(expectedSize);
    }

    static Map preservesInsertionOrderOnPutsMap()
    {
        return CompactHashMap.create();
    }

    static Set preservesInsertionOrderOnAddsSet()
    {
        return CompactHashSet.create();
    }

    static Object[] newArray(Object reference[], int length)
    {
        Class type = ((Object) (reference)).getClass().getComponentType();
        Object result[] = (Object[])(Object[])Array.newInstance(type, length);
        return result;
    }

    static Object[] copy(Object source[], int from, int to, Object arrayOfType[])
    {
        return Arrays.copyOfRange(source, from, to, ((Object) (arrayOfType)).getClass());
    }

    static MapMaker tryWeakKeys(MapMaker mapMaker)
    {
        return mapMaker.weakKeys();
    }

    static int reduceIterationsIfGwt(int iterations)
    {
        return iterations;
    }

    static int reduceExponentIfGwt(int exponent)
    {
        return exponent;
    }

    private Platform()
    {
    }
}
