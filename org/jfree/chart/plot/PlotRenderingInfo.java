// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotRenderingInfo.java

package org.jfree.chart.plot;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;

public class PlotRenderingInfo
    implements Cloneable, Serializable
{

    public PlotRenderingInfo(ChartRenderingInfo owner)
    {
        this.owner = owner;
        dataArea = new java.awt.geom.Rectangle2D.Double();
        subplotInfo = new ArrayList();
    }

    public ChartRenderingInfo getOwner()
    {
        return owner;
    }

    public Rectangle2D getPlotArea()
    {
        return plotArea;
    }

    public void setPlotArea(Rectangle2D area)
    {
        plotArea = area;
    }

    public Rectangle2D getDataArea()
    {
        return dataArea;
    }

    public void setDataArea(Rectangle2D area)
    {
        dataArea = area;
    }

    public int getSubplotCount()
    {
        return subplotInfo.size();
    }

    public void addSubplotInfo(PlotRenderingInfo info)
    {
        subplotInfo.add(info);
    }

    public PlotRenderingInfo getSubplotInfo(int index)
    {
        return (PlotRenderingInfo)subplotInfo.get(index);
    }

    public int getSubplotIndex(Point2D source)
    {
        if(source == null)
            throw new IllegalArgumentException("Null 'source' argument.");
        int subplotCount = getSubplotCount();
        for(int i = 0; i < subplotCount; i++)
        {
            PlotRenderingInfo info = getSubplotInfo(i);
            Rectangle2D area = info.getDataArea();
            if(area.contains(source))
                return i;
        }

        return -1;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof PlotRenderingInfo))
            return false;
        PlotRenderingInfo that = (PlotRenderingInfo)obj;
        if(!ObjectUtilities.equal(dataArea, that.dataArea))
            return false;
        if(!ObjectUtilities.equal(plotArea, that.plotArea))
            return false;
        return ObjectUtilities.equal(subplotInfo, that.subplotInfo);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        PlotRenderingInfo clone = (PlotRenderingInfo)super.clone();
        if(plotArea != null)
            clone.plotArea = (Rectangle2D)plotArea.clone();
        if(dataArea != null)
            clone.dataArea = (Rectangle2D)dataArea.clone();
        clone.subplotInfo = new ArrayList(subplotInfo.size());
        for(int i = 0; i < subplotInfo.size(); i++)
        {
            PlotRenderingInfo info = (PlotRenderingInfo)subplotInfo.get(i);
            clone.subplotInfo.add(info.clone());
        }

        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(dataArea, stream);
        SerialUtilities.writeShape(plotArea, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        dataArea = (Rectangle2D)SerialUtilities.readShape(stream);
        plotArea = (Rectangle2D)SerialUtilities.readShape(stream);
    }

    private static final long serialVersionUID = 0x7538c735a6d63bc4L;
    private ChartRenderingInfo owner;
    private transient Rectangle2D plotArea;
    private transient Rectangle2D dataArea;
    private java.util.List subplotInfo;
}
