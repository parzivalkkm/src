// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadLocalMapOfStacks.java

package org.slf4j.helpers;

import java.util.*;

public class ThreadLocalMapOfStacks
{

    public ThreadLocalMapOfStacks()
    {
    }

    public void pushByKey(String key, String value)
    {
        if(key == null)
            return;
        Map map = (Map)tlMapOfStacks.get();
        if(map == null)
        {
            map = new HashMap();
            tlMapOfStacks.set(map);
        }
        Deque deque = (Deque)map.get(key);
        if(deque == null)
            deque = new ArrayDeque();
        deque.push(value);
        map.put(key, deque);
    }

    public String popByKey(String key)
    {
        if(key == null)
            return null;
        Map map = (Map)tlMapOfStacks.get();
        if(map == null)
            return null;
        Deque deque = (Deque)map.get(key);
        if(deque == null)
            return null;
        else
            return (String)deque.pop();
    }

    public Deque getCopyOfDequeByKey(String key)
    {
        if(key == null)
            return null;
        Map map = (Map)tlMapOfStacks.get();
        if(map == null)
            return null;
        Deque deque = (Deque)map.get(key);
        if(deque == null)
            return null;
        else
            return new ArrayDeque(deque);
    }

    public void clearDequeByKey(String key)
    {
        if(key == null)
            return;
        Map map = (Map)tlMapOfStacks.get();
        if(map == null)
            return;
        Deque deque = (Deque)map.get(key);
        if(deque == null)
        {
            return;
        } else
        {
            deque.clear();
            return;
        }
    }

    final ThreadLocal tlMapOfStacks = new ThreadLocal();
}
