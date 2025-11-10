// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogbackMDCAdapterSimple.java

package ch.qos.logback.classic.util;

import java.util.*;
import org.slf4j.helpers.ThreadLocalMapOfStacks;
import org.slf4j.spi.MDCAdapter;

public class LogbackMDCAdapterSimple
    implements MDCAdapter
{

    public LogbackMDCAdapterSimple()
    {
    }

    private Map duplicateMap(Map oldMap)
    {
        if(oldMap != null)
            return new HashMap(oldMap);
        else
            return new HashMap();
    }

    public void put(String key, String val)
        throws IllegalArgumentException
    {
        if(key == null)
        {
            throw new IllegalArgumentException("key cannot be null");
        } else
        {
            Map oldMap = (Map)threadLocalUnmodifiableMap.get();
            Map newMap = duplicateMap(oldMap);
            newMap.put(key, val);
            makeUnmodifiableAndThreadLocalSet(newMap);
            return;
        }
    }

    private void makeUnmodifiableAndThreadLocalSet(Map aMap)
    {
        Map unmodifiable = Collections.unmodifiableMap(aMap);
        threadLocalUnmodifiableMap.set(unmodifiable);
    }

    public void remove(String key)
    {
        if(key == null)
            return;
        Map oldMap = (Map)threadLocalUnmodifiableMap.get();
        if(oldMap == null)
        {
            return;
        } else
        {
            Map newMap = duplicateMap(oldMap);
            newMap.remove(key);
            makeUnmodifiableAndThreadLocalSet(newMap);
            return;
        }
    }

    public void clear()
    {
        threadLocalUnmodifiableMap.remove();
    }

    public String get(String key)
    {
        Map map = (Map)threadLocalUnmodifiableMap.get();
        if(map != null && key != null)
            return (String)map.get(key);
        else
            return null;
    }

    public Map getPropertyMap()
    {
        return (Map)threadLocalUnmodifiableMap.get();
    }

    public Set getKeys()
    {
        Map map = getPropertyMap();
        if(map != null)
            return map.keySet();
        else
            return null;
    }

    public Map getCopyOfContextMap()
    {
        Map hashMap = (Map)threadLocalUnmodifiableMap.get();
        return duplicateMap(hashMap);
    }

    public void setContextMap(Map contextMap)
    {
        duplicateMap(contextMap);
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

    final ThreadLocal threadLocalUnmodifiableMap = new ThreadLocal();
    private final ThreadLocalMapOfStacks threadLocalMapOfDeques = new ThreadLocalMapOfStacks();
}
