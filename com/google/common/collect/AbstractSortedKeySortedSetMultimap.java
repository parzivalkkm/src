// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSortedKeySortedSetMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractSortedSetMultimap

abstract class AbstractSortedKeySortedSetMultimap extends AbstractSortedSetMultimap
{

    AbstractSortedKeySortedSetMultimap(SortedMap map)
    {
        super(map);
    }

    public SortedMap asMap()
    {
        return (SortedMap)super.asMap();
    }

    SortedMap backingMap()
    {
        return (SortedMap)super.backingMap();
    }

    public SortedSet keySet()
    {
        return (SortedSet)super.keySet();
    }

    Set createKeySet()
    {
        return createMaybeNavigableKeySet();
    }

    public volatile Map asMap()
    {
        return asMap();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    volatile Map backingMap()
    {
        return backingMap();
    }
}
