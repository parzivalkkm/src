// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOPMDCAdapter.java

package org.slf4j.helpers;

import java.util.Deque;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

public class NOPMDCAdapter
    implements MDCAdapter
{

    public NOPMDCAdapter()
    {
    }

    public void clear()
    {
    }

    public String get(String key)
    {
        return null;
    }

    public void put(String s, String s1)
    {
    }

    public void remove(String s)
    {
    }

    public Map getCopyOfContextMap()
    {
        return null;
    }

    public void setContextMap(Map map)
    {
    }

    public void pushByKey(String s, String s1)
    {
    }

    public String popByKey(String key)
    {
        return null;
    }

    public Deque getCopyOfDequeByKey(String key)
    {
        return null;
    }

    public void clearDequeByKey(String s)
    {
    }
}
