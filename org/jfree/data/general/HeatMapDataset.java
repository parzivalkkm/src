// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeatMapDataset.java

package org.jfree.data.general;


public interface HeatMapDataset
{

    public abstract int getXSampleCount();

    public abstract int getYSampleCount();

    public abstract double getMinimumXValue();

    public abstract double getMaximumXValue();

    public abstract double getMinimumYValue();

    public abstract double getMaximumYValue();

    public abstract double getXValue(int i);

    public abstract double getYValue(int i);

    public abstract double getZValue(int i, int j);

    public abstract Number getZ(int i, int j);
}
