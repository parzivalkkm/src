// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, PrimitiveNonBoxingCollection, Internal

final class DoubleArrayList extends AbstractProtobufList
    implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection
{

    public static DoubleArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    DoubleArrayList()
    {
        this(new double[10], 0);
    }

    private DoubleArrayList(double other[], int size)
    {
        array = other;
        this.size = size;
    }

    protected void removeRange(int fromIndex, int toIndex)
    {
        ensureIsMutable();
        if(toIndex < fromIndex)
        {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        } else
        {
            System.arraycopy(array, toIndex, array, fromIndex, size - toIndex);
            size -= toIndex - fromIndex;
            modCount++;
            return;
        }
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof DoubleArrayList))
            return super.equals(o);
        DoubleArrayList other = (DoubleArrayList)o;
        if(size != other.size)
            return false;
        double arr[] = other.array;
        for(int i = 0; i < size; i++)
            if(Double.doubleToLongBits(array[i]) != Double.doubleToLongBits(arr[i]))
                return false;

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(int i = 0; i < size; i++)
        {
            long bits = Double.doubleToLongBits(array[i]);
            result = 31 * result + Internal.hashLong(bits);
        }

        return result;
    }

    public Internal.DoubleList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
            throw new IllegalArgumentException();
        else
            return new DoubleArrayList(Arrays.copyOf(array, capacity), size);
    }

    public Double get(int index)
    {
        return Double.valueOf(getDouble(index));
    }

    public double getDouble(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public int indexOf(Object element)
    {
        if(!(element instanceof Double))
            return -1;
        double unboxedElement = ((Double)element).doubleValue();
        int numElems = size();
        for(int i = 0; i < numElems; i++)
            if(array[i] == unboxedElement)
                return i;

        return -1;
    }

    public boolean contains(Object element)
    {
        return indexOf(element) != -1;
    }

    public int size()
    {
        return size;
    }

    public Double set(int index, Double element)
    {
        return Double.valueOf(setDouble(index, element.doubleValue()));
    }

    public double setDouble(int index, double element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        double previousValue = array[index];
        array[index] = element;
        return previousValue;
    }

    public boolean add(Double element)
    {
        addDouble(element.doubleValue());
        return true;
    }

    public void add(int index, Double element)
    {
        addDouble(index, element.doubleValue());
    }

    public void addDouble(double element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            double newArray[] = new double[length];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
        array[size++] = element;
    }

    private void addDouble(int index, double element)
    {
        ensureIsMutable();
        if(index < 0 || index > size)
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        if(size < array.length)
        {
            System.arraycopy(array, index, array, index + 1, size - index);
        } else
        {
            int length = (size * 3) / 2 + 1;
            double newArray[] = new double[length];
            System.arraycopy(array, 0, newArray, 0, index);
            System.arraycopy(array, index, newArray, index + 1, size - index);
            array = newArray;
        }
        array[index] = element;
        size++;
        modCount++;
    }

    public boolean addAll(Collection collection)
    {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if(!(collection instanceof DoubleArrayList))
            return super.addAll(collection);
        DoubleArrayList list = (DoubleArrayList)collection;
        if(list.size == 0)
            return false;
        int overflow = 0x7fffffff - size;
        if(overflow < list.size)
            throw new OutOfMemoryError();
        int newSize = size + list.size;
        if(newSize > array.length)
            array = Arrays.copyOf(array, newSize);
        System.arraycopy(list.array, 0, array, size, list.size);
        size = newSize;
        modCount++;
        return true;
    }

    public Double remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        double value = array[index];
        if(index < size - 1)
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
        modCount++;
        return Double.valueOf(value);
    }

    private void ensureIndexInRange(int index)
    {
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        else
            return;
    }

    private String makeOutOfBoundsExceptionMessage(int index)
    {
        return (new StringBuilder()).append("Index:").append(index).append(", Size:").append(size).toString();
    }

    public volatile Object set(int i, Object obj)
    {
        return set(i, (Double)obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (Double)obj);
    }

    public volatile boolean add(Object obj)
    {
        return add((Double)obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final DoubleArrayList EMPTY_LIST;
    private double array[];
    private int size;

    static 
    {
        EMPTY_LIST = new DoubleArrayList(new double[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
