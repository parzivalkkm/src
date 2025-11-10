// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleHistogramBin.java

package org.jfree.data.statistics;

import java.io.Serializable;
import org.jfree.util.PublicCloneable;

public class SimpleHistogramBin
    implements Comparable, Cloneable, PublicCloneable, Serializable
{

    public SimpleHistogramBin(double lowerBound, double upperBound)
    {
        this(lowerBound, upperBound, true, true);
    }

    public SimpleHistogramBin(double lowerBound, double upperBound, boolean includeLowerBound, boolean includeUpperBound)
    {
        if(lowerBound >= upperBound)
        {
            throw new IllegalArgumentException("Invalid bounds");
        } else
        {
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
            this.includeLowerBound = includeLowerBound;
            this.includeUpperBound = includeUpperBound;
            itemCount = 0;
            return;
        }
    }

    public double getLowerBound()
    {
        return lowerBound;
    }

    public double getUpperBound()
    {
        return upperBound;
    }

    public int getItemCount()
    {
        return itemCount;
    }

    public void setItemCount(int count)
    {
        itemCount = count;
    }

    public boolean accepts(double value)
    {
        if(Double.isNaN(value))
            return false;
        if(value < lowerBound)
            return false;
        if(value > upperBound)
            return false;
        if(value == lowerBound)
            return includeLowerBound;
        if(value == upperBound)
            return includeUpperBound;
        else
            return true;
    }

    public boolean overlapsWith(SimpleHistogramBin bin)
    {
        if(upperBound < bin.lowerBound)
            return false;
        if(lowerBound > bin.upperBound)
            return false;
        if(upperBound == bin.lowerBound)
            return includeUpperBound && bin.includeLowerBound;
        if(lowerBound == bin.upperBound)
            return includeLowerBound && bin.includeUpperBound;
        else
            return true;
    }

    public int compareTo(Object obj)
    {
        if(!(obj instanceof SimpleHistogramBin))
            return 0;
        SimpleHistogramBin bin = (SimpleHistogramBin)obj;
        if(lowerBound < bin.lowerBound)
            return -1;
        if(lowerBound > bin.lowerBound)
            return 1;
        if(upperBound < bin.upperBound)
            return -1;
        return upperBound <= bin.upperBound ? 0 : 1;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof SimpleHistogramBin))
            return false;
        SimpleHistogramBin that = (SimpleHistogramBin)obj;
        if(lowerBound != that.lowerBound)
            return false;
        if(upperBound != that.upperBound)
            return false;
        if(includeLowerBound != that.includeLowerBound)
            return false;
        if(includeUpperBound != that.includeUpperBound)
            return false;
        return itemCount == that.itemCount;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x304e82091401a8eeL;
    private double lowerBound;
    private double upperBound;
    private boolean includeLowerBound;
    private boolean includeUpperBound;
    private int itemCount;
}
