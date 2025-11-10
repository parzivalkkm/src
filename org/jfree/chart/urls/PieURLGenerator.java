// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieURLGenerator.java

package org.jfree.chart.urls;

import org.jfree.data.general.PieDataset;

public interface PieURLGenerator
{

    public abstract String generateURL(PieDataset piedataset, Comparable comparable, int i);
}
