// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMapKeySet.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            IndexedImmutableSet, ImmutableMap, ImmutableSet, ImmutableList, 
//            UnmodifiableIterator

final class ImmutableMapKeySet extends IndexedImmutableSet
{
    private static class KeySetSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return map.keySet();
        }

        final ImmutableMap map;
        private static final long serialVersionUID = 0L;

        KeySetSerializedForm(ImmutableMap map)
        {
            this.map = map;
        }
    }


    ImmutableMapKeySet(ImmutableMap map)
    {
        this.map = map;
    }

    public int size()
    {
        return map.size();
    }

    public UnmodifiableIterator iterator()
    {
        return map.keyIterator();
    }

    public boolean contains(Object object)
    {
        return map.containsKey(object);
    }

    Object get(int index)
    {
        return ((java.util.Map.Entry)map.entrySet().asList().get(index)).getKey();
    }

    boolean isPartialView()
    {
        return true;
    }

    Object writeReplace()
    {
        return new KeySetSerializedForm(map);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final ImmutableMap map;
}
