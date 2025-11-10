// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiMap.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Collection;
import java.util.Set;

public interface MultiMap
{

    public abstract Set get(Object obj);

    public abstract boolean put(Object obj, Object obj1);

    public abstract boolean remove(Object obj, Object obj1);

    public abstract Set keySet();

    public abstract boolean containsKey(Object obj);

    public abstract int size();

    public abstract String toString();

    public abstract boolean putAll(Object obj, Collection collection);

    public abstract Set removeAll(Object obj);

    public abstract void clear();

    public abstract boolean isEmpty();
}
