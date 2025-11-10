// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HistogramBin.java

package org.jfree.data.statistics;

import java.io.Serializable;

public class HistogramBin
    implements Cloneable, Serializable
{

    public HistogramBin(double startBoundary, double endBoundary)
    {
        if(startBoundary > endBoundary)
        {
            throw new IllegalArgumentException("HistogramBin():  startBoundary > endBoundary.");
        } else
        {
            count = 0;
            this.startBoundary = startBoundary;
            this.endBoundary = endBoundary;
            return;
        }
    }

    public int getCount()
    {
        return count;
    }

    public void incrementCount()
    {
        count++;
    }

    public double getStartBoundary()
    {
        return startBoundary;
    }

    public double getEndBoundary()
    {
        return endBoundary;
    }

    public double getBinWidth()
    {
        return endBoundary - startBoundary;
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(obj == this)
            return true;
        if(obj instanceof HistogramBin)
        {
            HistogramBin bin = (HistogramBin)obj;
            boolean b0 = bin.startBoundary == startBoundary;
            boolean b1 = bin.endBoundary == endBoundary;
            boolean b2 = bin.count == count;
            return b0 && b1 && b2;
        } else
        {
            return false;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x69accbbc66cbd22bL;
    private int count;
    private double startBoundary;
    private double endBoundary;
}
