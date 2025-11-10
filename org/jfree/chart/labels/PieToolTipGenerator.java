// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieToolTipGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.general.PieDataset;

public interface PieToolTipGenerator
{

    public abstract String generateToolTip(PieDataset piedataset, Comparable comparable);
}
