// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxisEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.axis.Axis;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class AxisEntity extends ChartEntity
{

    public AxisEntity(Shape area, Axis axis)
    {
        this(area, axis, null);
    }

    public AxisEntity(Shape area, Axis axis, String toolTipText)
    {
        this(area, axis, toolTipText, null);
    }

    public AxisEntity(Shape area, Axis axis, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        if(axis == null)
        {
            throw new IllegalArgumentException("Null 'axis' argument.");
        } else
        {
            this.axis = axis;
            return;
        }
    }

    public Axis getAxis()
    {
        return axis;
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("AxisEntity: ");
        buf.append("tooltip = ");
        buf.append(getToolTipText());
        return buf.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AxisEntity))
            return false;
        AxisEntity that = (AxisEntity)obj;
        if(!getArea().equals(that.getArea()))
            return false;
        if(!ObjectUtilities.equal(getToolTipText(), that.getToolTipText()))
            return false;
        if(!ObjectUtilities.equal(getURLText(), that.getURLText()))
            return false;
        return axis.equals(that.axis);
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
    private Axis axis;
}
