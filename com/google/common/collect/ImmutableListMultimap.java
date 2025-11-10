// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableListMultimap.java

package com.google.common.collect;

import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultimap, ImmutableList, ListMultimap, ImmutableMap, 
//            EmptyImmutableListMultimap, Multimap, ImmutableCollection, Serialization

public class ImmutableListMultimap extends ImmutableMultimap
    implements ListMultimap
{
    public static final class Builder extends ImmutableMultimap.Builder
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

        public Builder putAll(Iterable entries)
        {
            super.putAll(entries);
            return this;
        }

        public Builder putAll(Object key, Iterable values)
        {
            super.putAll(key, values);
            return this;
        }

        public transient Builder putAll(Object key, Object values[])
        {
            super.putAll(key, values);
            return this;
        }

        public Builder putAll(Multimap multimap)
        {
            super.putAll(multimap);
            return this;
        }

        public Builder orderKeysBy(Comparator keyComparator)
        {
            super.orderKeysBy(keyComparator);
            return this;
        }

        public Builder orderValuesBy(Comparator valueComparator)
        {
            super.orderValuesBy(valueComparator);
            return this;
        }

        public ImmutableListMultimap build()
        {
            return (ImmutableListMultimap)super.build();
        }

        public volatile ImmutableMultimap build()
        {
            return build();
        }

        public volatile ImmutableMultimap.Builder orderValuesBy(Comparator comparator)
        {
            return orderValuesBy(comparator);
        }

        public volatile ImmutableMultimap.Builder orderKeysBy(Comparator comparator)
        {
            return orderKeysBy(comparator);
        }

        public volatile ImmutableMultimap.Builder putAll(Multimap multimap)
        {
            return putAll(multimap);
        }

        public volatile ImmutableMultimap.Builder putAll(Object obj, Object aobj[])
        {
            return putAll(obj, aobj);
        }

        public volatile ImmutableMultimap.Builder putAll(Object obj, Iterable iterable)
        {
            return putAll(obj, iterable);
        }

        public volatile ImmutableMultimap.Builder putAll(Iterable iterable)
        {
            return putAll(iterable);
        }

        public volatile ImmutableMultimap.Builder put(java.util.Map.Entry entry)
        {
            return put(entry);
        }

        public volatile ImmutableMultimap.Builder put(Object obj, Object obj1)
        {
            return put(obj, obj1);
        }

        public Builder()
        {
        }
    }


    public static ImmutableListMultimap of()
    {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static ImmutableListMultimap of(Object k1, Object v1)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        return builder.build();
    }

    public static ImmutableListMultimap of(Object k1, Object v1, Object k2, Object v2)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        return builder.build();
    }

    public static ImmutableListMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        builder.put(k3, v3);
        return builder.build();
    }

    public static ImmutableListMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        builder.put(k3, v3);
        builder.put(k4, v4);
        return builder.build();
    }

    public static ImmutableListMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
            Object k5, Object v5)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        builder.put(k3, v3);
        builder.put(k4, v4);
        builder.put(k5, v5);
        return builder.build();
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static ImmutableListMultimap copyOf(Multimap multimap)
    {
        if(multimap.isEmpty())
            return of();
        if(multimap instanceof ImmutableListMultimap)
        {
            ImmutableListMultimap kvMultimap = (ImmutableListMultimap)multimap;
            if(!kvMultimap.isPartialView())
                return kvMultimap;
        }
        return fromMapEntries(multimap.asMap().entrySet(), null);
    }

    public static ImmutableListMultimap copyOf(Iterable entries)
    {
        return (new Builder()).putAll(entries).build();
    }

    static ImmutableListMultimap fromMapEntries(Collection mapEntries, Comparator valueComparator)
    {
        if(mapEntries.isEmpty())
            return of();
        ImmutableMap.Builder builder = new ImmutableMap.Builder(mapEntries.size());
        int size = 0;
        Iterator iterator = mapEntries.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Object key = entry.getKey();
            Collection values = (Collection)entry.getValue();
            ImmutableList list = valueComparator != null ? ImmutableList.sortedCopyOf(valueComparator, values) : ImmutableList.copyOf(values);
            if(!list.isEmpty())
            {
                builder.put(key, list);
                size += list.size();
            }
        } while(true);
        return new ImmutableListMultimap(builder.build(), size);
    }

    ImmutableListMultimap(ImmutableMap map, int size)
    {
        super(map, size);
    }

    public ImmutableList get(Object key)
    {
        ImmutableList list = (ImmutableList)map.get(key);
        return list != null ? list : ImmutableList.of();
    }

    public ImmutableListMultimap inverse()
    {
        ImmutableListMultimap result = inverse;
        return result != null ? result : (inverse = invert());
    }

    private ImmutableListMultimap invert()
    {
        Builder builder = builder();
        java.util.Map.Entry entry;
        for(UnmodifiableIterator unmodifiableiterator = entries().iterator(); unmodifiableiterator.hasNext(); builder.put(entry.getValue(), entry.getKey()))
            entry = (java.util.Map.Entry)unmodifiableiterator.next();

        ImmutableListMultimap invertedMultimap = builder.build();
        invertedMultimap.inverse = this;
        return invertedMultimap;
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public ImmutableList removeAll(Object key)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method replaceValues is deprecated
     */

    public ImmutableList replaceValues(Object key, Iterable values)
    {
        throw new UnsupportedOperationException();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        Serialization.writeMultimap(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        int keyCount = stream.readInt();
        if(keyCount < 0)
            throw new InvalidObjectException((new StringBuilder()).append("Invalid key count ").append(keyCount).toString());
        ImmutableMap.Builder builder = ImmutableMap.builder();
        int tmpSize = 0;
        for(int i = 0; i < keyCount; i++)
        {
            Object key = stream.readObject();
            int valueCount = stream.readInt();
            if(valueCount <= 0)
                throw new InvalidObjectException((new StringBuilder()).append("Invalid value count ").append(valueCount).toString());
            ImmutableList.Builder valuesBuilder = ImmutableList.builder();
            for(int j = 0; j < valueCount; j++)
                valuesBuilder.add(stream.readObject());

            builder.put(key, valuesBuilder.build());
            tmpSize += valueCount;
        }

        ImmutableMap tmpMap;
        try
        {
            tmpMap = builder.build();
        }
        catch(IllegalArgumentException e)
        {
            throw (InvalidObjectException)(new InvalidObjectException(e.getMessage())).initCause(e);
        }
        ImmutableMultimap.FieldSettersHolder.MAP_FIELD_SETTER.set(this, tmpMap);
        ImmutableMultimap.FieldSettersHolder.SIZE_FIELD_SETTER.set(this, tmpSize);
    }

    public volatile ImmutableMultimap inverse()
    {
        return inverse();
    }

    public volatile ImmutableCollection get(Object obj)
    {
        return get(obj);
    }

    public volatile ImmutableCollection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile ImmutableCollection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile List replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile List removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile List get(Object obj)
    {
        return get(obj);
    }

    private transient ImmutableListMultimap inverse;
    private static final long serialVersionUID = 0L;
}
