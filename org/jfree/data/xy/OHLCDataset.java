// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OHLCDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYDataset

public interface OHLCDataset
    extends XYDataset
{

    public abstract Number getHigh(int i, int j);

    public abstract double getHighValue(int i, int j);

    public abstract Number getLow(int i, int j);

    public abstract double getLowValue(int i, int j);

    public abstract Number getOpen(int i, int j);

    public abstract double getOpenValue(int i, int j);

    public abstract Number getClose(int i, int j);

    public abstract double getCloseValue(int i, int j);

    public abstract Number getVolume(int i, int j);

    public abstract double getVolumeValue(int i, int j);
}
