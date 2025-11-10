// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AtomicLongMap.java

package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class AtomicLongMap
    implements Serializable
{

    private AtomicLongMap(ConcurrentHashMap map)
    {
        this.map = (ConcurrentHashMap)Preconditions.checkNotNull(map);
    }

    public static AtomicLongMap create()
    {
        return new AtomicLongMap(new ConcurrentHashMap());
    }

    public static AtomicLongMap create(Map m)
    {
        AtomicLongMap result = create();
        result.putAll(m);
        return result;
    }

    public long get(Object key)
    {
        AtomicLong atomic = (AtomicLong)map.get(key);
        return atomic != null ? atomic.get() : 0L;
    }

    public long incrementAndGet(Object key)
    {
        return addAndGet(key, 1L);
    }

    public long decrementAndGet(Object key)
    {
        return addAndGet(key, -1L);
    }

    public long addAndGet(Object key, long delta)
    {
label0:
        do
        {
            AtomicLong atomic = (AtomicLong)map.get(key);
            if(atomic == null)
            {
                atomic = (AtomicLong)map.putIfAbsent(key, new AtomicLong(delta));
                if(atomic == null)
                    return delta;
            }
            long oldValue;
            long newValue;
            do
            {
                oldValue = atomic.get();
                if(oldValue == 0L)
                {
                    if(map.replace(key, atomic, new AtomicLong(delta)))
                        return delta;
                    continue label0;
                }
                newValue = oldValue + delta;
            } while(!atomic.compareAndSet(oldValue, newValue));
            return newValue;
        } while(true);
    }

    public long getAndIncrement(Object key)
    {
        return getAndAdd(key, 1L);
    }

    public long getAndDecrement(Object key)
    {
        return getAndAdd(key, -1L);
    }

    public long getAndAdd(Object key, long delta)
    {
label0:
        do
        {
            AtomicLong atomic = (AtomicLong)map.get(key);
            if(atomic == null)
            {
                atomic = (AtomicLong)map.putIfAbsent(key, new AtomicLong(delta));
                if(atomic == null)
                    return 0L;
            }
            long oldValue;
            long newValue;
            do
            {
                oldValue = atomic.get();
                if(oldValue == 0L)
                {
                    if(map.replace(key, atomic, new AtomicLong(delta)))
                        return 0L;
                    continue label0;
                }
                newValue = oldValue + delta;
            } while(!atomic.compareAndSet(oldValue, newValue));
            return oldValue;
        } while(true);
    }

    public long put(Object key, long newValue)
    {
_L2:
        AtomicLong atomic;
        atomic = (AtomicLong)map.get(key);
        if(atomic == null)
        {
            atomic = (AtomicLong)map.putIfAbsent(key, new AtomicLong(newValue));
            if(atomic == null)
                return 0L;
        }
_L4:
        long oldValue;
        oldValue = atomic.get();
        if(oldValue != 0L)
            continue; /* Loop/switch isn't completed */
        if(!map.replace(key, atomic, new AtomicLong(newValue))) goto _L2; else goto _L1
_L1:
        return 0L;
        if(!atomic.compareAndSet(oldValue, newValue)) goto _L4; else goto _L3
_L3:
        return oldValue;
    }

    public void putAll(Map m)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); put(entry.getKey(), ((Long)entry.getValue()).longValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    public long remove(Object key)
    {
        AtomicLong atomic = (AtomicLong)map.get(key);
        if(atomic == null)
            return 0L;
        long oldValue;
        do
            oldValue = atomic.get();
        while(oldValue != 0L && !atomic.compareAndSet(oldValue, 0L));
        map.remove(key, atomic);
        return oldValue;
    }

    boolean remove(Object key, long value)
    {
        AtomicLong atomic = (AtomicLong)map.get(key);
        if(atomic == null)
            return false;
        long oldValue = atomic.get();
        if(oldValue != value)
            return false;
        if(oldValue == 0L || atomic.compareAndSet(oldValue, 0L))
        {
            map.remove(key, atomic);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean removeIfZero(Object key)
    {
        return remove(key, 0L);
    }

    public void removeAllZeros()
    {
        Iterator entryIterator = map.entrySet().iterator();
        do
        {
            if(!entryIterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
            AtomicLong atomic = (AtomicLong)entry.getValue();
            if(atomic != null && atomic.get() == 0L)
                entryIterator.remove();
        } while(true);
    }

    public long sum()
    {
        long sum = 0L;
        for(Iterator iterator = map.values().iterator(); iterator.hasNext();)
        {
            AtomicLong value = (AtomicLong)iterator.next();
            sum += value.get();
        }

        return sum;
    }

    public Map asMap()
    {
        Map result = asMap;
        return result != null ? result : (asMap = createAsMap());
    }

    private Map createAsMap()
    {
        return Collections.unmodifiableMap(Maps.transformValues(map, new Function() {

            public Long apply(AtomicLong atomic)
            {
                return Long.valueOf(atomic.get());
            }

            public volatile Object apply(Object obj)
            {
                return apply((AtomicLong)obj);
            }

            final AtomicLongMap this$0;

            
            {
                this.this$0 = AtomicLongMap.this;
                super();
            }
        }
));
    }

    public boolean containsKey(Object key)
    {
        return map.containsKey(key);
    }

    public int size()
    {
        return map.size();
    }

    public boolean isEmpty()
    {
        return map.isEmpty();
    }

    public void clear()
    {
        map.clear();
    }

    public String toString()
    {
        return map.toString();
    }

    long putIfAbsent(Object key, long newValue)
    {
        do
        {
            AtomicLong atomic = (AtomicLong)map.get(key);
            if(atomic == null)
            {
                atomic = (AtomicLong)map.putIfAbsent(key, new AtomicLong(newValue));
                if(atomic == null)
                    return 0L;
            }
            long oldValue = atomic.get();
            if(oldValue == 0L)
            {
                if(map.replace(key, atomic, new AtomicLong(newValue)))
                    return 0L;
            } else
            {
                return oldValue;
            }
        } while(true);
    }

    boolean replace(Object key, long expectedOldValue, long newValue)
    {
        if(expectedOldValue == 0L)
        {
            return putIfAbsent(key, newValue) == 0L;
        } else
        {
            AtomicLong atomic = (AtomicLong)map.get(key);
            return atomic != null ? atomic.compareAndSet(expectedOldValue, newValue) : false;
        }
    }

    private final ConcurrentHashMap map;
    private transient Map asMap;
}
