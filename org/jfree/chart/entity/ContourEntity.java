// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContourEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

/**
 * @deprecated Class ContourEntity is deprecated
 */

public class ContourEntity extends ChartEntity
    implements Cloneable, Serializable
{

    public ContourEntity(Shape area, String toolTipText)
    {
        super(area, toolTipText);
        index = -1;
    }

    public ContourEntity(Shape area, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        index = -1;
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if((obj instanceof ContourEntity) && super.equals(obj))
        {
            ContourEntity ce = (ContourEntity)obj;
            return index == ce.index;
        } else
        {
            return false;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x11575dc4948f468fL;
    private int index;
}
