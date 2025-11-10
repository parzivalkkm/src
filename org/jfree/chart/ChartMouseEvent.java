// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartMouseEvent.java

package org.jfree.chart;

import java.awt.event.MouseEvent;
import java.io.Serializable;
import java.util.EventObject;
import org.jfree.chart.entity.ChartEntity;

// Referenced classes of package org.jfree.chart:
//            JFreeChart

public class ChartMouseEvent extends EventObject
    implements Serializable
{

    public ChartMouseEvent(JFreeChart chart, MouseEvent trigger, ChartEntity entity)
    {
        super(chart);
        this.chart = chart;
        this.trigger = trigger;
        this.entity = entity;
    }

    public JFreeChart getChart()
    {
        return chart;
    }

    public MouseEvent getTrigger()
    {
        return trigger;
    }

    public ChartEntity getEntity()
    {
        return entity;
    }

    private static final long serialVersionUID = 0xf687a66ba1f3279bL;
    private JFreeChart chart;
    private MouseEvent trigger;
    private ChartEntity entity;
}
