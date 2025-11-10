// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMapEntrySet.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            ImmutableSet, ImmutableMap, ImmutableList, UnmodifiableIterator

abstract class ImmutableMapEntrySet extends ImmutableSet
{
    private static class EntrySetSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return map.entrySet();
        }

        final ImmutableMap map;
        private static final long serialVersionUID = 0L;

        EntrySetSerializedForm(ImmutableMap map)
        {
            this.map = map;
        }
    }

    static final class RegularEntrySet extends ImmutableMapEntrySet
    {

        ImmutableMap map()
        {
            return map;
        }

        int copyIntoArray(Object dst[], int offset)
        {
            return entries.copyIntoArray(dst, offset);
        }

        public UnmodifiableIterator iterator()
        {
            return entries.iterator();
        }

        ImmutableList createAsList()
        {
            return entries;
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableMap map;
        private final transient ImmutableList entries;

        RegularEntrySet(ImmutableMap map, java.util.Map.Entry entries[])
        {
            this(map, ImmutableList.asImmutableList(entries));
        }

        RegularEntrySet(ImmutableMap map, ImmutableList entries)
        {
            this.map = map;
            this.entries = entries;
        }
    }


    ImmutableMapEntrySet()
    {
    }

    abstract ImmutableMap map();

    public int size()
    {
        return map().size();
    }

    public boolean contains(Object object)
    {
        if(object instanceof java.util.Map.Entry)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)object;
            Object value = map().get(entry.getKey());
            return value != null && value.equals(entry.getValue());
        } else
        {
            return false;
        }
    }

    boolean isPartialView()
    {
        return map().isPartialView();
    }

    boolean isHashCodeFast()
    {
        return map().isHashCodeFast();
    }

    public int hashCode()
    {
        return map().hashCode();
    }

    Object writeReplace()
    {
        return new EntrySetSerializedForm(map());
    }
}
