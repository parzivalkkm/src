// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendItemEntity.java

package org.jfree.chart.entity;

import java.awt.Shape;
import java.io.Serializable;
import org.jfree.data.general.Dataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.entity:
//            ChartEntity

public class LegendItemEntity extends ChartEntity
    implements Cloneable, Serializable
{

    public LegendItemEntity(Shape area)
    {
        super(area);
    }

    public Dataset getDataset()
    {
        return dataset;
    }

    public void setDataset(Dataset dataset)
    {
        this.dataset = dataset;
    }

    public Comparable getSeriesKey()
    {
        return seriesKey;
    }

    public void setSeriesKey(Comparable key)
    {
        seriesKey = key;
    }

    /**
     * @deprecated Method getSeriesIndex is deprecated
     */

    public int getSeriesIndex()
    {
        return seriesIndex;
    }

    /**
     * @deprecated Method setSeriesIndex is deprecated
     */

    public void setSeriesIndex(int index)
    {
        seriesIndex = index;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LegendItemEntity))
            return false;
        LegendItemEntity that = (LegendItemEntity)obj;
        if(!ObjectUtilities.equal(seriesKey, that.seriesKey))
            return false;
        if(seriesIndex != that.seriesIndex)
            return false;
        if(!ObjectUtilities.equal(dataset, that.dataset))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public String toString()
    {
        return "LegendItemEntity: seriesKey=" + seriesKey + ", dataset=" + dataset;
    }

    private static final long serialVersionUID = 0x98cf24dbbeee6772L;
    private Dataset dataset;
    private Comparable seriesKey;
    private int seriesIndex;
}
