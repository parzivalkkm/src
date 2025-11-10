// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxSimultaneousNodeCount.java

package org.graphstream.algorithm.measure;

import org.graphstream.stream.SinkAdapter;

public class MaxSimultaneousNodeCount extends SinkAdapter
{

    public MaxSimultaneousNodeCount()
    {
        count = 0;
        max = 0;
    }

    public void reset()
    {
        max = 0;
    }

    public int getMaxSimultaneousNodeCount()
    {
        return max;
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        count++;
        if(count > max)
            max = count;
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        count--;
    }

    public void graphCleared(String sourceId, long timeId)
    {
        count = 0;
    }

    protected int count;
    protected int max;
}
