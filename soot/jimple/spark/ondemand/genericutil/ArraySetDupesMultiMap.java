// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySetDupesMultiMap.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Collection;
import java.util.Set;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            AbstractMultiMap, ArraySet

public class ArraySetDupesMultiMap extends AbstractMultiMap
{

    public ArraySetDupesMultiMap(boolean create)
    {
        super(create);
    }

    public ArraySetDupesMultiMap()
    {
        this(false);
    }

    protected Set createSet()
    {
        return new ArraySet(1, false);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    public volatile void clear()
    {
        super.clear();
    }

    public volatile boolean putAll(Object obj, Collection collection)
    {
        return super.putAll(obj, collection);
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int size()
    {
        return super.size();
    }

    public volatile boolean containsKey(Object obj)
    {
        return super.containsKey(obj);
    }

    public volatile Set keySet()
    {
        return super.keySet();
    }

    public volatile Set removeAll(Object obj)
    {
        return super.removeAll(obj);
    }

    public volatile boolean remove(Object obj, Object obj1)
    {
        return super.remove(obj, obj1);
    }

    public volatile boolean put(Object obj, Object obj1)
    {
        return super.put(obj, obj1);
    }

    public volatile Set get(Object obj)
    {
        return super.get(obj);
    }
}
