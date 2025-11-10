// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GanttCategoryDataset.java

package org.jfree.data.gantt;

import org.jfree.data.category.IntervalCategoryDataset;

public interface GanttCategoryDataset
    extends IntervalCategoryDataset
{

    public abstract Number getPercentComplete(int i, int j);

    public abstract Number getPercentComplete(Comparable comparable, Comparable comparable1);

    public abstract int getSubIntervalCount(int i, int j);

    public abstract int getSubIntervalCount(Comparable comparable, Comparable comparable1);

    public abstract Number getStartValue(int i, int j, int k);

    public abstract Number getStartValue(Comparable comparable, Comparable comparable1, int i);

    public abstract Number getEndValue(int i, int j, int k);

    public abstract Number getEndValue(Comparable comparable, Comparable comparable1, int i);

    public abstract Number getPercentComplete(int i, int j, int k);

    public abstract Number getPercentComplete(Comparable comparable, Comparable comparable1, int i);
}
