// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, PrimitiveNonBoxingCollection, Internal

final class BooleanArrayList extends AbstractProtobufList
    implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection
{

    public static BooleanArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    BooleanArrayList()
    {
        this(new boolean[10], 0);
    }

    private BooleanArrayList(boolean other[], int size)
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
        if(!(o instanceof BooleanArrayList))
            return super.equals(o);
        BooleanArrayList other = (BooleanArrayList)o;
        if(size != other.size)
            return false;
        boolean arr[] = other.array;
        for(int i = 0; i < size; i++)
            if(array[i] != arr[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(int i = 0; i < size; i++)
            result = 31 * result + Internal.hashBoolean(array[i]);

        return result;
    }

    public Internal.BooleanList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
            throw new IllegalArgumentException();
        else
            return new BooleanArrayList(Arrays.copyOf(array, capacity), size);
    }

    public Boolean get(int index)
    {
        return Boolean.valueOf(getBoolean(index));
    }

    public boolean getBoolean(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public int indexOf(Object element)
    {
        if(!(element instanceof Boolean))
            return -1;
        boolean unboxedElement = ((Boolean)element).booleanValue();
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

    public Boolean set(int index, Boolean element)
    {
        return Boolean.valueOf(setBoolean(index, element.booleanValue()));
    }

    public boolean setBoolean(int index, boolean element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        boolean previousValue = array[index];
        array[index] = element;
        return previousValue;
    }

    public boolean add(Boolean element)
    {
        addBoolean(element.booleanValue());
        return true;
    }

    public void add(int index, Boolean element)
    {
        addBoolean(index, element.booleanValue());
    }

    public void addBoolean(boolean element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            boolean newArray[] = new boolean[length];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
        array[size++] = element;
    }

    private void addBoolean(int index, boolean element)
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
            boolean newArray[] = new boolean[length];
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
        if(!(collection instanceof BooleanArrayList))
            return super.addAll(collection);
        BooleanArrayList list = (BooleanArrayList)collection;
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

    public Boolean remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        boolean value = array[index];
        if(index < size - 1)
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
        modCount++;
        return Boolean.valueOf(value);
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
        return set(i, (Boolean)obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (Boolean)obj);
    }

    public volatile boolean add(Object obj)
    {
        return add((Boolean)obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final BooleanArrayList EMPTY_LIST;
    private boolean array[];
    private int size;

    static 
    {
        EMPTY_LIST = new BooleanArrayList(new boolean[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
