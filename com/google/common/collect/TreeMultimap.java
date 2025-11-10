// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractSortedKeySortedSetMultimap, Ordering, Serialization, Multimap, 
//            Multiset

public class TreeMultimap extends AbstractSortedKeySortedSetMultimap
{

    public static TreeMultimap create()
    {
        return new TreeMultimap(Ordering.natural(), Ordering.natural());
    }

    public static TreeMultimap create(Comparator keyComparator, Comparator valueComparator)
    {
        return new TreeMultimap((Comparator)Preconditions.checkNotNull(keyComparator), (Comparator)Preconditions.checkNotNull(valueComparator));
    }

    public static TreeMultimap create(Multimap multimap)
    {
        return new TreeMultimap(Ordering.natural(), Ordering.natural(), multimap);
    }

    TreeMultimap(Comparator keyComparator, Comparator valueComparator)
    {
        super(new TreeMap(keyComparator));
        this.keyComparator = keyComparator;
        this.valueComparator = valueComparator;
    }

    private TreeMultimap(Comparator keyComparator, Comparator valueComparator, Multimap multimap)
    {
        this(keyComparator, valueComparator);
        putAll(multimap);
    }

    Map createAsMap()
    {
        return createMaybeNavigableAsMap();
    }

    SortedSet createCollection()
    {
        return new TreeSet(valueComparator);
    }

    Collection createCollection(Object key)
    {
        if(key == null)
            keyComparator().compare(key, key);
        return super.createCollection(key);
    }

    /**
     * @deprecated Method keyComparator is deprecated
     */

    public Comparator keyComparator()
    {
        return keyComparator;
    }

    public Comparator valueComparator()
    {
        return valueComparator;
    }

    public NavigableSet get(Object key)
    {
        return (NavigableSet)super.get(key);
    }

    public NavigableSet keySet()
    {
        return (NavigableSet)super.keySet();
    }

    public NavigableMap asMap()
    {
        return (NavigableMap)super.asMap();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(keyComparator());
        stream.writeObject(valueComparator());
        Serialization.writeMultimap(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        keyComparator = (Comparator)Preconditions.checkNotNull((Comparator)stream.readObject());
        valueComparator = (Comparator)Preconditions.checkNotNull((Comparator)stream.readObject());
        setMap(new TreeMap(keyComparator));
        Serialization.populateMultimap(this, stream);
    }

    public volatile SortedSet keySet()
    {
        return keySet();
    }

    public volatile SortedMap asMap()
    {
        return asMap();
    }

    public volatile Collection values()
    {
        return super.values();
    }

    public volatile Map asMap()
    {
        return asMap();
    }

    public volatile SortedSet replaceValues(Object obj, Iterable iterable)
    {
        return super.replaceValues(obj, iterable);
    }

    public volatile SortedSet removeAll(Object obj)
    {
        return super.removeAll(obj);
    }

    public volatile SortedSet get(Object obj)
    {
        return get(obj);
    }

    public volatile Set get(Object obj)
    {
        return get(obj);
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile boolean put(Object obj, Object obj1)
    {
        return super.put(obj, obj1);
    }

    public volatile Set entries()
    {
        return super.entries();
    }

    volatile Set createCollection()
    {
        return createCollection();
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

    private transient Comparator keyComparator;
    private transient Comparator valueComparator;
    private static final long serialVersionUID = 0L;
}
