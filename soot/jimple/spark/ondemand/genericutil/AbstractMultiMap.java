// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultiMap.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.*;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            MultiMap

abstract class AbstractMultiMap
    implements MultiMap
{

    protected AbstractMultiMap(boolean create)
    {
        this.create = create;
    }

    protected abstract Set createSet();

    protected Set emptySet()
    {
        return Collections.emptySet();
    }

    public Set get(Object key)
    {
        Set ret = (Set)map.get(key);
        if(ret == null)
            if(create)
            {
                ret = createSet();
                map.put(key, ret);
            } else
            {
                ret = emptySet();
            }
        return ret;
    }

    public boolean put(Object key, Object val)
    {
        Set vals = (Set)map.get(key);
        if(vals == null)
        {
            vals = createSet();
            map.put(key, vals);
        }
        return vals.add(val);
    }

    public boolean remove(Object key, Object val)
    {
        Set elems = (Set)map.get(key);
        if(elems == null)
            return false;
        boolean ret = elems.remove(val);
        if(elems.isEmpty())
            map.remove(key);
        return ret;
    }

    public Set removeAll(Object key)
    {
        return (Set)map.remove(key);
    }

    public Set keySet()
    {
        return map.keySet();
    }

    public boolean containsKey(Object key)
    {
        return map.containsKey(key);
    }

    public int size()
    {
        int ret = 0;
        for(Iterator iterator = keySet().iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            ret += get(key).size();
        }

        return ret;
    }

    public String toString()
    {
        return map.toString();
    }

    public boolean putAll(Object key, Collection vals)
    {
        Set edges = (Set)map.get(key);
        if(edges == null)
        {
            edges = createSet();
            map.put(key, edges);
        }
        return edges.addAll(vals);
    }

    public void clear()
    {
        map.clear();
    }

    public boolean isEmpty()
    {
        return map.isEmpty();
    }

    protected final Map map = new HashMap();
    protected final boolean create;
}
