// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContourDataset.java

package org.jfree.data.contour;

import org.jfree.data.Range;
import org.jfree.data.xy.XYZDataset;

/**
 * @deprecated Interface ContourDataset is deprecated
 */

public interface ContourDataset
    extends XYZDataset
{

    public abstract double getMinZValue();

    public abstract double getMaxZValue();

    public abstract Number[] getXValues();

    public abstract Number[] getYValues();

    public abstract Number[] getZValues();

    public abstract int[] indexX();

    public abstract int[] getXIndices();

    public abstract Range getZValueRange(Range range, Range range1);

    public abstract boolean isDateAxis(int i);
}
