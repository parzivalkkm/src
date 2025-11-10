// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, PrimitiveNonBoxingCollection, Internal

final class IntArrayList extends AbstractProtobufList
    implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection
{

    public static IntArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    IntArrayList()
    {
        this(new int[10], 0);
    }

    private IntArrayList(int other[], int size)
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
        if(!(o instanceof IntArrayList))
            return super.equals(o);
        IntArrayList other = (IntArrayList)o;
        if(size != other.size)
            return false;
        int arr[] = other.array;
        for(int i = 0; i < size; i++)
            if(array[i] != arr[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(int i = 0; i < size; i++)
            result = 31 * result + array[i];

        return result;
    }

    public Internal.IntList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
            throw new IllegalArgumentException();
        else
            return new IntArrayList(Arrays.copyOf(array, capacity), size);
    }

    public Integer get(int index)
    {
        return Integer.valueOf(getInt(index));
    }

    public int getInt(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public int indexOf(Object element)
    {
        if(!(element instanceof Integer))
            return -1;
        int unboxedElement = ((Integer)element).intValue();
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

    public Integer set(int index, Integer element)
    {
        return Integer.valueOf(setInt(index, element.intValue()));
    }

    public int setInt(int index, int element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        int previousValue = array[index];
        array[index] = element;
        return previousValue;
    }

    public boolean add(Integer element)
    {
        addInt(element.intValue());
        return true;
    }

    public void add(int index, Integer element)
    {
        addInt(index, element.intValue());
    }

    public void addInt(int element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            int newArray[] = new int[length];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
        array[size++] = element;
    }

    private void addInt(int index, int element)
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
            int newArray[] = new int[length];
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
        if(!(collection instanceof IntArrayList))
            return super.addAll(collection);
        IntArrayList list = (IntArrayList)collection;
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

    public Integer remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        int value = array[index];
        if(index < size - 1)
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
        modCount++;
        return Integer.valueOf(value);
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
        return set(i, (Integer)obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (Integer)obj);
    }

    public volatile boolean add(Object obj)
    {
        return add((Integer)obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final IntArrayList EMPTY_LIST;
    private int array[];
    private int size;

    static 
    {
        EMPTY_LIST = new IntArrayList(new int[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
