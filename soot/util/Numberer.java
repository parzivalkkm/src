// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Numberer.java

package soot.util;


public interface Numberer
{

    public abstract void add(Object obj);

    public abstract boolean remove(Object obj);

    public abstract long get(Object obj);

    public abstract Object get(long l);

    public abstract int size();
}
