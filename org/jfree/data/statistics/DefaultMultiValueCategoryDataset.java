// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMultiValueCategoryDataset.java

package org.jfree.data.statistics;

import java.util.*;
import org.jfree.data.*;
import org.jfree.data.general.AbstractDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.statistics:
//            MultiValueCategoryDataset

public class DefaultMultiValueCategoryDataset extends AbstractDataset
    implements MultiValueCategoryDataset, RangeInfo, PublicCloneable
{

    public DefaultMultiValueCategoryDataset()
    {
        data = new KeyedObjects2D();
        minimumRangeValue = null;
        maximumRangeValue = null;
        rangeBounds = new Range(0.0D, 0.0D);
    }

    public void add(List values, Comparable rowKey, Comparable columnKey)
    {
        if(values == null)
            throw new IllegalArgumentException("Null 'values' argument.");
        if(rowKey == null)
            throw new IllegalArgumentException("Null 'rowKey' argument.");
        if(columnKey == null)
            throw new IllegalArgumentException("Null 'columnKey' argument.");
        List vlist = new ArrayList(values.size());
        Iterator iterator = values.listIterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object obj = iterator.next();
            if(obj instanceof Number)
            {
                Number n = (Number)obj;
                double v = n.doubleValue();
                if(!Double.isNaN(v))
                    vlist.add(n);
            }
        } while(true);
        Collections.sort(vlist);
        data.addObject(vlist, rowKey, columnKey);
        if(vlist.size() > 0)
        {
            double maxval = (-1.0D / 0.0D);
            double minval = (1.0D / 0.0D);
            for(int i = 0; i < vlist.size(); i++)
            {
                Number n = (Number)vlist.get(i);
                double v = n.doubleValue();
                minval = Math.min(minval, v);
                maxval = Math.max(maxval, v);
            }

            if(maximumRangeValue == null)
                maximumRangeValue = new Double(maxval);
            else
            if(maxval > maximumRangeValue.doubleValue())
                maximumRangeValue = new Double(maxval);
            if(minimumRangeValue == null)
                minimumRangeValue = new Double(minval);
            else
            if(minval < minimumRangeValue.doubleValue())
                minimumRangeValue = new Double(minval);
            rangeBounds = new Range(minimumRangeValue.doubleValue(), maximumRangeValue.doubleValue());
        }
        fireDatasetChanged();
    }

    public List getValues(int row, int column)
    {
        List values = (List)data.getObject(row, column);
        if(values != null)
            return Collections.unmodifiableList(values);
        else
            return Collections.EMPTY_LIST;
    }

    public List getValues(Comparable rowKey, Comparable columnKey)
    {
        return Collections.unmodifiableList((List)data.getObject(rowKey, columnKey));
    }

    public Number getValue(Comparable row, Comparable column)
    {
        List l = (List)data.getObject(row, column);
        double average = 0.0D;
        int count = 0;
        if(l != null && l.size() > 0)
        {
            for(int i = 0; i < l.size(); i++)
            {
                Number n = (Number)l.get(i);
                average += n.doubleValue();
                count++;
            }

            if(count > 0)
                average /= count;
        }
        if(count == 0)
            return null;
        else
            return new Double(average);
    }

    public Number getValue(int row, int column)
    {
        List l = (List)data.getObject(row, column);
        double average = 0.0D;
        int count = 0;
        if(l != null && l.size() > 0)
        {
            for(int i = 0; i < l.size(); i++)
            {
                Number n = (Number)l.get(i);
                average += n.doubleValue();
                count++;
            }

            if(count > 0)
                average /= count;
        }
        if(count == 0)
            return null;
        else
            return new Double(average);
    }

    public int getColumnIndex(Comparable key)
    {
        return data.getColumnIndex(key);
    }

    public Comparable getColumnKey(int column)
    {
        return data.getColumnKey(column);
    }

    public List getColumnKeys()
    {
        return data.getColumnKeys();
    }

    public int getRowIndex(Comparable key)
    {
        return data.getRowIndex(key);
    }

    public Comparable getRowKey(int row)
    {
        return data.getRowKey(row);
    }

    public List getRowKeys()
    {
        return data.getRowKeys();
    }

    public int getRowCount()
    {
        return data.getRowCount();
    }

    public int getColumnCount()
    {
        return data.getColumnCount();
    }

    public double getRangeLowerBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        if(minimumRangeValue != null)
            result = minimumRangeValue.doubleValue();
        return result;
    }

    public double getRangeUpperBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        if(maximumRangeValue != null)
            result = maximumRangeValue.doubleValue();
        return result;
    }

    public Range getRangeBounds(boolean includeInterval)
    {
        return rangeBounds;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultMultiValueCategoryDataset))
        {
            return false;
        } else
        {
            DefaultMultiValueCategoryDataset that = (DefaultMultiValueCategoryDataset)obj;
            return data.equals(that.data);
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultMultiValueCategoryDataset clone = (DefaultMultiValueCategoryDataset)super.clone();
        clone.data = (KeyedObjects2D)data.clone();
        return clone;
    }

    protected KeyedObjects2D data;
    private Number minimumRangeValue;
    private Number maximumRangeValue;
    private Range rangeBounds;
}
