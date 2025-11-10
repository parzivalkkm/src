// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.imagemap.ToolTipTagFragmentGenerator;
import org.jfree.chart.imagemap.URLTagFragmentGenerator;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public class ChartEntity
    implements Cloneable, PublicCloneable, Serializable
{

    public ChartEntity(Shape area)
    {
        this(area, null);
    }

    public ChartEntity(Shape area, String toolTipText)
    {
        this(area, toolTipText, null);
    }

    public ChartEntity(Shape area, String toolTipText, String urlText)
    {
        if(area == null)
        {
            throw new IllegalArgumentException("Null 'area' argument.");
        } else
        {
            this.area = area;
            this.toolTipText = toolTipText;
            this.urlText = urlText;
            return;
        }
    }

    public Shape getArea()
    {
        return area;
    }

    public void setArea(Shape area)
    {
        if(area == null)
        {
            throw new IllegalArgumentException("Null 'area' argument.");
        } else
        {
            this.area = area;
            return;
        }
    }

    public String getToolTipText()
    {
        return toolTipText;
    }

    public void setToolTipText(String text)
    {
        toolTipText = text;
    }

    public String getURLText()
    {
        return urlText;
    }

    public void setURLText(String text)
    {
        urlText = text;
    }

    public String getShapeType()
    {
        if(area instanceof Rectangle2D)
            return "rect";
        else
            return "poly";
    }

    public String getShapeCoords()
    {
        if(area instanceof Rectangle2D)
            return getRectCoords((Rectangle2D)area);
        else
            return getPolyCoords(area);
    }

    private String getRectCoords(Rectangle2D rectangle)
    {
        if(rectangle == null)
            throw new IllegalArgumentException("Null 'rectangle' argument.");
        int x1 = (int)rectangle.getX();
        int y1 = (int)rectangle.getY();
        int x2 = x1 + (int)rectangle.getWidth();
        int y2 = y1 + (int)rectangle.getHeight();
        if(x2 == x1)
            x2++;
        if(y2 == y1)
            y2++;
        return x1 + "," + y1 + "," + x2 + "," + y2;
    }

    private String getPolyCoords(Shape shape)
    {
        if(shape == null)
            throw new IllegalArgumentException("Null 'shape' argument.");
        StringBuffer result = new StringBuffer();
        boolean first = true;
        float coords[] = new float[6];
        for(PathIterator pi = shape.getPathIterator(null, 1.0D); !pi.isDone(); pi.next())
        {
            pi.currentSegment(coords);
            if(first)
            {
                first = false;
                result.append((int)coords[0]);
                result.append(",").append((int)coords[1]);
            } else
            {
                result.append(",");
                result.append((int)coords[0]);
                result.append(",");
                result.append((int)coords[1]);
            }
        }

        return result.toString();
    }

    public String getImageMapAreaTag(ToolTipTagFragmentGenerator toolTipTagFragmentGenerator, URLTagFragmentGenerator urlTagFragmentGenerator)
    {
        StringBuffer tag = new StringBuffer();
        boolean hasURL = urlText != null ? !urlText.equals("") : false;
        boolean hasToolTip = toolTipText != null ? !toolTipText.equals("") : false;
        if(hasURL || hasToolTip)
        {
            tag.append("<area shape=\"" + getShapeType() + "\"" + " coords=\"" + getShapeCoords() + "\"");
            if(hasToolTip)
                tag.append(toolTipTagFragmentGenerator.generateToolTipFragment(toolTipText));
            if(hasURL)
                tag.append(urlTagFragmentGenerator.generateURLFragment(urlText));
            else
                tag.append(" nohref=\"nohref\"");
            if(!hasToolTip)
                tag.append(" alt=\"\"");
            tag.append("/>");
        }
        return tag.toString();
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("ChartEntity: ");
        buf.append("tooltip = ");
        buf.append(toolTipText);
        return buf.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ChartEntity))
            return false;
        ChartEntity that = (ChartEntity)obj;
        if(!area.equals(that.area))
            return false;
        if(!ObjectUtilities.equal(toolTipText, that.toolTipText))
            return false;
        return ObjectUtilities.equal(urlText, that.urlText);
    }

    public int hashCode()
    {
        int result = 37;
        result = HashUtilities.hashCode(result, toolTipText);
        result = HashUtilities.hashCode(result, urlText);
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
        SerialUtilities.writeShape(area, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        area = SerialUtilities.readShape(stream);
    }

    private static final long serialVersionUID = 0xc24ca7e433923995L;
    private transient Shape area;
    private String toolTipText;
    private String urlText;
}
