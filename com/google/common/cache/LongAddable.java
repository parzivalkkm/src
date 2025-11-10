// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongAddable.java

package com.google.common.cache;


interface LongAddable
{

    public abstract void increment();

    public abstract void add(long l);

    public abstract long sum();
}
