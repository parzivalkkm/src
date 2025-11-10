// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogbackMDCAdapter.java

package ch.qos.logback.classic.util;

import java.util.*;
import org.slf4j.helpers.ThreadLocalMapOfStacks;
import org.slf4j.spi.MDCAdapter;

public class LogbackMDCAdapter
    implements MDCAdapter
{

    public LogbackMDCAdapter()
    {
    }

    public void put(String key, String val)
        throws IllegalArgumentException
    {
        if(key == null)
            throw new IllegalArgumentException("key cannot be null");
        Map current = (Map)readWriteThreadLocalMap.get();
        if(current == null)
        {
            current = new HashMap();
            readWriteThreadLocalMap.set(current);
        }
        current.put(key, val);
        nullifyReadOnlyThreadLocalMap();
    }

    public String get(String key)
    {
        Map hashMap = (Map)readWriteThreadLocalMap.get();
        if(hashMap != null && key != null)
            return (String)hashMap.get(key);
        else
            return null;
    }

    public void remove(String key)
    {
        if(key == null)
            return;
        Map current = (Map)readWriteThreadLocalMap.get();
        if(current != null)
        {
            current.remove(key);
            nullifyReadOnlyThreadLocalMap();
        }
    }

    private void nullifyReadOnlyThreadLocalMap()
    {
        readOnlyThreadLocalMap.set(null);
    }

    public void clear()
    {
        readWriteThreadLocalMap.set(null);
        nullifyReadOnlyThreadLocalMap();
    }

    public Map getPropertyMap()
    {
        Map readOnlyMap = (Map)readOnlyThreadLocalMap.get();
        if(readOnlyMap == null)
        {
            Map current = (Map)readWriteThreadLocalMap.get();
            if(current != null)
            {
                Map tempMap = new HashMap(current);
                readOnlyMap = Collections.unmodifiableMap(tempMap);
                readOnlyThreadLocalMap.set(readOnlyMap);
            }
        }
        return readOnlyMap;
    }

    public Map getCopyOfContextMap()
    {
        Map readOnlyMap = getPropertyMap();
        if(readOnlyMap == null)
            return null;
        else
            return new HashMap(readOnlyMap);
    }

    public Set getKeys()
    {
        Map readOnlyMap = getPropertyMap();
        if(readOnlyMap != null)
            return readOnlyMap.keySet();
        else
            return null;
    }

    public void setContextMap(Map contextMap)
    {
        if(contextMap != null)
            readWriteThreadLocalMap.set(new HashMap(contextMap));
        else
            readWriteThreadLocalMap.set(null);
        nullifyReadOnlyThreadLocalMap();
    }

    public void pushByKey(String key, String value)
    {
        threadLocalMapOfDeques.pushByKey(key, value);
    }

    public String popByKey(String key)
    {
        return threadLocalMapOfDeques.popByKey(key);
    }

    public Deque getCopyOfDequeByKey(String key)
    {
        return threadLocalMapOfDeques.getCopyOfDequeByKey(key);
    }

    public void clearDequeByKey(String key)
    {
        threadLocalMapOfDeques.clearDequeByKey(key);
    }

    final ThreadLocal readWriteThreadLocalMap = new ThreadLocal();
    final ThreadLocal readOnlyThreadLocalMap = new ThreadLocal();
    private final ThreadLocalMapOfStacks threadLocalMapOfDeques = new ThreadLocalMapOfStacks();
}
