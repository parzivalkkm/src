// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalXYZDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYZDataset

public interface IntervalXYZDataset
    extends XYZDataset
{

    public abstract Number getStartXValue(int i, int j);

    public abstract Number getEndXValue(int i, int j);

    public abstract Number getStartYValue(int i, int j);

    public abstract Number getEndYValue(int i, int j);

    public abstract Number getStartZValue(int i, int j);

    public abstract Number getEndZValue(int i, int j);
}
