// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatisticalCategoryDataset.java

package org.jfree.data.statistics;

import org.jfree.data.category.CategoryDataset;

public interface StatisticalCategoryDataset
    extends CategoryDataset
{

    public abstract Number getMeanValue(int i, int j);

    public abstract Number getMeanValue(Comparable comparable, Comparable comparable1);

    public abstract Number getStdDevValue(int i, int j);

    public abstract Number getStdDevValue(Comparable comparable, Comparable comparable1);
}
