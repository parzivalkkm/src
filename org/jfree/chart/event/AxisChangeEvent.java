// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxisChangeEvent.java

package org.jfree.chart.event;

import org.jfree.chart.axis.Axis;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class AxisChangeEvent extends ChartChangeEvent
{

    public AxisChangeEvent(Axis axis)
    {
        super(axis);
        this.axis = axis;
    }

    public Axis getAxis()
    {
        return axis;
    }

    private Axis axis;
}
