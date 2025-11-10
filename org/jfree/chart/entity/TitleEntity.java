// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TitleEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.title.Title;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class TitleEntity extends ChartEntity
{

    public TitleEntity(Shape area, Title title)
    {
        this(area, title, null);
    }

    public TitleEntity(Shape area, Title title, String toolTipText)
    {
        this(area, title, toolTipText, null);
    }

    public TitleEntity(Shape area, Title title, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        if(title == null)
        {
            throw new IllegalArgumentException("Null 'title' argument.");
        } else
        {
            this.title = title;
            return;
        }
    }

    public Title getTitle()
    {
        return title;
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("TitleEntity: ");
        buf.append("tooltip = ");
        buf.append(getToolTipText());
        return buf.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TitleEntity))
            return false;
        TitleEntity that = (TitleEntity)obj;
        if(!getArea().equals(that.getArea()))
            return false;
        if(!ObjectUtilities.equal(getToolTipText(), that.getToolTipText()))
            return false;
        if(!ObjectUtilities.equal(getURLText(), that.getURLText()))
            return false;
        return title.equals(that.title);
    }

    public int hashCode()
    {
        int result = 41;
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
    private Title title;
}
