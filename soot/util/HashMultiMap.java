// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMultiMap.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            AbstractMultiMap, MultiMap

public class HashMultiMap extends AbstractMultiMap
{

    protected Map createMap()
    {
        return createMap(0);
    }

    protected Map createMap(int initialSize)
    {
        return new HashMap(initialSize, loadFactor);
    }

    public HashMultiMap()
    {
        loadFactor = 0.7F;
        m = createMap();
    }

    public HashMultiMap(int initialSize)
    {
        loadFactor = 0.7F;
        m = createMap(initialSize);
    }

    public HashMultiMap(int initialSize, float loadFactor)
    {
        this.loadFactor = loadFactor;
        m = createMap(initialSize);
    }

    public HashMultiMap(MultiMap m)
    {
        loadFactor = 0.7F;
        this.m = createMap();
        putAll(m);
    }

    public HashMultiMap(Map m)
    {
        loadFactor = 0.7F;
        this.m = createMap();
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
            Set s = (Set)iterator.next();
            if(s.contains(value))
                return true;
        }

        return false;
    }

    protected Set newSet()
    {
        return new HashSet(4);
    }

    private Set findSet(Object key)
    {
        Set s = (Set)m.get(key);
        if(s == null)
        {
            s = newSet();
            m.put(key, s);
        }
        return s;
    }

    public boolean put(Object key, Object value)
    {
        return findSet(key).add(value);
    }

    public boolean putAll(Object key, Collection values)
    {
        if(values.isEmpty())
            return false;
        else
            return findSet(key).addAll(values);
    }

    public boolean remove(Object key, Object value)
    {
        Set s = (Set)m.get(key);
        if(s == null)
            return false;
        boolean ret = s.remove(value);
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
        Set s = (Set)m.get(key);
        if(s == null)
            return false;
        boolean ret = s.removeAll(values);
        if(s.isEmpty())
            m.remove(key);
        return ret;
    }

    public Set get(Object o)
    {
        Set ret = (Set)m.get(o);
        return ret != null ? ret : Collections.emptySet();
    }

    public Set keySet()
    {
        return m.keySet();
    }

    public Set values()
    {
        Set ret = new HashSet(m.size());
        Set s;
        for(Iterator iterator = m.values().iterator(); iterator.hasNext(); ret.addAll(s))
            s = (Set)iterator.next();

        return ret;
    }

    public boolean equals(Object o)
    {
        if(!(o instanceof MultiMap))
            return false;
        MultiMap mm = (MultiMap)o;
        if(!keySet().equals(mm.keySet()))
            return false;
        for(Iterator it = m.entrySet().iterator(); it.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)it.next();
            Set s = (Set)e.getValue();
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
        StringBuilder builder = new StringBuilder();
        java.util.Map.Entry entry;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); builder.append(entry.getKey()).append(":\n").append(((Set)entry.getValue()).toString()).append("\n\n"))
            entry = (java.util.Map.Entry)iterator.next();

        if(builder.length() > 2)
            builder.delete(builder.length() - 2, builder.length());
        return builder.toString();
    }

    private static final long serialVersionUID = 0xe53cc7cdd8662d40L;
    private static final float DEFAULT_LOAD_FACTOR = 0.7F;
    protected final Map m;
    protected final float loadFactor;
}
