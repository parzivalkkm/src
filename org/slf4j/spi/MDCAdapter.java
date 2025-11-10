// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCAdapter.java

package org.slf4j.spi;

import java.util.Deque;
import java.util.Map;

public interface MDCAdapter
{

    public abstract void put(String s, String s1);

    public abstract String get(String s);

    public abstract void remove(String s);

    public abstract void clear();

    public abstract Map getCopyOfContextMap();

    public abstract void setContextMap(Map map);

    public abstract void pushByKey(String s, String s1);

    public abstract String popByKey(String s);

    public abstract Deque getCopyOfDequeByKey(String s);

    public abstract void clearDequeByKey(String s);
}
