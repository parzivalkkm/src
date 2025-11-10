// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitMap.java

package soot.util;

import java.util.*;
import soot.*;
import soot.toolkits.graph.UnitGraph;

public abstract class UnitMap
    implements Map
{

    public UnitMap(Body b)
    {
        unitToResult = new HashMap();
        map(b);
    }

    public UnitMap(UnitGraph g)
    {
        this(g.getBody());
    }

    public UnitMap(Body b, int initialCapacity)
    {
        unitToResult = new HashMap(initialCapacity);
        map(b);
    }

    public UnitMap(UnitGraph g, int initialCapacity)
    {
        this(g.getBody(), initialCapacity);
    }

    public UnitMap(Body b, int initialCapacity, float loadFactor)
    {
        unitToResult = new HashMap(initialCapacity);
        init();
        map(b);
    }

    public UnitMap(UnitGraph g, int initialCapacity, float loadFactor)
    {
        this(g.getBody(), initialCapacity);
    }

    private void map(Body b)
    {
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit currentUnit = (Unit)iterator.next();
            Object o = mapTo(currentUnit);
            if(o != null)
                unitToResult.put(currentUnit, o);
        } while(true);
    }

    protected void init()
    {
    }

    protected abstract Object mapTo(Unit unit);

    public void clear()
    {
        unitToResult.clear();
    }

    public boolean containsKey(Object key)
    {
        return unitToResult.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return unitToResult.containsValue(value);
    }

    public Set entrySet()
    {
        return unitToResult.entrySet();
    }

    public boolean equals(Object o)
    {
        return unitToResult.equals(o);
    }

    public Object get(Object key)
    {
        return unitToResult.get(key);
    }

    public int hashCode()
    {
        return unitToResult.hashCode();
    }

    public boolean isEmpty()
    {
        return unitToResult.isEmpty();
    }

    public Set keySet()
    {
        return unitToResult.keySet();
    }

    public Object put(Unit key, Object value)
    {
        return unitToResult.put(key, value);
    }

    public void putAll(Map t)
    {
        unitToResult.putAll(t);
    }

    public Object remove(Object key)
    {
        return unitToResult.remove(key);
    }

    public int size()
    {
        return unitToResult.size();
    }

    public Collection values()
    {
        return unitToResult.values();
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((Unit)obj, obj1);
    }

    private final Map unitToResult;
}
