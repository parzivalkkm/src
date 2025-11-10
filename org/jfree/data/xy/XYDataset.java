// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYDataset.java

package org.jfree.data.xy;

import org.jfree.data.DomainOrder;
import org.jfree.data.general.SeriesDataset;

public interface XYDataset
    extends SeriesDataset
{

    public abstract DomainOrder getDomainOrder();

    public abstract int getItemCount(int i);

    public abstract Number getX(int i, int j);

    public abstract double getXValue(int i, int j);

    public abstract Number getY(int i, int j);

    public abstract double getYValue(int i, int j);
}
