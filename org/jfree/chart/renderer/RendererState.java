// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RendererState.java

package org.jfree.chart.renderer;

import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.plot.PlotRenderingInfo;

public class RendererState
{

    public RendererState(PlotRenderingInfo info)
    {
        this.info = info;
    }

    public PlotRenderingInfo getInfo()
    {
        return info;
    }

    public EntityCollection getEntityCollection()
    {
        EntityCollection result = null;
        if(info != null)
        {
            ChartRenderingInfo owner = info.getOwner();
            if(owner != null)
                result = owner.getEntityCollection();
        }
        return result;
    }

    private PlotRenderingInfo info;
}
