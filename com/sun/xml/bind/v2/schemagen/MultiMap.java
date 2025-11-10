// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiMap.java

package com.sun.xml.bind.v2.schemagen;

import java.util.Map;
import java.util.TreeMap;

final class MultiMap extends TreeMap
{

    public MultiMap(Object many)
    {
        this.many = many;
    }

    public Object put(Comparable key, Object value)
    {
        Object old = super.put(key, value);
        if(old != null && !old.equals(value))
            super.put(key, many);
        return old;
    }

    public void putAll(Map map)
    {
        throw new UnsupportedOperationException();
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((Comparable)obj, obj1);
    }

    private final Object many;
}
