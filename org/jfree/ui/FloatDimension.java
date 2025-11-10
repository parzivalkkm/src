// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatDimension.java

package org.jfree.ui;

import java.awt.geom.Dimension2D;
import java.io.Serializable;

public class FloatDimension extends Dimension2D
    implements Serializable
{

    public FloatDimension()
    {
        width = 0.0F;
        height = 0.0F;
    }

    public FloatDimension(FloatDimension fd)
    {
        width = fd.width;
        height = fd.height;
    }

    public FloatDimension(float width, float height)
    {
        this.width = width;
        this.height = height;
    }

    public double getWidth()
    {
        return (double)width;
    }

    public double getHeight()
    {
        return (double)height;
    }

    public void setWidth(double width)
    {
        this.width = (float)width;
    }

    public void setHeight(double height)
    {
        this.height = (float)height;
    }

    public void setSize(double width, double height)
    {
        setHeight((float)height);
        setWidth((float)width);
    }

    public Object clone()
    {
        return super.clone();
    }

    public String toString()
    {
        return getClass().getName() + ":={width=" + getWidth() + ", height=" + getHeight() + "}";
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof FloatDimension))
            return false;
        FloatDimension floatDimension = (FloatDimension)o;
        if(height != floatDimension.height)
            return false;
        return width == floatDimension.width;
    }

    public int hashCode()
    {
        int result = Float.floatToIntBits(width);
        result = 29 * result + Float.floatToIntBits(height);
        return result;
    }

    private static final long serialVersionUID = 0x4a7e8d1414166ed8L;
    private float width;
    private float height;
}
