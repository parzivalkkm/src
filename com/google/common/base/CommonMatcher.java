// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommonMatcher.java

package com.google.common.base;


abstract class CommonMatcher
{

    CommonMatcher()
    {
    }

    public abstract boolean matches();

    public abstract boolean find();

    public abstract boolean find(int i);

    public abstract String replaceAll(String s);

    public abstract int end();

    public abstract int start();
}
