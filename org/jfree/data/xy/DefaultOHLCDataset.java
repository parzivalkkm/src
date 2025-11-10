// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultOHLCDataset.java

package org.jfree.data.xy;

import java.util.Arrays;
import java.util.Date;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.xy:
//            AbstractXYDataset, OHLCDataItem, OHLCDataset

public class DefaultOHLCDataset extends AbstractXYDataset
    implements OHLCDataset, PublicCloneable
{

    public DefaultOHLCDataset(Comparable key, OHLCDataItem data[])
    {
        this.key = key;
        this.data = data;
    }

    public Comparable getSeriesKey(int series)
    {
        return key;
    }

    public Number getX(int series, int item)
    {
        return new Long(data[item].getDate().getTime());
    }

    public Date getXDate(int series, int item)
    {
        return data[item].getDate();
    }

    public Number getY(int series, int item)
    {
        return getClose(series, item);
    }

    public Number getHigh(int series, int item)
    {
        return data[item].getHigh();
    }

    public double getHighValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number high = getHigh(series, item);
        if(high != null)
            result = high.doubleValue();
        return result;
    }

    public Number getLow(int series, int item)
    {
        return data[item].getLow();
    }

    public double getLowValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number low = getLow(series, item);
        if(low != null)
            result = low.doubleValue();
        return result;
    }

    public Number getOpen(int series, int item)
    {
        return data[item].getOpen();
    }

    public double getOpenValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number open = getOpen(series, item);
        if(open != null)
            result = open.doubleValue();
        return result;
    }

    public Number getClose(int series, int item)
    {
        return data[item].getClose();
    }

    public double getCloseValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number close = getClose(series, item);
        if(close != null)
            result = close.doubleValue();
        return result;
    }

    public Number getVolume(int series, int item)
    {
        return data[item].getVolume();
    }

    public double getVolumeValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number volume = getVolume(series, item);
        if(volume != null)
            result = volume.doubleValue();
        return result;
    }

    public int getSeriesCount()
    {
        return 1;
    }

    public int getItemCount(int series)
    {
        return data.length;
    }

    public void sortDataByDate()
    {
        Arrays.sort(data);
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof DefaultOHLCDataset))
            return false;
        DefaultOHLCDataset that = (DefaultOHLCDataset)obj;
        if(!key.equals(that.key))
            return false;
        return Arrays.equals(data, that.data);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultOHLCDataset clone = (DefaultOHLCDataset)super.clone();
        clone.data = new OHLCDataItem[data.length];
        System.arraycopy(data, 0, clone.data, 0, data.length);
        return clone;
    }

    private Comparable key;
    private OHLCDataItem data[];
}
