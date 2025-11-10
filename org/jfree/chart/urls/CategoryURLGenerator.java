// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryURLGenerator.java

package org.jfree.chart.urls;

import org.jfree.data.category.CategoryDataset;

public interface CategoryURLGenerator
{

    public abstract String generateURL(CategoryDataset categorydataset, int i, int j);
}
