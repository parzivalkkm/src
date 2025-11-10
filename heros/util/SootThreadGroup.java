// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootThreadGroup.java

package heros.util;


public class SootThreadGroup extends ThreadGroup
{

    public SootThreadGroup()
    {
        super("Soot Threadgroup");
        if(Thread.currentThread().getThreadGroup() instanceof SootThreadGroup)
        {
            SootThreadGroup group = (SootThreadGroup)Thread.currentThread().getThreadGroup();
            startThread = group.getStarterThread();
        } else
        {
            startThread = Thread.currentThread();
        }
    }

    public Thread getStarterThread()
    {
        return startThread;
    }

    private final Thread startThread;
}
