// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayListMultimap.java

package com.google.common.collect;

import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ArrayListMultimapGwtSerializationDependencies, Multimap, Platform, CollectPreconditions, 
//            Serialization, CompactHashMap, Multiset

public final class ArrayListMultimap extends ArrayListMultimapGwtSerializationDependencies
{

    public static ArrayListMultimap create()
    {
        return new ArrayListMultimap();
    }

    public static ArrayListMultimap create(int expectedKeys, int expectedValuesPerKey)
    {
        return new ArrayListMultimap(expectedKeys, expectedValuesPerKey);
    }

    public static ArrayListMultimap create(Multimap multimap)
    {
        return new ArrayListMultimap(multimap);
    }

    private ArrayListMultimap()
    {
        this(12, 3);
    }

    private ArrayListMultimap(int expectedKeys, int expectedValuesPerKey)
    {
        super(Platform.newHashMapWithExpectedSize(expectedKeys));
        CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
        this.expectedValuesPerKey = expectedValuesPerKey;
    }

    private ArrayListMultimap(Multimap multimap)
    {
        this(multimap.keySet().size(), (multimap instanceof ArrayListMultimap) ? ((ArrayListMultimap)multimap).expectedValuesPerKey : 3);
        putAll(multimap);
    }

    List createCollection()
    {
        return new ArrayList(expectedValuesPerKey);
    }

    /**
     * @deprecated Method trimToSize is deprecated
     */

    public void trimToSize()
    {
        ArrayList arrayList;
        for(Iterator iterator = backingMap().values().iterator(); iterator.hasNext(); arrayList.trimToSize())
        {
            Collection collection = (Collection)iterator.next();
            arrayList = (ArrayList)collection;
        }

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
        expectedValuesPerKey = 3;
        int distinctKeys = Serialization.readCount(stream);
        Map map = CompactHashMap.create();
        setMap(map);
        Serialization.populateMultimap(this, stream, distinctKeys);
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile Map asMap()
    {
        return super.asMap();
    }

    public volatile boolean put(Object obj, Object obj1)
    {
        return super.put(obj, obj1);
    }

    public volatile List replaceValues(Object obj, Iterable iterable)
    {
        return super.replaceValues(obj, iterable);
    }

    public volatile List removeAll(Object obj)
    {
        return super.removeAll(obj);
    }

    public volatile List get(Object obj)
    {
        return super.get(obj);
    }

    public volatile Collection entries()
    {
        return super.entries();
    }

    public volatile Collection values()
    {
        return super.values();
    }

    public volatile void clear()
    {
        super.clear();
    }

    public volatile boolean containsKey(Object obj)
    {
        return super.containsKey(obj);
    }

    public volatile int size()
    {
        return super.size();
    }

    volatile Collection createCollection()
    {
        return createCollection();
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile Multiset keys()
    {
        return super.keys();
    }

    public volatile Set keySet()
    {
        return super.keySet();
    }

    public volatile boolean putAll(Multimap multimap)
    {
        return super.putAll(multimap);
    }

    public volatile boolean putAll(Object obj, Iterable iterable)
    {
        return super.putAll(obj, iterable);
    }

    public volatile boolean remove(Object obj, Object obj1)
    {
        return super.remove(obj, obj1);
    }

    public volatile boolean containsEntry(Object obj, Object obj1)
    {
        return super.containsEntry(obj, obj1);
    }

    public volatile boolean containsValue(Object obj)
    {
        return super.containsValue(obj);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    private static final int DEFAULT_VALUES_PER_KEY = 3;
    transient int expectedValuesPerKey;
    private static final long serialVersionUID = 0L;
}
