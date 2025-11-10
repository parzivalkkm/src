// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialLayerChangeEvent.java

package org.jfree.chart.plot.dial;

import org.jfree.chart.event.ChartChangeEvent;

// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayer

public class DialLayerChangeEvent extends ChartChangeEvent
{

    public DialLayerChangeEvent(DialLayer layer)
    {
        super(layer);
        this.layer = layer;
    }

    public DialLayer getDialLayer()
    {
        return layer;
    }

    private DialLayer layer;
}
