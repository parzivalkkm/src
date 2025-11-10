// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLoadingStrategy.java

package soot.plugins.internal;


public interface ClassLoadingStrategy
{

    public abstract Object create(String s)
        throws ClassNotFoundException, InstantiationException;
}
