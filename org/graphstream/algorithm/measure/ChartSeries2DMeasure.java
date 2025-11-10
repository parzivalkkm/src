// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartSeries2DMeasure.java

package org.graphstream.algorithm.measure;

import org.apache.commons.math.stat.descriptive.DescriptiveStatistics;
import org.jfree.data.xy.XYSeries;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartSeriesMeasure

public class ChartSeries2DMeasure extends ChartSeriesMeasure
{

    public ChartSeries2DMeasure(String name)
    {
        super(name);
        xData = new DescriptiveStatistics();
        yData = new DescriptiveStatistics();
        xData.setWindowSize(100);
        yData.setWindowSize(100);
    }

    public void setWindowSize(int size)
    {
        super.setWindowSize(size);
        xData.setWindowSize(size);
        yData.setWindowSize(size);
    }

    public void addValue(double x, double y)
    {
        xData.addValue(x);
        yData.addValue(y);
        series.add(x, y);
    }

    public long getCount()
    {
        return xData.getN();
    }

    public double getXMean()
    {
        return xData.getMean();
    }

    public double getXMax()
    {
        return xData.getMax();
    }

    public double getXMin()
    {
        return xData.getMin();
    }

    public double getXVariance()
    {
        return xData.getVariance();
    }

    public double getYMean()
    {
        return yData.getMean();
    }

    public double getYMax()
    {
        return yData.getMax();
    }

    public double getYMin()
    {
        return yData.getMin();
    }

    public double getYVariance()
    {
        return yData.getVariance();
    }

    protected DescriptiveStatistics xData;
    protected DescriptiveStatistics yData;
}
