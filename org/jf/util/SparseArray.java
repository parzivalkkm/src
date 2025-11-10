// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseArray.java

package org.jf.util;

import java.util.*;

public class SparseArray
{

    public SparseArray()
    {
        this(10);
    }

    public SparseArray(int initialCapacity)
    {
        mGarbage = false;
        mKeys = new int[initialCapacity];
        mValues = new Object[initialCapacity];
        mSize = 0;
    }

    public Object get(int key)
    {
        return get(key, null);
    }

    public Object get(int key, Object valueIfKeyNotFound)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i < 0 || mValues[i] == DELETED)
            return valueIfKeyNotFound;
        else
            return mValues[i];
    }

    public void delete(int key)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i >= 0 && mValues[i] != DELETED)
        {
            mValues[i] = DELETED;
            mGarbage = true;
        }
    }

    public void remove(int key)
    {
        delete(key);
    }

    private void gc()
    {
        int n = mSize;
        int o = 0;
        int keys[] = mKeys;
        Object values[] = mValues;
        for(int i = 0; i < n; i++)
        {
            Object val = values[i];
            if(val == DELETED)
                continue;
            if(i != o)
            {
                keys[o] = keys[i];
                values[o] = val;
            }
            o++;
        }

        mGarbage = false;
        mSize = o;
    }

    public void put(int key, Object value)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i >= 0)
        {
            mValues[i] = value;
        } else
        {
            i = ~i;
            if(i < mSize && mValues[i] == DELETED)
            {
                mKeys[i] = key;
                mValues[i] = value;
                return;
            }
            if(mGarbage && mSize >= mKeys.length)
            {
                gc();
                i = ~binarySearch(mKeys, 0, mSize, key);
            }
            if(mSize >= mKeys.length)
            {
                int n = Math.max(mSize + 1, mKeys.length * 2);
                int nkeys[] = new int[n];
                Object nvalues[] = new Object[n];
                System.arraycopy(mKeys, 0, nkeys, 0, mKeys.length);
                System.arraycopy(((Object) (mValues)), 0, ((Object) (nvalues)), 0, mValues.length);
                mKeys = nkeys;
                mValues = nvalues;
            }
            if(mSize - i != 0)
            {
                System.arraycopy(mKeys, i, mKeys, i + 1, mSize - i);
                System.arraycopy(((Object) (mValues)), i, ((Object) (mValues)), i + 1, mSize - i);
            }
            mKeys[i] = key;
            mValues[i] = value;
            mSize++;
        }
    }

    public int size()
    {
        if(mGarbage)
            gc();
        return mSize;
    }

    public int keyAt(int index)
    {
        if(mGarbage)
            gc();
        return mKeys[index];
    }

    public Object valueAt(int index)
    {
        if(mGarbage)
            gc();
        return mValues[index];
    }

    public void setValueAt(int index, Object value)
    {
        if(mGarbage)
            gc();
        mValues[index] = value;
    }

    public int indexOfKey(int key)
    {
        if(mGarbage)
            gc();
        return binarySearch(mKeys, 0, mSize, key);
    }

    public int indexOfValue(Object value)
    {
        if(mGarbage)
            gc();
        for(int i = 0; i < mSize; i++)
            if(mValues[i] == value)
                return i;

        return -1;
    }

    public void clear()
    {
        int n = mSize;
        Object values[] = mValues;
        for(int i = 0; i < n; i++)
            values[i] = null;

        mSize = 0;
        mGarbage = false;
    }

    public void append(int key, Object value)
    {
        if(mSize != 0 && key <= mKeys[mSize - 1])
        {
            put(key, value);
            return;
        }
        if(mGarbage && mSize >= mKeys.length)
            gc();
        int pos = mSize;
        if(pos >= mKeys.length)
        {
            int n = Math.max(pos + 1, mKeys.length * 2);
            int nkeys[] = new int[n];
            Object nvalues[] = new Object[n];
            System.arraycopy(mKeys, 0, nkeys, 0, mKeys.length);
            System.arraycopy(((Object) (mValues)), 0, ((Object) (nvalues)), 0, mValues.length);
            mKeys = nkeys;
            mValues = nvalues;
        }
        mKeys[pos] = key;
        mValues[pos] = value;
        mSize = pos + 1;
    }

    public void ensureCapacity(int capacity)
    {
        if(mGarbage && mSize >= mKeys.length)
            gc();
        if(mKeys.length < capacity)
        {
            int nkeys[] = new int[capacity];
            Object nvalues[] = new Object[capacity];
            System.arraycopy(mKeys, 0, nkeys, 0, mKeys.length);
            System.arraycopy(((Object) (mValues)), 0, ((Object) (nvalues)), 0, mValues.length);
            mKeys = nkeys;
            mValues = nvalues;
        }
    }

    private static int binarySearch(int a[], int start, int len, int key)
    {
        int high = start + len;
        for(int low = start - 1; high - low > 1;)
        {
            int guess = (high + low) / 2;
            if(a[guess] < key)
                low = guess;
            else
                high = guess;
        }

        if(high == start + len)
            return ~(start + len);
        if(a[high] == key)
            return high;
        else
            return ~high;
    }

    public List getValues()
    {
        return Collections.unmodifiableList(Arrays.asList(mValues));
    }

    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private int mKeys[];
    private Object mValues[];
    private int mSize;

}
