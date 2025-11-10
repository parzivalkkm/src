// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.plot.Plot;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class PlotEntity extends ChartEntity
{

    public PlotEntity(Shape area, Plot plot)
    {
        this(area, plot, null);
    }

    public PlotEntity(Shape area, Plot plot, String toolTipText)
    {
        this(area, plot, toolTipText, null);
    }

    public PlotEntity(Shape area, Plot plot, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        if(plot == null)
        {
            throw new IllegalArgumentException("Null 'plot' argument.");
        } else
        {
            this.plot = plot;
            return;
        }
    }

    public Plot getPlot()
    {
        return plot;
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("PlotEntity: ");
        buf.append("tooltip = ");
        buf.append(getToolTipText());
        return buf.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PlotEntity))
            return false;
        PlotEntity that = (PlotEntity)obj;
        if(!getArea().equals(that.getArea()))
            return false;
        if(!ObjectUtilities.equal(getToolTipText(), that.getToolTipText()))
            return false;
        if(!ObjectUtilities.equal(getURLText(), that.getURLText()))
            return false;
        return plot.equals(that.plot);
    }

    public int hashCode()
    {
        int result = 39;
        result = HashUtilities.hashCode(result, getToolTipText());
        result = HashUtilities.hashCode(result, getURLText());
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(getArea(), stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        setArea(SerialUtilities.readShape(stream));
    }

    private static final long serialVersionUID = 0xc24ca7e433923995L;
    private Plot plot;
}
