// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultValueMap.java

package heros.utilities;

import java.util.*;

public abstract class DefaultValueMap
    implements Map
{

    public DefaultValueMap()
    {
        map = new HashMap();
    }

    public int size()
    {
        return map.size();
    }

    public boolean isEmpty()
    {
        return map.isEmpty();
    }

    public boolean containsKey(Object key)
    {
        return map.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return map.containsValue(value);
    }

    protected abstract Object createItem(Object obj);

    public Object getOrCreate(Object key)
    {
        if(!map.containsKey(key))
        {
            Object value = createItem(key);
            map.put(key, value);
            return value;
        } else
        {
            return map.get(key);
        }
    }

    public Object get(Object key)
    {
        return map.get(key);
    }

    public Object put(Object key, Object value)
    {
        return map.put(key, value);
    }

    public Object remove(Object key)
    {
        return map.remove(key);
    }

    public void putAll(Map m)
    {
        map.putAll(m);
    }

    public void clear()
    {
        map.clear();
    }

    public Set keySet()
    {
        return map.keySet();
    }

    public Collection values()
    {
        return map.values();
    }

    public Set entrySet()
    {
        return map.entrySet();
    }

    private HashMap map;
}
