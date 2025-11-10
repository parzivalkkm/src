// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultWindDataset.java

package org.jfree.data.xy;

import java.util.*;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.xy:
//            AbstractXYDataset, WindDataItem, WindDataset

public class DefaultWindDataset extends AbstractXYDataset
    implements WindDataset, PublicCloneable
{

    public DefaultWindDataset()
    {
        seriesKeys = new ArrayList();
        allSeriesData = new ArrayList();
    }

    public DefaultWindDataset(Object data[][][])
    {
        this(seriesNameListFromDataArray(((Object [][]) (data))), data);
    }

    public DefaultWindDataset(String seriesNames[], Object data[][][])
    {
        this(Arrays.asList(seriesNames), data);
    }

    public DefaultWindDataset(List seriesKeys, Object data[][][])
    {
        if(seriesKeys == null)
            throw new IllegalArgumentException("Null 'seriesKeys' argument.");
        if(seriesKeys.size() != data.length)
            throw new IllegalArgumentException("The number of series keys does not match the number of series in the data array.");
        this.seriesKeys = seriesKeys;
        int seriesCount = data.length;
        allSeriesData = new ArrayList(seriesCount);
        for(int seriesIndex = 0; seriesIndex < seriesCount; seriesIndex++)
        {
            List oneSeriesData = new ArrayList();
            int maxItemCount = data[seriesIndex].length;
            for(int itemIndex = 0; itemIndex < maxItemCount; itemIndex++)
            {
                Object xObject = data[seriesIndex][itemIndex][0];
                if(xObject == null)
                    continue;
                Number xNumber;
                if(xObject instanceof Number)
                    xNumber = (Number)xObject;
                else
                if(xObject instanceof Date)
                {
                    Date xDate = (Date)xObject;
                    xNumber = new Long(xDate.getTime());
                } else
                {
                    xNumber = new Integer(0);
                }
                Number windDir = (Number)data[seriesIndex][itemIndex][1];
                Number windForce = (Number)data[seriesIndex][itemIndex][2];
                oneSeriesData.add(new WindDataItem(xNumber, windDir, windForce));
            }

            Collections.sort(oneSeriesData);
            allSeriesData.add(seriesIndex, oneSeriesData);
        }

    }

    public int getSeriesCount()
    {
        return allSeriesData.size();
    }

    public int getItemCount(int series)
    {
        if(series < 0 || series >= getSeriesCount())
        {
            throw new IllegalArgumentException("Invalid series index: " + series);
        } else
        {
            List oneSeriesData = (List)allSeriesData.get(series);
            return oneSeriesData.size();
        }
    }

    public Comparable getSeriesKey(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("Invalid series index: " + series);
        else
            return (Comparable)seriesKeys.get(series);
    }

    public Number getX(int series, int item)
    {
        List oneSeriesData = (List)allSeriesData.get(series);
        WindDataItem windItem = (WindDataItem)oneSeriesData.get(item);
        return windItem.getX();
    }

    public Number getY(int series, int item)
    {
        return getWindForce(series, item);
    }

    public Number getWindDirection(int series, int item)
    {
        List oneSeriesData = (List)allSeriesData.get(series);
        WindDataItem windItem = (WindDataItem)oneSeriesData.get(item);
        return windItem.getWindDirection();
    }

    public Number getWindForce(int series, int item)
    {
        List oneSeriesData = (List)allSeriesData.get(series);
        WindDataItem windItem = (WindDataItem)oneSeriesData.get(item);
        return windItem.getWindForce();
    }

    public static List seriesNameListFromDataArray(Object data[][])
    {
        int seriesCount = data.length;
        List seriesNameList = new ArrayList(seriesCount);
        for(int i = 0; i < seriesCount; i++)
            seriesNameList.add("Series " + (i + 1));

        return seriesNameList;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof DefaultWindDataset))
            return false;
        DefaultWindDataset that = (DefaultWindDataset)obj;
        if(!seriesKeys.equals(that.seriesKeys))
            return false;
        return allSeriesData.equals(that.allSeriesData);
    }

    private List seriesKeys;
    private List allSeriesData;
}
