// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentHashMultiMap.java

package soot.util;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package soot.util:
//            AbstractMultiMap, MultiMap

public class ConcurrentHashMultiMap extends AbstractMultiMap
{

    public ConcurrentHashMultiMap()
    {
        m = new ConcurrentHashMap(0);
    }

    public ConcurrentHashMultiMap(MultiMap m)
    {
        this.m = new ConcurrentHashMap(0);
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

    public boolean putAll(Object key, Collection values)
    {
        ConcurrentMap s;
        if(values == null || values.isEmpty())
            return false;
        s = (ConcurrentMap)m.get(key);
        if(s != null)
            break MISSING_BLOCK_LABEL_136;
        ConcurrentHashMultiMap concurrenthashmultimap = this;
        JVM INSTR monitorenter ;
        s = (ConcurrentMap)m.get(key);
        if(s == null)
        {
            ConcurrentMap newSet = newSet();
            Object v;
            for(Iterator iterator1 = values.iterator(); iterator1.hasNext(); newSet.put(v, v))
                v = iterator1.next();

            m.put(key, newSet);
            return true;
        }
        concurrenthashmultimap;
        JVM INSTR monitorexit ;
        break MISSING_BLOCK_LABEL_136;
        Exception exception;
        exception;
        throw exception;
        boolean ok = false;
        Iterator iterator = values.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object v = iterator.next();
            if(s.put(v, v) == null)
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

    public boolean removeAll(Object key, Collection values)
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
            return Collections.unmodifiableSet(ret.keySet());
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
            if(!s.equals(mm.get(e.getKey())))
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

    public String toString()
    {
        return m.toString();
    }

    private static final long serialVersionUID = 0xd3d56ea42a62ab44L;
    private final Map m;
}
