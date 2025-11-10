// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorSeriesCollection.java

package org.jfree.data.xy;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.xy:
//            AbstractXYDataset, VectorSeries, VectorDataItem, VectorXYDataset, 
//            Vector

public class VectorSeriesCollection extends AbstractXYDataset
    implements VectorXYDataset, PublicCloneable, Serializable
{

    public VectorSeriesCollection()
    {
        data = new ArrayList();
    }

    public void addSeries(VectorSeries series)
    {
        if(series == null)
        {
            throw new IllegalArgumentException("Null 'series' argument.");
        } else
        {
            data.add(series);
            series.addChangeListener(this);
            fireDatasetChanged();
            return;
        }
    }

    public boolean removeSeries(VectorSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        boolean removed = data.remove(series);
        if(removed)
        {
            series.removeChangeListener(this);
            fireDatasetChanged();
        }
        return removed;
    }

    public void removeAllSeries()
    {
        for(int i = 0; i < data.size(); i++)
        {
            VectorSeries series = (VectorSeries)data.get(i);
            series.removeChangeListener(this);
        }

        data.clear();
        fireDatasetChanged();
    }

    public int getSeriesCount()
    {
        return data.size();
    }

    public VectorSeries getSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("Series index out of bounds");
        else
            return (VectorSeries)data.get(series);
    }

    public Comparable getSeriesKey(int series)
    {
        return getSeries(series).getKey();
    }

    public int indexOf(VectorSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        else
            return data.indexOf(series);
    }

    public int getItemCount(int series)
    {
        return getSeries(series).getItemCount();
    }

    public double getXValue(int series, int item)
    {
        VectorSeries s = (VectorSeries)data.get(series);
        VectorDataItem di = (VectorDataItem)s.getDataItem(item);
        return di.getXValue();
    }

    public Number getX(int series, int item)
    {
        return new Double(getXValue(series, item));
    }

    public double getYValue(int series, int item)
    {
        VectorSeries s = (VectorSeries)data.get(series);
        VectorDataItem di = (VectorDataItem)s.getDataItem(item);
        return di.getYValue();
    }

    public Number getY(int series, int item)
    {
        return new Double(getYValue(series, item));
    }

    public Vector getVector(int series, int item)
    {
        VectorSeries s = (VectorSeries)data.get(series);
        VectorDataItem di = (VectorDataItem)s.getDataItem(item);
        return di.getVector();
    }

    public double getVectorXValue(int series, int item)
    {
        VectorSeries s = (VectorSeries)data.get(series);
        VectorDataItem di = (VectorDataItem)s.getDataItem(item);
        return di.getVectorX();
    }

    public double getVectorYValue(int series, int item)
    {
        VectorSeries s = (VectorSeries)data.get(series);
        VectorDataItem di = (VectorDataItem)s.getDataItem(item);
        return di.getVectorY();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof VectorSeriesCollection))
        {
            return false;
        } else
        {
            VectorSeriesCollection that = (VectorSeriesCollection)obj;
            return ObjectUtilities.equal(data, that.data);
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        VectorSeriesCollection clone = (VectorSeriesCollection)super.clone();
        clone.data = (List)ObjectUtilities.deepClone(data);
        return clone;
    }

    private List data;
}
