// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalXYDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYDataset

public interface IntervalXYDataset
    extends XYDataset
{

    public abstract Number getStartX(int i, int j);

    public abstract double getStartXValue(int i, int j);

    public abstract Number getEndX(int i, int j);

    public abstract double getEndXValue(int i, int j);

    public abstract Number getStartY(int i, int j);

    public abstract double getStartYValue(int i, int j);

    public abstract Number getEndY(int i, int j);

    public abstract double getEndYValue(int i, int j);
}
