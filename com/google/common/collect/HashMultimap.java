// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            HashMultimapGwtSerializationDependencies, Platform, Multimap, Serialization, 
//            Multiset

public final class HashMultimap extends HashMultimapGwtSerializationDependencies
{

    public static HashMultimap create()
    {
        return new HashMultimap();
    }

    public static HashMultimap create(int expectedKeys, int expectedValuesPerKey)
    {
        return new HashMultimap(expectedKeys, expectedValuesPerKey);
    }

    public static HashMultimap create(Multimap multimap)
    {
        return new HashMultimap(multimap);
    }

    private HashMultimap()
    {
        this(12, 2);
    }

    private HashMultimap(int expectedKeys, int expectedValuesPerKey)
    {
        super(Platform.newHashMapWithExpectedSize(expectedKeys));
        this.expectedValuesPerKey = 2;
        Preconditions.checkArgument(expectedValuesPerKey >= 0);
        this.expectedValuesPerKey = expectedValuesPerKey;
    }

    private HashMultimap(Multimap multimap)
    {
        super(Platform.newHashMapWithExpectedSize(multimap.keySet().size()));
        expectedValuesPerKey = 2;
        putAll(multimap);
    }

    Set createCollection()
    {
        return Platform.newHashSetWithExpectedSize(expectedValuesPerKey);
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
        expectedValuesPerKey = 2;
        int distinctKeys = Serialization.readCount(stream);
        Map map = Platform.newHashMapWithExpectedSize(12);
        setMap(map);
        Serialization.populateMultimap(this, stream, distinctKeys);
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile boolean put(Object obj, Object obj1)
    {
        return super.put(obj, obj1);
    }

    public volatile Map asMap()
    {
        return super.asMap();
    }

    public volatile Set replaceValues(Object obj, Iterable iterable)
    {
        return super.replaceValues(obj, iterable);
    }

    public volatile Set removeAll(Object obj)
    {
        return super.removeAll(obj);
    }

    public volatile Set entries()
    {
        return super.entries();
    }

    public volatile Set get(Object obj)
    {
        return super.get(obj);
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

    private static final int DEFAULT_VALUES_PER_KEY = 2;
    transient int expectedValuesPerKey;
    private static final long serialVersionUID = 0L;
}
