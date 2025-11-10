// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorDataItem.java

package org.jfree.data.xy;

import org.jfree.data.ComparableObjectItem;

// Referenced classes of package org.jfree.data.xy:
//            XYCoordinate, Vector

public class VectorDataItem extends ComparableObjectItem
{

    public VectorDataItem(double x, double y, double deltaX, double deltaY)
    {
        super(new XYCoordinate(x, y), new Vector(deltaX, deltaY));
    }

    public double getXValue()
    {
        XYCoordinate xy = (XYCoordinate)getComparable();
        return xy.getX();
    }

    public double getYValue()
    {
        XYCoordinate xy = (XYCoordinate)getComparable();
        return xy.getY();
    }

    public Vector getVector()
    {
        return (Vector)getObject();
    }

    public double getVectorX()
    {
        Vector vi = (Vector)getObject();
        if(vi != null)
            return vi.getX();
        else
            return (0.0D / 0.0D);
    }

    public double getVectorY()
    {
        Vector vi = (Vector)getObject();
        if(vi != null)
            return vi.getY();
        else
            return (0.0D / 0.0D);
    }
}
