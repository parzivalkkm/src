// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseIntArray.java

package org.jf.util;


public class SparseIntArray
{

    public SparseIntArray()
    {
        this(10);
    }

    public SparseIntArray(int initialCapacity)
    {
        mKeys = new int[initialCapacity];
        mValues = new int[initialCapacity];
        mSize = 0;
    }

    public int get(int key)
    {
        return get(key, 0);
    }

    public int get(int key, int valueIfKeyNotFound)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i < 0)
            return valueIfKeyNotFound;
        else
            return mValues[i];
    }

    public int getClosestSmaller(int key)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i < 0)
        {
            i = ~i;
            if(i > 0)
                i--;
            return mValues[i];
        } else
        {
            return mValues[i];
        }
    }

    public void delete(int key)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i >= 0)
            removeAt(i);
    }

    public void removeAt(int index)
    {
        System.arraycopy(mKeys, index + 1, mKeys, index, mSize - (index + 1));
        System.arraycopy(mValues, index + 1, mValues, index, mSize - (index + 1));
        mSize--;
    }

    public void put(int key, int value)
    {
        int i = binarySearch(mKeys, 0, mSize, key);
        if(i >= 0)
        {
            mValues[i] = value;
        } else
        {
            i = ~i;
            if(mSize >= mKeys.length)
            {
                int n = Math.max(mSize + 1, mKeys.length * 2);
                int nkeys[] = new int[n];
                int nvalues[] = new int[n];
                System.arraycopy(mKeys, 0, nkeys, 0, mKeys.length);
                System.arraycopy(mValues, 0, nvalues, 0, mValues.length);
                mKeys = nkeys;
                mValues = nvalues;
            }
            if(mSize - i != 0)
            {
                System.arraycopy(mKeys, i, mKeys, i + 1, mSize - i);
                System.arraycopy(mValues, i, mValues, i + 1, mSize - i);
            }
            mKeys[i] = key;
            mValues[i] = value;
            mSize++;
        }
    }

    public int size()
    {
        return mSize;
    }

    public int keyAt(int index)
    {
        return mKeys[index];
    }

    public int valueAt(int index)
    {
        return mValues[index];
    }

    public int indexOfKey(int key)
    {
        return binarySearch(mKeys, 0, mSize, key);
    }

    public int indexOfValue(int value)
    {
        for(int i = 0; i < mSize; i++)
            if(mValues[i] == value)
                return i;

        return -1;
    }

    public void clear()
    {
        mSize = 0;
    }

    public void append(int key, int value)
    {
        if(mSize != 0 && key <= mKeys[mSize - 1])
        {
            put(key, value);
            return;
        }
        int pos = mSize;
        if(pos >= mKeys.length)
        {
            int n = Math.max(pos + 1, mKeys.length * 2);
            int nkeys[] = new int[n];
            int nvalues[] = new int[n];
            System.arraycopy(mKeys, 0, nkeys, 0, mKeys.length);
            System.arraycopy(mValues, 0, nvalues, 0, mValues.length);
            mKeys = nkeys;
            mValues = nvalues;
        }
        mKeys[pos] = key;
        mValues[pos] = value;
        mSize = pos + 1;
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

    private int mKeys[];
    private int mValues[];
    private int mSize;
}
