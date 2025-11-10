// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartSeries1DMeasure.java

package org.graphstream.algorithm.measure;

import org.apache.commons.math.stat.descriptive.DescriptiveStatistics;
import org.jfree.data.xy.XYSeries;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartSeriesMeasure

public class ChartSeries1DMeasure extends ChartSeriesMeasure
{

    public ChartSeries1DMeasure(String name)
    {
        super(name);
        data = new DescriptiveStatistics();
        data.setWindowSize(100);
    }

    public void setWindowSize(int size)
    {
        super.setWindowSize(size);
        data.setWindowSize(size);
    }

    public void addValue(double v)
    {
        data.addValue(v);
        series.add(data.getN() - 1L, v);
    }

    public long getCount()
    {
        return data.getN();
    }

    public double getMean()
    {
        return data.getMean();
    }

    public double getMax()
    {
        return data.getMax();
    }

    public double getMin()
    {
        return data.getMin();
    }

    public double getVariance()
    {
        return data.getVariance();
    }

    protected DescriptiveStatistics data;
}
