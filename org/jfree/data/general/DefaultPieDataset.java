// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultPieDataset.java

package org.jfree.data.general;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.KeyedValues;
import org.jfree.util.PublicCloneable;
import org.jfree.util.SortOrder;

// Referenced classes of package org.jfree.data.general:
//            AbstractDataset, PieDataset

public class DefaultPieDataset extends AbstractDataset
    implements PieDataset, Cloneable, PublicCloneable, Serializable
{

    public DefaultPieDataset()
    {
        data = new DefaultKeyedValues();
    }

    public DefaultPieDataset(KeyedValues data)
    {
        if(data == null)
            throw new IllegalArgumentException("Null 'data' argument.");
        this.data = new DefaultKeyedValues();
        for(int i = 0; i < data.getItemCount(); i++)
            this.data.addValue(data.getKey(i), data.getValue(i));

    }

    public int getItemCount()
    {
        return data.getItemCount();
    }

    public List getKeys()
    {
        return Collections.unmodifiableList(data.getKeys());
    }

    public Comparable getKey(int item)
    {
        return data.getKey(item);
    }

    public int getIndex(Comparable key)
    {
        return data.getIndex(key);
    }

    public Number getValue(int item)
    {
        Number result = null;
        if(getItemCount() > item)
            result = data.getValue(item);
        return result;
    }

    public Number getValue(Comparable key)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        else
            return data.getValue(key);
    }

    public void setValue(Comparable key, Number value)
    {
        data.setValue(key, value);
        fireDatasetChanged();
    }

    public void setValue(Comparable key, double value)
    {
        setValue(key, ((Number) (new Double(value))));
    }

    public void insertValue(int position, Comparable key, double value)
    {
        insertValue(position, key, ((Number) (new Double(value))));
    }

    public void insertValue(int position, Comparable key, Number value)
    {
        data.insertValue(position, key, value);
        fireDatasetChanged();
    }

    public void remove(Comparable key)
    {
        data.removeValue(key);
        fireDatasetChanged();
    }

    public void clear()
    {
        if(getItemCount() > 0)
        {
            data.clear();
            fireDatasetChanged();
        }
    }

    public void sortByKeys(SortOrder order)
    {
        data.sortByKeys(order);
        fireDatasetChanged();
    }

    public void sortByValues(SortOrder order)
    {
        data.sortByValues(order);
        fireDatasetChanged();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PieDataset))
            return false;
        PieDataset that = (PieDataset)obj;
        int count = getItemCount();
        if(that.getItemCount() != count)
            return false;
        for(int i = 0; i < count; i++)
        {
            Comparable k1 = getKey(i);
            Comparable k2 = that.getKey(i);
            if(!k1.equals(k2))
                return false;
            Number v1 = getValue(i);
            Number v2 = that.getValue(i);
            if(v1 == null)
            {
                if(v2 != null)
                    return false;
                continue;
            }
            if(!v1.equals(v2))
                return false;
        }

        return true;
    }

    public int hashCode()
    {
        return data.hashCode();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultPieDataset clone = (DefaultPieDataset)super.clone();
        clone.data = (DefaultKeyedValues)data.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x284fba50637cec4aL;
    private DefaultKeyedValues data;
}
