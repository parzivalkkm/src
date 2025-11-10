// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultKeyedValues.java

package org.jfree.data;

import java.io.Serializable;
import java.util.*;
import org.jfree.util.PublicCloneable;
import org.jfree.util.SortOrder;

// Referenced classes of package org.jfree.data:
//            UnknownKeyException, DefaultKeyedValue, KeyedValueComparator, KeyedValues, 
//            KeyedValueComparatorType

public class DefaultKeyedValues
    implements KeyedValues, Cloneable, PublicCloneable, Serializable
{

    public DefaultKeyedValues()
    {
        keys = new ArrayList();
        values = new ArrayList();
        indexMap = new HashMap();
    }

    public int getItemCount()
    {
        return indexMap.size();
    }

    public Number getValue(int item)
    {
        return (Number)values.get(item);
    }

    public Comparable getKey(int index)
    {
        return (Comparable)keys.get(index);
    }

    public int getIndex(Comparable key)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        Integer i = (Integer)indexMap.get(key);
        if(i == null)
            return -1;
        else
            return i.intValue();
    }

    public List getKeys()
    {
        return (List)keys.clone();
    }

    public Number getValue(Comparable key)
    {
        int index = getIndex(key);
        if(index < 0)
            throw new UnknownKeyException("Key not found: " + key);
        else
            return getValue(index);
    }

    public void addValue(Comparable key, double value)
    {
        addValue(key, ((Number) (new Double(value))));
    }

    public void addValue(Comparable key, Number value)
    {
        setValue(key, value);
    }

    public void setValue(Comparable key, double value)
    {
        setValue(key, ((Number) (new Double(value))));
    }

    public void setValue(Comparable key, Number value)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        int keyIndex = getIndex(key);
        if(keyIndex >= 0)
        {
            keys.set(keyIndex, key);
            values.set(keyIndex, value);
        } else
        {
            keys.add(key);
            values.add(value);
            indexMap.put(key, new Integer(keys.size() - 1));
        }
    }

    public void insertValue(int position, Comparable key, double value)
    {
        insertValue(position, key, ((Number) (new Double(value))));
    }

    public void insertValue(int position, Comparable key, Number value)
    {
        if(position < 0 || position > getItemCount())
            throw new IllegalArgumentException("'position' out of bounds.");
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        int pos = getIndex(key);
        if(pos == position)
        {
            keys.set(pos, key);
            values.set(pos, value);
        } else
        {
            if(pos >= 0)
            {
                keys.remove(pos);
                values.remove(pos);
            }
            keys.add(position, key);
            values.add(position, value);
            rebuildIndex();
        }
    }

    private void rebuildIndex()
    {
        indexMap.clear();
        for(int i = 0; i < keys.size(); i++)
        {
            Object key = keys.get(i);
            indexMap.put(key, new Integer(i));
        }

    }

    public void removeValue(int index)
    {
        keys.remove(index);
        values.remove(index);
        rebuildIndex();
    }

    public void removeValue(Comparable key)
    {
        int index = getIndex(key);
        if(index < 0)
        {
            throw new UnknownKeyException("The key (" + key + ") is not recognised.");
        } else
        {
            removeValue(index);
            return;
        }
    }

    public void clear()
    {
        keys.clear();
        values.clear();
        indexMap.clear();
    }

    public void sortByKeys(SortOrder order)
    {
        int size = keys.size();
        DefaultKeyedValue data[] = new DefaultKeyedValue[size];
        for(int i = 0; i < size; i++)
            data[i] = new DefaultKeyedValue((Comparable)keys.get(i), (Number)values.get(i));

        java.util.Comparator comparator = new KeyedValueComparator(KeyedValueComparatorType.BY_KEY, order);
        Arrays.sort(data, comparator);
        clear();
        for(int i = 0; i < data.length; i++)
        {
            DefaultKeyedValue value = data[i];
            addValue(value.getKey(), value.getValue());
        }

    }

    public void sortByValues(SortOrder order)
    {
        int size = keys.size();
        DefaultKeyedValue data[] = new DefaultKeyedValue[size];
        for(int i = 0; i < size; i++)
            data[i] = new DefaultKeyedValue((Comparable)keys.get(i), (Number)values.get(i));

        java.util.Comparator comparator = new KeyedValueComparator(KeyedValueComparatorType.BY_VALUE, order);
        Arrays.sort(data, comparator);
        clear();
        for(int i = 0; i < data.length; i++)
        {
            DefaultKeyedValue value = data[i];
            addValue(value.getKey(), value.getValue());
        }

    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof KeyedValues))
            return false;
        KeyedValues that = (KeyedValues)obj;
        int count = getItemCount();
        if(count != that.getItemCount())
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
        return keys == null ? 0 : keys.hashCode();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultKeyedValues clone = (DefaultKeyedValues)super.clone();
        clone.keys = (ArrayList)keys.clone();
        clone.values = (ArrayList)values.clone();
        clone.indexMap = (HashMap)indexMap.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x7584ed8745a528edL;
    private ArrayList keys;
    private ArrayList values;
    private HashMap indexMap;
}
