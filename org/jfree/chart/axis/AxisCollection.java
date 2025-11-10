// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxisCollection.java

package org.jfree.chart.axis;

import java.util.ArrayList;
import java.util.List;
import org.jfree.ui.RectangleEdge;

// Referenced classes of package org.jfree.chart.axis:
//            Axis

public class AxisCollection
{

    public AxisCollection()
    {
        axesAtTop = new ArrayList();
        axesAtBottom = new ArrayList();
        axesAtLeft = new ArrayList();
        axesAtRight = new ArrayList();
    }

    public List getAxesAtTop()
    {
        return axesAtTop;
    }

    public List getAxesAtBottom()
    {
        return axesAtBottom;
    }

    public List getAxesAtLeft()
    {
        return axesAtLeft;
    }

    public List getAxesAtRight()
    {
        return axesAtRight;
    }

    public void add(Axis axis, RectangleEdge edge)
    {
        if(axis == null)
            throw new IllegalArgumentException("Null 'axis' argument.");
        if(edge == null)
            throw new IllegalArgumentException("Null 'edge' argument.");
        if(edge == RectangleEdge.TOP)
            axesAtTop.add(axis);
        else
        if(edge == RectangleEdge.BOTTOM)
            axesAtBottom.add(axis);
        else
        if(edge == RectangleEdge.LEFT)
            axesAtLeft.add(axis);
        else
        if(edge == RectangleEdge.RIGHT)
            axesAtRight.add(axis);
    }

    private List axesAtTop;
    private List axesAtBottom;
    private List axesAtLeft;
    private List axesAtRight;
}
