// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryToolTipGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.category.CategoryDataset;

public interface CategoryToolTipGenerator
{

    public abstract String generateToolTip(CategoryDataset categorydataset, int i, int j);
}
