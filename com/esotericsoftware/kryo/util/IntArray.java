// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntArray.java

package com.esotericsoftware.kryo.util;

import java.util.Arrays;

public class IntArray
{

    public IntArray()
    {
        this(true, 16);
    }

    public IntArray(int capacity)
    {
        this(true, capacity);
    }

    public IntArray(boolean ordered, int capacity)
    {
        this.ordered = ordered;
        items = new int[capacity];
    }

    public IntArray(IntArray array)
    {
        ordered = array.ordered;
        size = array.size;
        items = new int[size];
        System.arraycopy(array.items, 0, items, 0, size);
    }

    public IntArray(int array[])
    {
        this(true, array, 0, array.length);
    }

    public IntArray(boolean ordered, int array[], int startIndex, int count)
    {
        this(ordered, count);
        size = count;
        System.arraycopy(array, startIndex, items, 0, count);
    }

    public void add(int value)
    {
        int items[] = this.items;
        if(size == items.length)
            items = resize(Math.max(8, (int)((float)size * 1.75F)));
        items[size++] = value;
    }

    public void add(int value1, int value2)
    {
        int items[] = this.items;
        if(size + 1 >= items.length)
            items = resize(Math.max(8, (int)((float)size * 1.75F)));
        items[size] = value1;
        items[size + 1] = value2;
        size += 2;
    }

    public void add(int value1, int value2, int value3)
    {
        int items[] = this.items;
        if(size + 2 >= items.length)
            items = resize(Math.max(8, (int)((float)size * 1.75F)));
        items[size] = value1;
        items[size + 1] = value2;
        items[size + 2] = value3;
        size += 3;
    }

    public void add(int value1, int value2, int value3, int value4)
    {
        int items[] = this.items;
        if(size + 3 >= items.length)
            items = resize(Math.max(8, (int)((float)size * 1.8F)));
        items[size] = value1;
        items[size + 1] = value2;
        items[size + 2] = value3;
        items[size + 3] = value4;
        size += 4;
    }

    public void addAll(IntArray array)
    {
        addAll(array, 0, array.size);
    }

    public void addAll(IntArray array, int offset, int length)
    {
        if(offset + length > array.size)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("offset + length must be <= size: ").append(offset).append(" + ").append(length).append(" <= ").append(array.size).toString());
        } else
        {
            addAll(array.items, offset, length);
            return;
        }
    }

    public transient void addAll(int array[])
    {
        addAll(array, 0, array.length);
    }

    public void addAll(int array[], int offset, int length)
    {
        int items[] = this.items;
        int sizeNeeded = size + length;
        if(sizeNeeded > items.length)
            items = resize(Math.max(8, (int)((float)sizeNeeded * 1.75F)));
        System.arraycopy(array, offset, items, size, length);
        size += length;
    }

    public int get(int index)
    {
        if(index >= size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be >= size: ").append(index).append(" >= ").append(size).toString());
        else
            return items[index];
    }

    public void set(int index, int value)
    {
        if(index >= size)
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be >= size: ").append(index).append(" >= ").append(size).toString());
        } else
        {
            items[index] = value;
            return;
        }
    }

    public void incr(int index, int value)
    {
        if(index >= size)
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be >= size: ").append(index).append(" >= ").append(size).toString());
        } else
        {
            items[index] += value;
            return;
        }
    }

    public void mul(int index, int value)
    {
        if(index >= size)
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be >= size: ").append(index).append(" >= ").append(size).toString());
        } else
        {
            items[index] *= value;
            return;
        }
    }

    public void insert(int index, int value)
    {
        if(index > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be > size: ").append(index).append(" > ").append(size).toString());
        int items[] = this.items;
        if(size == items.length)
            items = resize(Math.max(8, (int)((float)size * 1.75F)));
        if(ordered)
            System.arraycopy(items, index, items, index + 1, size - index);
        else
            items[size] = items[index];
        size++;
        items[index] = value;
    }

    public void swap(int first, int second)
    {
        if(first >= size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("first can't be >= size: ").append(first).append(" >= ").append(size).toString());
        if(second >= size)
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("second can't be >= size: ").append(second).append(" >= ").append(size).toString());
        } else
        {
            int items[] = this.items;
            int firstValue = items[first];
            items[first] = items[second];
            items[second] = firstValue;
            return;
        }
    }

    public boolean contains(int value)
    {
        int i = size - 1;
        int items[] = this.items;
        while(i >= 0) 
            if(items[i--] == value)
                return true;
        return false;
    }

    public int indexOf(int value)
    {
        int items[] = this.items;
        int i = 0;
        for(int n = size; i < n; i++)
            if(items[i] == value)
                return i;

        return -1;
    }

    public int lastIndexOf(int value)
    {
        int items[] = this.items;
        for(int i = size - 1; i >= 0; i--)
            if(items[i] == value)
                return i;

        return -1;
    }

    public boolean removeValue(int value)
    {
        int items[] = this.items;
        int i = 0;
        for(int n = size; i < n; i++)
            if(items[i] == value)
            {
                removeIndex(i);
                return true;
            }

        return false;
    }

    public int removeIndex(int index)
    {
        if(index >= size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index can't be >= size: ").append(index).append(" >= ").append(size).toString());
        int items[] = this.items;
        int value = items[index];
        size--;
        if(ordered)
            System.arraycopy(items, index + 1, items, index, size - index);
        else
            items[index] = items[size];
        return value;
    }

    public void removeRange(int start, int end)
    {
        int n = size;
        if(end >= n)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end can't be >= size: ").append(end).append(" >= ").append(size).toString());
        if(start > end)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("start can't be > end: ").append(start).append(" > ").append(end).toString());
        int count = (end - start) + 1;
        int lastIndex = n - count;
        if(ordered)
        {
            System.arraycopy(items, start + count, items, start, n - (start + count));
        } else
        {
            int i = Math.max(lastIndex, end + 1);
            System.arraycopy(items, i, items, start, n - i);
        }
        size = n - count;
    }

    public boolean removeAll(IntArray array)
    {
        int size = this.size;
        int startSize = size;
        int items[] = this.items;
        int i = 0;
label0:
        for(int n = array.size; i < n; i++)
        {
            int item = array.get(i);
            int ii = 0;
            do
            {
                if(ii >= size)
                    continue label0;
                if(item == items[ii])
                {
                    removeIndex(ii);
                    size--;
                    continue label0;
                }
                ii++;
            } while(true);
        }

        return size != startSize;
    }

    public int pop()
    {
        return items[--size];
    }

    public int peek()
    {
        return items[size - 1];
    }

    public int first()
    {
        if(size == 0)
            throw new IllegalStateException("Array is empty.");
        else
            return items[0];
    }

    public void clear()
    {
        size = 0;
    }

    public int[] shrink()
    {
        if(items.length != size)
            resize(size);
        return items;
    }

    public int[] ensureCapacity(int additionalCapacity)
    {
        if(additionalCapacity < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("additionalCapacity must be >= 0: ").append(additionalCapacity).toString());
        int sizeNeeded = size + additionalCapacity;
        if(sizeNeeded > items.length)
            resize(Math.max(8, sizeNeeded));
        return items;
    }

    public int[] setSize(int newSize)
    {
        if(newSize < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("newSize must be >= 0: ").append(newSize).toString());
        if(newSize > items.length)
            resize(Math.max(8, newSize));
        size = newSize;
        return items;
    }

    protected int[] resize(int newSize)
    {
        int newItems[] = new int[newSize];
        int items[] = this.items;
        System.arraycopy(items, 0, newItems, 0, Math.min(size, newItems.length));
        this.items = newItems;
        return newItems;
    }

    public void sort()
    {
        Arrays.sort(items, 0, size);
    }

    public void reverse()
    {
        int items[] = this.items;
        int i = 0;
        int lastIndex = size - 1;
        for(int n = size / 2; i < n; i++)
        {
            int ii = lastIndex - i;
            int temp = items[i];
            items[i] = items[ii];
            items[ii] = temp;
        }

    }

    public void truncate(int newSize)
    {
        if(size > newSize)
            size = newSize;
    }

    public int[] toArray()
    {
        int array[] = new int[size];
        System.arraycopy(items, 0, array, 0, size);
        return array;
    }

    public int hashCode()
    {
        if(!ordered)
            return super.hashCode();
        int items[] = this.items;
        int h = 1;
        int i = 0;
        for(int n = size; i < n; i++)
            h = h * 31 + items[i];

        return h;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!ordered)
            return false;
        if(!(object instanceof IntArray))
            return false;
        IntArray array = (IntArray)object;
        if(!array.ordered)
            return false;
        int n = size;
        if(n != array.size)
            return false;
        int items1[] = items;
        int items2[] = array.items;
        for(int i = 0; i < n; i++)
            if(items1[i] != items2[i])
                return false;

        return true;
    }

    public String toString()
    {
        if(size == 0)
            return "[]";
        int items[] = this.items;
        StringBuilder buffer = new StringBuilder(32);
        buffer.append('[');
        buffer.append(items[0]);
        for(int i = 1; i < size; i++)
        {
            buffer.append(", ");
            buffer.append(items[i]);
        }

        buffer.append(']');
        return buffer.toString();
    }

    public String toString(String separator)
    {
        if(size == 0)
            return "";
        int items[] = this.items;
        StringBuilder buffer = new StringBuilder(32);
        buffer.append(items[0]);
        for(int i = 1; i < size; i++)
        {
            buffer.append(separator);
            buffer.append(items[i]);
        }

        return buffer.toString();
    }

    public static transient IntArray with(int array[])
    {
        return new IntArray(array);
    }

    public int items[];
    public int size;
    public boolean ordered;
}
