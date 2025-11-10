// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYDataItem.java

package org.jfree.data.xy;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;

public class XYDataItem
    implements Cloneable, Comparable, Serializable
{

    public XYDataItem(Number x, Number y)
    {
        if(x == null)
        {
            throw new IllegalArgumentException("Null 'x' argument.");
        } else
        {
            this.x = x;
            this.y = y;
            return;
        }
    }

    public XYDataItem(double x, double y)
    {
        this(((Number) (new Double(x))), ((Number) (new Double(y))));
    }

    public Number getX()
    {
        return x;
    }

    public double getXValue()
    {
        return x.doubleValue();
    }

    public Number getY()
    {
        return y;
    }

    public double getYValue()
    {
        double result = (0.0D / 0.0D);
        if(y != null)
            result = y.doubleValue();
        return result;
    }

    public void setY(double y)
    {
        setY(((Number) (new Double(y))));
    }

    public void setY(Number y)
    {
        this.y = y;
    }

    public int compareTo(Object o1)
    {
        int result;
        if(o1 instanceof XYDataItem)
        {
            XYDataItem dataItem = (XYDataItem)o1;
            double compare = x.doubleValue() - dataItem.getX().doubleValue();
            if(compare > 0.0D)
                result = 1;
            else
            if(compare < 0.0D)
                result = -1;
            else
                result = 0;
        } else
        {
            result = 1;
        }
        return result;
    }

    public Object clone()
    {
        Object clone = null;
        try
        {
            clone = super.clone();
        }
        catch(CloneNotSupportedException e)
        {
            e.printStackTrace();
        }
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYDataItem))
            return false;
        XYDataItem that = (XYDataItem)obj;
        if(!x.equals(that.x))
            return false;
        return ObjectUtilities.equal(y, that.y);
    }

    public int hashCode()
    {
        int result = x.hashCode();
        result = 29 * result + (y == null ? 0 : y.hashCode());
        return result;
    }

    public String toString()
    {
        return "[" + getXValue() + ", " + getYValue() + "]";
    }

    private static final long serialVersionUID = 0x262f56ec5174146aL;
    private Number x;
    private Number y;
}
