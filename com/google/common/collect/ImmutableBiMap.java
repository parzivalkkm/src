// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableBiMap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMap, RegularImmutableBiMap, BiMap, CollectPreconditions, 
//            ImmutableCollection, ImmutableSet

public abstract class ImmutableBiMap extends ImmutableMap
    implements BiMap
{
    private static class SerializedForm extends ImmutableMap.SerializedForm
    {

        Object readResolve()
        {
            Builder builder = new Builder();
            return createMap(builder);
        }

        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableBiMap bimap)
        {
            super(bimap);
        }
    }

    public static final class Builder extends ImmutableMap.Builder
    {

        public Builder put(Object key, Object value)
        {
            super.put(key, value);
            return this;
        }

        public Builder put(java.util.Map.Entry entry)
        {
            super.put(entry);
            return this;
        }

        public Builder putAll(Map map)
        {
            super.putAll(map);
            return this;
        }

        public Builder putAll(Iterable entries)
        {
            super.putAll(entries);
            return this;
        }

        public Builder orderEntriesByValue(Comparator valueComparator)
        {
            super.orderEntriesByValue(valueComparator);
            return this;
        }

        public ImmutableBiMap build()
        {
            if(size == 0)
            {
                return ImmutableBiMap.of();
            } else
            {
                sortEntries();
                entriesUsed = true;
                return new RegularImmutableBiMap(alternatingKeysAndValues, size);
            }
        }

        public volatile ImmutableMap build()
        {
            return build();
        }

        public volatile ImmutableMap.Builder orderEntriesByValue(Comparator comparator)
        {
            return orderEntriesByValue(comparator);
        }

        public volatile ImmutableMap.Builder putAll(Iterable iterable)
        {
            return putAll(iterable);
        }

        public volatile ImmutableMap.Builder putAll(Map map)
        {
            return putAll(map);
        }

        public volatile ImmutableMap.Builder put(java.util.Map.Entry entry)
        {
            return put(entry);
        }

        public volatile ImmutableMap.Builder put(Object obj, Object obj1)
        {
            return put(obj, obj1);
        }

        public Builder()
        {
        }

        Builder(int size)
        {
            super(size);
        }
    }


    public static ImmutableBiMap of()
    {
        return RegularImmutableBiMap.EMPTY;
    }

    public static ImmutableBiMap of(Object k1, Object v1)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        return new RegularImmutableBiMap(new Object[] {
            k1, v1
        }, 1);
    }

    public static ImmutableBiMap of(Object k1, Object v1, Object k2, Object v2)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        return new RegularImmutableBiMap(new Object[] {
            k1, v1, k2, v2
        }, 2);
    }

    public static ImmutableBiMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        return new RegularImmutableBiMap(new Object[] {
            k1, v1, k2, v2, k3, v3
        }, 3);
    }

    public static ImmutableBiMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        CollectPreconditions.checkEntryNotNull(k4, v4);
        return new RegularImmutableBiMap(new Object[] {
            k1, v1, k2, v2, k3, v3, k4, v4
        }, 4);
    }

    public static ImmutableBiMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
            Object k5, Object v5)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        CollectPreconditions.checkEntryNotNull(k4, v4);
        CollectPreconditions.checkEntryNotNull(k5, v5);
        return new RegularImmutableBiMap(new Object[] {
            k1, v1, k2, v2, k3, v3, k4, v4, k5, v5
        }, 5);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static Builder builderWithExpectedSize(int expectedSize)
    {
        CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new Builder(expectedSize);
    }

    public static ImmutableBiMap copyOf(Map map)
    {
        if(map instanceof ImmutableBiMap)
        {
            ImmutableBiMap bimap = (ImmutableBiMap)map;
            if(!bimap.isPartialView())
                return bimap;
        }
        return copyOf(((Iterable) (map.entrySet())));
    }

    public static ImmutableBiMap copyOf(Iterable entries)
    {
        int estimatedSize = (entries instanceof Collection) ? ((Collection)entries).size() : 4;
        return (new Builder(estimatedSize)).putAll(entries).build();
    }

    ImmutableBiMap()
    {
    }

    public abstract ImmutableBiMap inverse();

    public ImmutableSet values()
    {
        return inverse().keySet();
    }

    final ImmutableSet createValues()
    {
        throw new AssertionError("should never be called");
    }

    /**
     * @deprecated Method forcePut is deprecated
     */

    public Object forcePut(Object key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    Object writeReplace()
    {
        return new SerializedForm(this);
    }

    volatile ImmutableCollection createValues()
    {
        return createValues();
    }

    public volatile ImmutableCollection values()
    {
        return values();
    }

    public volatile Collection values()
    {
        return values();
    }

    public volatile BiMap inverse()
    {
        return inverse();
    }

    public volatile Set values()
    {
        return values();
    }
}
