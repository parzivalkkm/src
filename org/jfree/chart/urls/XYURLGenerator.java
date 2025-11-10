// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYURLGenerator.java

package org.jfree.chart.urls;

import org.jfree.data.xy.XYDataset;

public interface XYURLGenerator
{

    public abstract String generateURL(XYDataset xydataset, int i, int j);
}
