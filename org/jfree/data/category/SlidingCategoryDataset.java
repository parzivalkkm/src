// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SlidingCategoryDataset.java

package org.jfree.data.category;

import java.util.*;
import org.jfree.data.UnknownKeyException;
import org.jfree.data.general.AbstractDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.category:
//            CategoryDataset

public class SlidingCategoryDataset extends AbstractDataset
    implements CategoryDataset
{

    public SlidingCategoryDataset(CategoryDataset underlying, int firstColumn, int maxColumns)
    {
        this.underlying = underlying;
        firstCategoryIndex = firstColumn;
        maximumCategoryCount = maxColumns;
    }

    public CategoryDataset getUnderlyingDataset()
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
        for(int i = firstCategoryIndex; i <= last; i++)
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

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof SlidingCategoryDataset))
            return false;
        SlidingCategoryDataset that = (SlidingCategoryDataset)obj;
        if(firstCategoryIndex != that.firstCategoryIndex)
            return false;
        if(maximumCategoryCount != that.maximumCategoryCount)
            return false;
        return underlying.equals(that.underlying);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        SlidingCategoryDataset clone = (SlidingCategoryDataset)super.clone();
        if(underlying instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)underlying;
            clone.underlying = (CategoryDataset)pc.clone();
        }
        return clone;
    }

    private CategoryDataset underlying;
    private int firstCategoryIndex;
    private int maximumCategoryCount;
}
