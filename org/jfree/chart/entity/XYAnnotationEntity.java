// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYAnnotationEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class XYAnnotationEntity extends ChartEntity
    implements Serializable
{

    public XYAnnotationEntity(Shape hotspot, int rendererIndex, String toolTipText, String urlText)
    {
        super(hotspot, toolTipText, urlText);
        this.rendererIndex = rendererIndex;
    }

    public int getRendererIndex()
    {
        return rendererIndex;
    }

    public void setRendererIndex(int index)
    {
        rendererIndex = index;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof XYAnnotationEntity))
            return false;
        XYAnnotationEntity that = (XYAnnotationEntity)obj;
        return rendererIndex == that.rendererIndex;
    }

    private static final long serialVersionUID = 0x207a896f81c0baffL;
    private int rendererIndex;
}
