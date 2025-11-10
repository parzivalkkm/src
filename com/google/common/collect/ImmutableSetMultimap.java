// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSetMultimap.java

package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultimap, ImmutableSet, ImmutableSortedSet, SetMultimap, 
//            ImmutableMap, EmptyImmutableSetMultimap, Multimap, Serialization, 
//            ImmutableCollection, UnmodifiableIterator, Platform, Ordering

public class ImmutableSetMultimap extends ImmutableMultimap
    implements SetMultimap
{
    private static final class SetFieldSettersHolder
    {

        static final Serialization.FieldSetter EMPTY_SET_FIELD_SETTER = Serialization.getFieldSetter(com/google/common/collect/ImmutableSetMultimap, "emptySet");


        private SetFieldSettersHolder()
        {
        }
    }

    private static final class EntrySet extends ImmutableSet
    {

        public boolean contains(Object object)
        {
            if(object instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)object;
                return multimap.containsEntry(entry.getKey(), entry.getValue());
            } else
            {
                return false;
            }
        }

        public int size()
        {
            return multimap.size();
        }

        public UnmodifiableIterator iterator()
        {
            return multimap.entryIterator();
        }

        boolean isPartialView()
        {
            return false;
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableSetMultimap multimap;

        EntrySet(ImmutableSetMultimap multimap)
        {
            this.multimap = multimap;
        }
    }

    public static final class Builder extends ImmutableMultimap.Builder
    {

        Collection newMutableValueCollection()
        {
            return Platform.preservesInsertionOrderOnAddsSet();
        }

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
            return putAll(key, ((Iterable) (Arrays.asList(values))));
        }

        public Builder putAll(Multimap multimap)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = multimap.asMap().entrySet().iterator(); iterator.hasNext(); putAll(entry.getKey(), (Iterable)entry.getValue()))
                entry = (java.util.Map.Entry)iterator.next();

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

        public ImmutableSetMultimap build()
        {
            Collection mapEntries = builderMap.entrySet();
            if(keyComparator != null)
                mapEntries = Ordering.from(keyComparator).onKeys().immutableSortedCopy(mapEntries);
            return ImmutableSetMultimap.fromMapEntries(mapEntries, valueComparator);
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


    public static ImmutableSetMultimap of()
    {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static ImmutableSetMultimap of(Object k1, Object v1)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        return builder.build();
    }

    public static ImmutableSetMultimap of(Object k1, Object v1, Object k2, Object v2)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        return builder.build();
    }

    public static ImmutableSetMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        builder.put(k3, v3);
        return builder.build();
    }

    public static ImmutableSetMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        Builder builder = builder();
        builder.put(k1, v1);
        builder.put(k2, v2);
        builder.put(k3, v3);
        builder.put(k4, v4);
        return builder.build();
    }

    public static ImmutableSetMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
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

    public static ImmutableSetMultimap copyOf(Multimap multimap)
    {
        return copyOf(multimap, null);
    }

    private static ImmutableSetMultimap copyOf(Multimap multimap, Comparator valueComparator)
    {
        Preconditions.checkNotNull(multimap);
        if(multimap.isEmpty() && valueComparator == null)
            return of();
        if(multimap instanceof ImmutableSetMultimap)
        {
            ImmutableSetMultimap kvMultimap = (ImmutableSetMultimap)multimap;
            if(!kvMultimap.isPartialView())
                return kvMultimap;
        }
        return fromMapEntries(multimap.asMap().entrySet(), valueComparator);
    }

    public static ImmutableSetMultimap copyOf(Iterable entries)
    {
        return (new Builder()).putAll(entries).build();
    }

    static ImmutableSetMultimap fromMapEntries(Collection mapEntries, Comparator valueComparator)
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
            ImmutableSet set = valueSet(valueComparator, values);
            if(!set.isEmpty())
            {
                builder.put(key, set);
                size += set.size();
            }
        } while(true);
        return new ImmutableSetMultimap(builder.build(), size, valueComparator);
    }

    ImmutableSetMultimap(ImmutableMap map, int size, Comparator valueComparator)
    {
        super(map, size);
        emptySet = emptySet(valueComparator);
    }

    public ImmutableSet get(Object key)
    {
        ImmutableSet set = (ImmutableSet)map.get(key);
        return (ImmutableSet)MoreObjects.firstNonNull(set, emptySet);
    }

    public ImmutableSetMultimap inverse()
    {
        ImmutableSetMultimap result = inverse;
        return result != null ? result : (inverse = invert());
    }

    private ImmutableSetMultimap invert()
    {
        Builder builder = builder();
        java.util.Map.Entry entry;
        for(UnmodifiableIterator unmodifiableiterator = entries().iterator(); unmodifiableiterator.hasNext(); builder.put(entry.getValue(), entry.getKey()))
            entry = (java.util.Map.Entry)unmodifiableiterator.next();

        ImmutableSetMultimap invertedMultimap = builder.build();
        invertedMultimap.inverse = this;
        return invertedMultimap;
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public ImmutableSet removeAll(Object key)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method replaceValues is deprecated
     */

    public ImmutableSet replaceValues(Object key, Iterable values)
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableSet entries()
    {
        ImmutableSet result = entries;
        return result != null ? result : (entries = new EntrySet(this));
    }

    private static ImmutableSet valueSet(Comparator valueComparator, Collection values)
    {
        return ((ImmutableSet) (valueComparator != null ? ImmutableSortedSet.copyOf(valueComparator, values) : ImmutableSet.copyOf(values)));
    }

    private static ImmutableSet emptySet(Comparator valueComparator)
    {
        return ((ImmutableSet) (valueComparator != null ? ImmutableSortedSet.emptySet(valueComparator) : ImmutableSet.of()));
    }

    private static ImmutableSet.Builder valuesBuilder(Comparator valueComparator)
    {
        return ((ImmutableSet.Builder) (valueComparator != null ? new ImmutableSortedSet.Builder(valueComparator) : new ImmutableSet.Builder()));
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(valueComparator());
        Serialization.writeMultimap(this, stream);
    }

    Comparator valueComparator()
    {
        return (emptySet instanceof ImmutableSortedSet) ? ((ImmutableSortedSet)emptySet).comparator() : null;
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        Comparator valueComparator = (Comparator)stream.readObject();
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
            ImmutableSet.Builder valuesBuilder = valuesBuilder(valueComparator);
            for(int j = 0; j < valueCount; j++)
                valuesBuilder.add(stream.readObject());

            ImmutableSet valueSet = valuesBuilder.build();
            if(valueSet.size() != valueCount)
                throw new InvalidObjectException((new StringBuilder()).append("Duplicate key-value pairs exist for key ").append(key).toString());
            builder.put(key, valueSet);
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
        SetFieldSettersHolder.EMPTY_SET_FIELD_SETTER.set(this, emptySet(valueComparator));
    }

    public volatile ImmutableCollection entries()
    {
        return entries();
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

    public volatile Collection entries()
    {
        return entries();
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

    public volatile Set entries()
    {
        return entries();
    }

    public volatile Set replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile Set removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Set get(Object obj)
    {
        return get(obj);
    }

    private final transient ImmutableSet emptySet;
    private transient ImmutableSetMultimap inverse;
    private transient ImmutableSet entries;
    private static final long serialVersionUID = 0L;
}
