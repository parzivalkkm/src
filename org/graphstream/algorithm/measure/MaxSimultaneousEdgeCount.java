// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxSimultaneousEdgeCount.java

package org.graphstream.algorithm.measure;

import org.graphstream.stream.SinkAdapter;

public class MaxSimultaneousEdgeCount extends SinkAdapter
{

    public MaxSimultaneousEdgeCount()
    {
        count = 0;
        max = 0;
    }

    public void reset()
    {
        max = 0;
    }

    public int getMaxSimultaneousEdgeCount()
    {
        return max;
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String node1, String node2, boolean directed)
    {
        count++;
        if(count > max)
            max = count;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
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
