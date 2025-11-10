// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FpsCounter.java

package org.graphstream.ui.view.util;


public class FpsCounter
{

    public FpsCounter()
    {
        count = 0;
    }

    public double getFramesPerSecond()
    {
        return 1000000000D / time;
    }

    public double getLastFrameTimeInSeconds()
    {
        return time / 1000000000D;
    }

    public int getAverageMeasureCount()
    {
        return count;
    }

    public double getAverageFramesPerSecond()
    {
        return 1000000000D / (avgTime / (double)count);
    }

    public double getAverageFrameTimeInSeconds()
    {
        return (avgTime / (double)count) * 1000000000D;
    }

    public void resetAverages()
    {
        count = 0;
        avgTime = 0.0D;
    }

    public void beginFrame()
    {
        t1 = System.nanoTime();
    }

    public void endFrame()
    {
        if(count > 0xf4240)
        {
            count = 0;
            avgTime = 0.0D;
        }
        t2 = System.nanoTime();
        time = t2 - t1;
        avgTime += time;
        count++;
    }

    protected double t1;
    protected double t2;
    protected double time;
    protected int count;
    protected double avgTime;
}
