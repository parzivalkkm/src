// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleHistogramDataset.java

package org.jfree.data.statistics;

import java.io.Serializable;
import java.util.*;
import org.jfree.data.DomainOrder;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.xy.AbstractIntervalXYDataset;
import org.jfree.data.xy.IntervalXYDataset;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.statistics:
//            SimpleHistogramBin

public class SimpleHistogramDataset extends AbstractIntervalXYDataset
    implements IntervalXYDataset, Cloneable, PublicCloneable, Serializable
{

    public SimpleHistogramDataset(Comparable key)
    {
        if(key == null)
        {
            throw new IllegalArgumentException("Null 'key' argument.");
        } else
        {
            this.key = key;
            bins = new ArrayList();
            adjustForBinSize = true;
            return;
        }
    }

    public boolean getAdjustForBinSize()
    {
        return adjustForBinSize;
    }

    public void setAdjustForBinSize(boolean adjust)
    {
        adjustForBinSize = adjust;
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public int getSeriesCount()
    {
        return 1;
    }

    public Comparable getSeriesKey(int series)
    {
        return key;
    }

    public DomainOrder getDomainOrder()
    {
        return DomainOrder.ASCENDING;
    }

    public int getItemCount(int series)
    {
        return bins.size();
    }

    public void addBin(SimpleHistogramBin bin)
    {
        for(Iterator iterator = bins.iterator(); iterator.hasNext();)
        {
            SimpleHistogramBin existingBin = (SimpleHistogramBin)iterator.next();
            if(bin.overlapsWith(existingBin))
                throw new RuntimeException("Overlapping bin");
        }

        bins.add(bin);
        Collections.sort(bins);
    }

    public void addObservation(double value)
    {
        addObservation(value, true);
    }

    public void addObservation(double value, boolean notify)
    {
        boolean placed = false;
        Iterator iterator = bins.iterator();
        do
        {
            if(!iterator.hasNext() || placed)
                break;
            SimpleHistogramBin bin = (SimpleHistogramBin)iterator.next();
            if(bin.accepts(value))
            {
                bin.setItemCount(bin.getItemCount() + 1);
                placed = true;
            }
        } while(true);
        if(!placed)
            throw new RuntimeException("No bin.");
        if(notify)
            notifyListeners(new DatasetChangeEvent(this, this));
    }

    public void addObservations(double values[])
    {
        for(int i = 0; i < values.length; i++)
            addObservation(values[i], false);

        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public void clearObservations()
    {
        SimpleHistogramBin bin;
        for(Iterator iterator = bins.iterator(); iterator.hasNext(); bin.setItemCount(0))
            bin = (SimpleHistogramBin)iterator.next();

        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public void removeAllBins()
    {
        bins = new ArrayList();
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public Number getX(int series, int item)
    {
        return new Double(getXValue(series, item));
    }

    public double getXValue(int series, int item)
    {
        SimpleHistogramBin bin = (SimpleHistogramBin)bins.get(item);
        return (bin.getLowerBound() + bin.getUpperBound()) / 2D;
    }

    public Number getY(int series, int item)
    {
        return new Double(getYValue(series, item));
    }

    public double getYValue(int series, int item)
    {
        SimpleHistogramBin bin = (SimpleHistogramBin)bins.get(item);
        if(adjustForBinSize)
            return (double)bin.getItemCount() / (bin.getUpperBound() - bin.getLowerBound());
        else
            return (double)bin.getItemCount();
    }

    public Number getStartX(int series, int item)
    {
        return new Double(getStartXValue(series, item));
    }

    public double getStartXValue(int series, int item)
    {
        SimpleHistogramBin bin = (SimpleHistogramBin)bins.get(item);
        return bin.getLowerBound();
    }

    public Number getEndX(int series, int item)
    {
        return new Double(getEndXValue(series, item));
    }

    public double getEndXValue(int series, int item)
    {
        SimpleHistogramBin bin = (SimpleHistogramBin)bins.get(item);
        return bin.getUpperBound();
    }

    public Number getStartY(int series, int item)
    {
        return getY(series, item);
    }

    public double getStartYValue(int series, int item)
    {
        return getYValue(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return getY(series, item);
    }

    public double getEndYValue(int series, int item)
    {
        return getYValue(series, item);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof SimpleHistogramDataset))
            return false;
        SimpleHistogramDataset that = (SimpleHistogramDataset)obj;
        if(!key.equals(that.key))
            return false;
        if(adjustForBinSize != that.adjustForBinSize)
            return false;
        return bins.equals(that.bins);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        SimpleHistogramDataset clone = (SimpleHistogramDataset)super.clone();
        clone.bins = (List)ObjectUtilities.deepClone(bins);
        return clone;
    }

    private static final long serialVersionUID = 0x6efe976c5365be0bL;
    private Comparable key;
    private List bins;
    private boolean adjustForBinSize;
}
