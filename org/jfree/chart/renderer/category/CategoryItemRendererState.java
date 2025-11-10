// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryItemRendererState.java

package org.jfree.chart.renderer.category;

import org.jfree.chart.plot.CategoryCrosshairState;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.renderer.RendererState;

public class CategoryItemRendererState extends RendererState
{

    public CategoryItemRendererState(PlotRenderingInfo info)
    {
        super(info);
        barWidth = 0.0D;
        seriesRunningTotal = 0.0D;
    }

    public double getBarWidth()
    {
        return barWidth;
    }

    public void setBarWidth(double width)
    {
        barWidth = width;
    }

    public double getSeriesRunningTotal()
    {
        return seriesRunningTotal;
    }

    void setSeriesRunningTotal(double total)
    {
        seriesRunningTotal = total;
    }

    public CategoryCrosshairState getCrosshairState()
    {
        return crosshairState;
    }

    public void setCrosshairState(CategoryCrosshairState state)
    {
        crosshairState = state;
    }

    public int getVisibleSeriesIndex(int rowIndex)
    {
        if(visibleSeries == null)
            return rowIndex;
        int index = -1;
        int vRow = 0;
        do
        {
            if(vRow >= visibleSeries.length)
                break;
            if(visibleSeries[vRow] == rowIndex)
            {
                index = vRow;
                break;
            }
            vRow++;
        } while(true);
        return index;
    }

    public int getVisibleSeriesCount()
    {
        if(visibleSeries == null)
            return -1;
        else
            return visibleSeries.length;
    }

    public int[] getVisibleSeriesArray()
    {
        if(visibleSeries == null)
        {
            return null;
        } else
        {
            int result[] = new int[visibleSeries.length];
            System.arraycopy(visibleSeries, 0, result, 0, visibleSeries.length);
            return result;
        }
    }

    public void setVisibleSeriesArray(int visibleSeries[])
    {
        this.visibleSeries = visibleSeries;
    }

    private double barWidth;
    private double seriesRunningTotal;
    private int visibleSeries[];
    private CategoryCrosshairState crosshairState;
}
