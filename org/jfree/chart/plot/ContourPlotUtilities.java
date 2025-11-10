// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContourPlotUtilities.java

package org.jfree.chart.plot;

import org.jfree.data.Range;
import org.jfree.data.contour.ContourDataset;
import org.jfree.data.contour.DefaultContourDataset;

/**
 * @deprecated Class ContourPlotUtilities is deprecated
 */

public abstract class ContourPlotUtilities
{

    public ContourPlotUtilities()
    {
    }

    public static Range visibleRange(ContourDataset data, Range x, Range y)
    {
        Range range = null;
        range = ((DefaultContourDataset)data).getZValueRange(x, y);
        return range;
    }
}
