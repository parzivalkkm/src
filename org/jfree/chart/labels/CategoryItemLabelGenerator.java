// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryItemLabelGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.category.CategoryDataset;

public interface CategoryItemLabelGenerator
{

    public abstract String generateRowLabel(CategoryDataset categorydataset, int i);

    public abstract String generateColumnLabel(CategoryDataset categorydataset, int i);

    public abstract String generateLabel(CategoryDataset categorydataset, int i, int j);
}
