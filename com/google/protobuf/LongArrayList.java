// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, PrimitiveNonBoxingCollection, Internal

final class LongArrayList extends AbstractProtobufList
    implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection
{

    public static LongArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    LongArrayList()
    {
        this(new long[10], 0);
    }

    private LongArrayList(long other[], int size)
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
        if(!(o instanceof LongArrayList))
            return super.equals(o);
        LongArrayList other = (LongArrayList)o;
        if(size != other.size)
            return false;
        long arr[] = other.array;
        for(int i = 0; i < size; i++)
            if(array[i] != arr[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(int i = 0; i < size; i++)
            result = 31 * result + Internal.hashLong(array[i]);

        return result;
    }

    public Internal.LongList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
            throw new IllegalArgumentException();
        else
            return new LongArrayList(Arrays.copyOf(array, capacity), size);
    }

    public Long get(int index)
    {
        return Long.valueOf(getLong(index));
    }

    public long getLong(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public int indexOf(Object element)
    {
        if(!(element instanceof Long))
            return -1;
        long unboxedElement = ((Long)element).longValue();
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

    public Long set(int index, Long element)
    {
        return Long.valueOf(setLong(index, element.longValue()));
    }

    public long setLong(int index, long element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        long previousValue = array[index];
        array[index] = element;
        return previousValue;
    }

    public boolean add(Long element)
    {
        addLong(element.longValue());
        return true;
    }

    public void add(int index, Long element)
    {
        addLong(index, element.longValue());
    }

    public void addLong(long element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            long newArray[] = new long[length];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
        array[size++] = element;
    }

    private void addLong(int index, long element)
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
            long newArray[] = new long[length];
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
        if(!(collection instanceof LongArrayList))
            return super.addAll(collection);
        LongArrayList list = (LongArrayList)collection;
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

    public Long remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        long value = array[index];
        if(index < size - 1)
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
        modCount++;
        return Long.valueOf(value);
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
        return set(i, (Long)obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (Long)obj);
    }

    public volatile boolean add(Object obj)
    {
        return add((Long)obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final LongArrayList EMPTY_LIST;
    private long array[];
    private int size;

    static 
    {
        EMPTY_LIST = new LongArrayList(new long[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
