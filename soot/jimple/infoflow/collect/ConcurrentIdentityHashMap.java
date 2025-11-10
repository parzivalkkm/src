// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentIdentityHashMap.java

package soot.jimple.infoflow.collect;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package soot.jimple.infoflow.collect:
//            IdentityWrapper

public class ConcurrentIdentityHashMap
    implements ConcurrentMap
{
    public class MapEntry
        implements java.util.Map.Entry
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public Object setValue(Object value)
        {
            throw new RuntimeException("Unsupported operation");
        }

        public boolean equals(Object other)
        {
            if(other == null)
                return false;
            if(getClass() != other.getClass())
            {
                return false;
            } else
            {
                MapEntry me = (MapEntry)other;
                return key == me.key && value.equals(me.value);
            }
        }

        public int hashCode()
        {
            return System.identityHashCode(key) + value.hashCode();
        }

        private final Object key;
        private final Object value;
        final ConcurrentIdentityHashMap this$0;

        public MapEntry(Object key, Object value)
        {
            this.this$0 = ConcurrentIdentityHashMap.this;
            super();
            this.key = key;
            this.value = value;
        }
    }


    public ConcurrentIdentityHashMap()
    {
    }

    public int size()
    {
        return innerMap.size();
    }

    public boolean isEmpty()
    {
        return innerMap.isEmpty();
    }

    public boolean containsKey(Object key)
    {
        return innerMap.containsKey(new IdentityWrapper(key));
    }

    public boolean containsValue(Object value)
    {
        return innerMap.containsValue(value);
    }

    public Object get(Object key)
    {
        return innerMap.get(new IdentityWrapper(key));
    }

    public Object put(Object key, Object value)
    {
        return innerMap.put(new IdentityWrapper(key), value);
    }

    public Object remove(Object key)
    {
        return innerMap.remove(new IdentityWrapper(key));
    }

    public void putAll(Map m)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); put(entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    public void clear()
    {
        innerMap.clear();
    }

    public Set keySet()
    {
        Set set = Collections.newSetFromMap(new IdentityHashMap());
        IdentityWrapper k;
        for(Iterator iterator = innerMap.keySet().iterator(); iterator.hasNext(); set.add(k.getContents()))
            k = (IdentityWrapper)iterator.next();

        return set;
    }

    public Collection values()
    {
        return innerMap.values();
    }

    public Set entrySet()
    {
        Set set = new HashSet();
        java.util.Map.Entry entry;
        for(Iterator iterator = innerMap.entrySet().iterator(); iterator.hasNext(); set.add(new MapEntry(((IdentityWrapper)entry.getKey()).getContents(), entry.getValue())))
            entry = (java.util.Map.Entry)iterator.next();

        return set;
    }

    public String toString()
    {
        return innerMap.toString();
    }

    public Object putIfAbsent(Object key, Object value)
    {
        return innerMap.putIfAbsent(new IdentityWrapper(key), value);
    }

    public boolean remove(Object key, Object value)
    {
        return innerMap.remove(new IdentityWrapper(key), value);
    }

    public boolean replace(Object key, Object oldValue, Object newValue)
    {
        return innerMap.replace(new IdentityWrapper(key), oldValue, newValue);
    }

    public Object replace(Object key, Object value)
    {
        return innerMap.replace(new IdentityWrapper(key), value);
    }

    private final ConcurrentMap innerMap = new ConcurrentHashMap();
}
