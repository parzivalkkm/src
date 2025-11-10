// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Size2D.java

package org.jfree.ui;

import java.io.Serializable;
import org.jfree.util.PublicCloneable;

public class Size2D
    implements Cloneable, PublicCloneable, Serializable
{

    public Size2D()
    {
        this(0.0D, 0.0D);
    }

    public Size2D(double width, double height)
    {
        this.width = width;
        this.height = height;
    }

    public double getWidth()
    {
        return width;
    }

    public void setWidth(double width)
    {
        this.width = width;
    }

    public double getHeight()
    {
        return height;
    }

    public void setHeight(double height)
    {
        this.height = height;
    }

    public String toString()
    {
        return "Size2D[width=" + width + ", height=" + height + "]";
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof Size2D))
            return false;
        Size2D that = (Size2D)obj;
        if(width != that.width)
            return false;
        return height == that.height;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x238085c85372a7f8L;
    public double width;
    public double height;
}
