// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotChangeEvent.java

package org.jfree.chart.event;

import org.jfree.chart.plot.Plot;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class PlotChangeEvent extends ChartChangeEvent
{

    public PlotChangeEvent(Plot plot)
    {
        super(plot);
        this.plot = plot;
    }

    public Plot getPlot()
    {
        return plot;
    }

    private Plot plot;
}
