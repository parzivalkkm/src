// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartChangeEvent.java

package org.jfree.chart.event;

import java.util.EventObject;
import org.jfree.chart.JFreeChart;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEventType

public class ChartChangeEvent extends EventObject
{

    public ChartChangeEvent(Object source)
    {
        this(source, null, ChartChangeEventType.GENERAL);
    }

    public ChartChangeEvent(Object source, JFreeChart chart)
    {
        this(source, chart, ChartChangeEventType.GENERAL);
    }

    public ChartChangeEvent(Object source, JFreeChart chart, ChartChangeEventType type)
    {
        super(source);
        this.chart = chart;
        this.type = type;
    }

    public JFreeChart getChart()
    {
        return chart;
    }

    public void setChart(JFreeChart chart)
    {
        this.chart = chart;
    }

    public ChartChangeEventType getType()
    {
        return type;
    }

    public void setType(ChartChangeEventType type)
    {
        this.type = type;
    }

    private ChartChangeEventType type;
    private JFreeChart chart;
}
