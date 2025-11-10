// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TickLabelEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class TickLabelEntity extends ChartEntity
    implements Cloneable, Serializable
{

    public TickLabelEntity(Shape area, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
    }

    private static final long serialVersionUID = 0x97578ff5109dabfL;
}
