// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunnerScheduler.java

package org.junit.runners.model;


public interface RunnerScheduler
{

    public abstract void schedule(Runnable runnable);

    public abstract void finished();
}
