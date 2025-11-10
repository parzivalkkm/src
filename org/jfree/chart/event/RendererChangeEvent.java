// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RendererChangeEvent.java

package org.jfree.chart.event;


// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class RendererChangeEvent extends ChartChangeEvent
{

    public RendererChangeEvent(Object renderer)
    {
        this(renderer, false);
    }

    public RendererChangeEvent(Object renderer, boolean seriesVisibilityChanged)
    {
        super(renderer);
        this.renderer = renderer;
        this.seriesVisibilityChanged = seriesVisibilityChanged;
    }

    public Object getRenderer()
    {
        return renderer;
    }

    public boolean getSeriesVisibilityChanged()
    {
        return seriesVisibilityChanged;
    }

    private Object renderer;
    private boolean seriesVisibilityChanged;
}
