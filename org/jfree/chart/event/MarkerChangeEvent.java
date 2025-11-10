// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkerChangeEvent.java

package org.jfree.chart.event;

import org.jfree.chart.plot.Marker;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class MarkerChangeEvent extends ChartChangeEvent
{

    public MarkerChangeEvent(Marker marker)
    {
        super(marker);
        this.marker = marker;
    }

    public Marker getMarker()
    {
        return marker;
    }

    private Marker marker;
}
