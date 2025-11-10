// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiMap.java

package soot.util;

import java.util.*;

public interface MultiMap
    extends Iterable
{

    public abstract boolean isEmpty();

    public abstract int numKeys();

    public abstract boolean contains(Object obj, Object obj1);

    public abstract boolean containsKey(Object obj);

    public abstract boolean containsValue(Object obj);

    public abstract boolean put(Object obj, Object obj1);

    public abstract boolean putAll(Object obj, Collection collection);

    public abstract boolean putAll(Map map);

    public abstract boolean putMap(Map map);

    public abstract boolean putAll(MultiMap multimap);

    public abstract boolean remove(Object obj, Object obj1);

    public abstract boolean remove(Object obj);

    public abstract boolean removeAll(Object obj, Collection collection);

    public abstract Set get(Object obj);

    public abstract Set keySet();

    public abstract Set values();

    public abstract int size();

    public abstract void clear();
}
