// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartRenderingInfo.java

package org.jfree.chart;

import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public class ChartRenderingInfo
    implements Cloneable, Serializable
{

    public ChartRenderingInfo()
    {
        this(((EntityCollection) (new StandardEntityCollection())));
    }

    public ChartRenderingInfo(EntityCollection entities)
    {
        chartArea = new java.awt.geom.Rectangle2D.Double();
        plotInfo = new PlotRenderingInfo(this);
        this.entities = entities;
    }

    public Rectangle2D getChartArea()
    {
        return chartArea;
    }

    public void setChartArea(Rectangle2D area)
    {
        chartArea.setRect(area);
    }

    public EntityCollection getEntityCollection()
    {
        return entities;
    }

    public void setEntityCollection(EntityCollection entities)
    {
        this.entities = entities;
    }

    public void clear()
    {
        chartArea.setRect(0.0D, 0.0D, 0.0D, 0.0D);
        plotInfo = new PlotRenderingInfo(this);
        if(entities != null)
            entities.clear();
    }

    public PlotRenderingInfo getPlotInfo()
    {
        return plotInfo;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ChartRenderingInfo))
            return false;
        ChartRenderingInfo that = (ChartRenderingInfo)obj;
        if(!ObjectUtilities.equal(chartArea, that.chartArea))
            return false;
        if(!ObjectUtilities.equal(plotInfo, that.plotInfo))
            return false;
        return ObjectUtilities.equal(entities, that.entities);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        ChartRenderingInfo clone = (ChartRenderingInfo)super.clone();
        if(chartArea != null)
            clone.chartArea = (Rectangle2D)chartArea.clone();
        if(entities instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)entities;
            clone.entities = (EntityCollection)pc.clone();
        }
        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(chartArea, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        chartArea = (Rectangle2D)SerialUtilities.readShape(stream);
    }

    private static final long serialVersionUID = 0x2630e5c7b2252e66L;
    private transient Rectangle2D chartArea;
    private PlotRenderingInfo plotInfo;
    private EntityCollection entities;
}
