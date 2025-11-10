// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYItemLabelGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.xy.XYDataset;

public interface XYItemLabelGenerator
{

    public abstract String generateLabel(XYDataset xydataset, int i, int j);
}
