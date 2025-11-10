// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentIdentityHashMultiMap.java

package soot.jimple.infoflow.collect;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import soot.util.AbstractMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.collect:
//            ConcurrentIdentityHashMap

public class ConcurrentIdentityHashMultiMap extends AbstractMultiMap
{

    public ConcurrentIdentityHashMultiMap()
    {
        m = new ConcurrentIdentityHashMap();
    }

    public ConcurrentIdentityHashMultiMap(MultiMap m)
    {
        this.m = new ConcurrentIdentityHashMap();
        putAll(m);
    }

    public int numKeys()
    {
        return m.size();
    }

    public boolean containsKey(Object key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        for(Iterator iterator = m.values().iterator(); iterator.hasNext();)
        {
            Map s = (Map)iterator.next();
            if(s.containsKey(value))
                return true;
        }

        return false;
    }

    protected ConcurrentMap newSet()
    {
        return new ConcurrentHashMap();
    }

    private ConcurrentMap findSet(Object key)
    {
        ConcurrentMap s = (ConcurrentMap)m.get(key);
        if(s == null)
            synchronized(this)
            {
                s = (ConcurrentMap)m.get(key);
                if(s == null)
                {
                    s = newSet();
                    m.put(key, s);
                }
            }
        return s;
    }

    public boolean put(Object key, Object value)
    {
        return findSet(key).put(value, value) == null;
    }

    public Object putIfAbsent(Object key, Object value)
    {
        return findSet(key).putIfAbsent(value, value);
    }

    public boolean putAll(Object key, Set values)
    {
        if(values.isEmpty())
            return false;
        Map set = findSet(key);
        boolean ok = false;
        Iterator iterator = values.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object v = iterator.next();
            if(set.put(v, v) == null)
                ok = true;
        } while(true);
        return ok;
    }

    public boolean remove(Object key, Object value)
    {
        Map s = (Map)m.get(key);
        if(s == null)
            return false;
        boolean ret = s.remove(value) != null;
        if(s.isEmpty())
            m.remove(key);
        return ret;
    }

    public boolean remove(Object key)
    {
        return null != m.remove(key);
    }

    public boolean removeAll(Object key, Set values)
    {
        Map s = (Map)m.get(key);
        if(s == null)
            return false;
        boolean ret = false;
        Iterator iterator = values.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object v = iterator.next();
            if(s.remove(v) != null)
                ret = true;
        } while(true);
        if(s.isEmpty())
            m.remove(key);
        return ret;
    }

    public Set get(Object o)
    {
        Map ret = (Map)m.get(o);
        if(ret == null)
            return Collections.emptySet();
        else
            return ret.keySet();
    }

    public Set keySet()
    {
        return m.keySet();
    }

    public Set values()
    {
        Set ret = new HashSet(m.size());
        Map s;
        for(Iterator iterator = m.values().iterator(); iterator.hasNext(); ret.addAll(s.keySet()))
            s = (Map)iterator.next();

        return ret;
    }

    public boolean equals(Object o)
    {
        if(!(o instanceof MultiMap))
            return false;
        MultiMap mm = (MultiMap)o;
        if(!keySet().equals(mm.keySet()))
            return false;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            Map s = (Map)e.getValue();
            Set otherValues = mm.get(e.getKey());
            if(!s.keySet().equals(otherValues))
                return false;
        }

        return true;
    }

    public int hashCode()
    {
        return m.hashCode();
    }

    public int size()
    {
        return m.size();
    }

    public void clear()
    {
        m.clear();
    }

    private static final long serialVersionUID = 0xa2b95139c2d5ff25L;
    Map m;
}
