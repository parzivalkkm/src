// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicMDCAdapter.java

package org.slf4j.helpers;

import java.util.*;
import org.slf4j.spi.MDCAdapter;

// Referenced classes of package org.slf4j.helpers:
//            ThreadLocalMapOfStacks

public class BasicMDCAdapter
    implements MDCAdapter
{

    public BasicMDCAdapter()
    {
    }

    public void put(String key, String val)
    {
        if(key == null)
            throw new IllegalArgumentException("key cannot be null");
        Map map = (Map)inheritableThreadLocalMap.get();
        if(map == null)
        {
            map = new HashMap();
            inheritableThreadLocalMap.set(map);
        }
        map.put(key, val);
    }

    public String get(String key)
    {
        Map map = (Map)inheritableThreadLocalMap.get();
        if(map != null && key != null)
            return (String)map.get(key);
        else
            return null;
    }

    public void remove(String key)
    {
        Map map = (Map)inheritableThreadLocalMap.get();
        if(map != null)
            map.remove(key);
    }

    public void clear()
    {
        Map map = (Map)inheritableThreadLocalMap.get();
        if(map != null)
        {
            map.clear();
            inheritableThreadLocalMap.remove();
        }
    }

    public Set getKeys()
    {
        Map map = (Map)inheritableThreadLocalMap.get();
        if(map != null)
            return map.keySet();
        else
            return null;
    }

    public Map getCopyOfContextMap()
    {
        Map oldMap = (Map)inheritableThreadLocalMap.get();
        if(oldMap != null)
            return new HashMap(oldMap);
        else
            return null;
    }

    public void setContextMap(Map contextMap)
    {
        Map copy = null;
        if(contextMap != null)
            copy = new HashMap(contextMap);
        inheritableThreadLocalMap.set(copy);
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

    private final ThreadLocalMapOfStacks threadLocalMapOfDeques = new ThreadLocalMapOfStacks();
    private final InheritableThreadLocal inheritableThreadLocalMap = new InheritableThreadLocal() {

        protected Map childValue(Map parentValue)
        {
            if(parentValue == null)
                return null;
            else
                return new HashMap(parentValue);
        }

        protected volatile Object childValue(Object obj)
        {
            return childValue((Map)obj);
        }

        final BasicMDCAdapter this$0;

            
            {
                this.this$0 = BasicMDCAdapter.this;
                super();
            }
    }
;
}
