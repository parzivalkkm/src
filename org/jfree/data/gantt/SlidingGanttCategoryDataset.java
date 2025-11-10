// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SlidingGanttCategoryDataset.java

package org.jfree.data.gantt;

import java.util.*;
import org.jfree.data.UnknownKeyException;
import org.jfree.data.general.AbstractDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.gantt:
//            GanttCategoryDataset

public class SlidingGanttCategoryDataset extends AbstractDataset
    implements GanttCategoryDataset
{

    public SlidingGanttCategoryDataset(GanttCategoryDataset underlying, int firstColumn, int maxColumns)
    {
        this.underlying = underlying;
        firstCategoryIndex = firstColumn;
        maximumCategoryCount = maxColumns;
    }

    public GanttCategoryDataset getUnderlyingDataset()
    {
        return underlying;
    }

    public int getFirstCategoryIndex()
    {
        return firstCategoryIndex;
    }

    public void setFirstCategoryIndex(int first)
    {
        if(first < 0 || first >= underlying.getColumnCount())
        {
            throw new IllegalArgumentException("Invalid index.");
        } else
        {
            firstCategoryIndex = first;
            fireDatasetChanged();
            return;
        }
    }

    public int getMaximumCategoryCount()
    {
        return maximumCategoryCount;
    }

    public void setMaximumCategoryCount(int max)
    {
        if(max < 0)
        {
            throw new IllegalArgumentException("Requires 'max' >= 0.");
        } else
        {
            maximumCategoryCount = max;
            fireDatasetChanged();
            return;
        }
    }

    private int lastCategoryIndex()
    {
        if(maximumCategoryCount == 0)
            return -1;
        else
            return Math.min(firstCategoryIndex + maximumCategoryCount, underlying.getColumnCount()) - 1;
    }

    public int getColumnIndex(Comparable key)
    {
        int index = underlying.getColumnIndex(key);
        if(index >= firstCategoryIndex && index <= lastCategoryIndex())
            return index - firstCategoryIndex;
        else
            return -1;
    }

    public Comparable getColumnKey(int column)
    {
        return underlying.getColumnKey(column + firstCategoryIndex);
    }

    public List getColumnKeys()
    {
        List result = new ArrayList();
        int last = lastCategoryIndex();
        for(int i = firstCategoryIndex; i < last; i++)
            result.add(underlying.getColumnKey(i));

        return Collections.unmodifiableList(result);
    }

    public int getRowIndex(Comparable key)
    {
        return underlying.getRowIndex(key);
    }

    public Comparable getRowKey(int row)
    {
        return underlying.getRowKey(row);
    }

    public List getRowKeys()
    {
        return underlying.getRowKeys();
    }

    public Number getValue(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getValue(r, c + firstCategoryIndex);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public int getColumnCount()
    {
        int last = lastCategoryIndex();
        if(last == -1)
            return 0;
        else
            return Math.max((last - firstCategoryIndex) + 1, 0);
    }

    public int getRowCount()
    {
        return underlying.getRowCount();
    }

    public Number getValue(int row, int column)
    {
        return underlying.getValue(row, column + firstCategoryIndex);
    }

    public Number getPercentComplete(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getPercentComplete(r, c + firstCategoryIndex);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getPercentComplete(Comparable rowKey, Comparable columnKey, int subinterval)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getPercentComplete(r, c + firstCategoryIndex, subinterval);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getEndValue(Comparable rowKey, Comparable columnKey, int subinterval)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getEndValue(r, c + firstCategoryIndex, subinterval);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getEndValue(int row, int column, int subinterval)
    {
        return underlying.getEndValue(row, column + firstCategoryIndex, subinterval);
    }

    public Number getPercentComplete(int series, int category)
    {
        return underlying.getPercentComplete(series, category + firstCategoryIndex);
    }

    public Number getPercentComplete(int row, int column, int subinterval)
    {
        return underlying.getPercentComplete(row, column + firstCategoryIndex, subinterval);
    }

    public Number getStartValue(Comparable rowKey, Comparable columnKey, int subinterval)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getStartValue(r, c + firstCategoryIndex, subinterval);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getStartValue(int row, int column, int subinterval)
    {
        return underlying.getStartValue(row, column + firstCategoryIndex, subinterval);
    }

    public int getSubIntervalCount(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getSubIntervalCount(r, c + firstCategoryIndex);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public int getSubIntervalCount(int row, int column)
    {
        return underlying.getSubIntervalCount(row, column + firstCategoryIndex);
    }

    public Number getStartValue(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getStartValue(r, c + firstCategoryIndex);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getStartValue(int row, int column)
    {
        return underlying.getStartValue(row, column + firstCategoryIndex);
    }

    public Number getEndValue(Comparable rowKey, Comparable columnKey)
    {
        int r = getRowIndex(rowKey);
        int c = getColumnIndex(columnKey);
        if(c != -1)
            return underlying.getEndValue(r, c + firstCategoryIndex);
        else
            throw new UnknownKeyException("Unknown columnKey: " + columnKey);
    }

    public Number getEndValue(int series, int category)
    {
        return underlying.getEndValue(series, category + firstCategoryIndex);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof SlidingGanttCategoryDataset))
            return false;
        SlidingGanttCategoryDataset that = (SlidingGanttCategoryDataset)obj;
        if(firstCategoryIndex != that.firstCategoryIndex)
            return false;
        if(maximumCategoryCount != that.maximumCategoryCount)
            return false;
        return underlying.equals(that.underlying);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        SlidingGanttCategoryDataset clone = (SlidingGanttCategoryDataset)super.clone();
        if(underlying instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)underlying;
            clone.underlying = (GanttCategoryDataset)pc.clone();
        }
        return clone;
    }

    private GanttCategoryDataset underlying;
    private int firstCategoryIndex;
    private int maximumCategoryCount;
}
