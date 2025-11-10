// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategorySeriesLabelGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.category.CategoryDataset;

public interface CategorySeriesLabelGenerator
{

    public abstract String generateLabel(CategoryDataset categorydataset, int i);
}
