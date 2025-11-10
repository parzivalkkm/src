// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYItemEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import org.jfree.data.xy.XYDataset;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class XYItemEntity extends ChartEntity
{

    public XYItemEntity(Shape area, XYDataset dataset, int series, int item, String toolTipText, String urlText)
    {
        super(area, toolTipText, urlText);
        this.dataset = dataset;
        this.series = series;
        this.item = item;
    }

    public XYDataset getDataset()
    {
        return dataset;
    }

    public void setDataset(XYDataset dataset)
    {
        this.dataset = dataset;
    }

    public int getSeriesIndex()
    {
        return series;
    }

    public void setSeriesIndex(int series)
    {
        this.series = series;
    }

    public int getItem()
    {
        return item;
    }

    public void setItem(int item)
    {
        this.item = item;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if((obj instanceof XYItemEntity) && super.equals(obj))
        {
            XYItemEntity ie = (XYItemEntity)obj;
            if(series != ie.series)
                return false;
            return item == ie.item;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return "XYItemEntity: series = " + getSeriesIndex() + ", item = " + getItem() + ", dataset = " + getDataset();
    }

    private static final long serialVersionUID = 0xca47ef50af884f85L;
    private transient XYDataset dataset;
    private int series;
    private int item;
}
