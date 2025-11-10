// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtobufArrayList.java

package com.google.protobuf;

import java.util.Arrays;
import java.util.RandomAccess;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, Internal

final class ProtobufArrayList extends AbstractProtobufList
    implements RandomAccess
{

    public static ProtobufArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    ProtobufArrayList()
    {
        this((Object[])new Object[10], 0);
    }

    private ProtobufArrayList(Object array[], int size)
    {
        this.array = array;
        this.size = size;
    }

    public ProtobufArrayList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
        {
            throw new IllegalArgumentException();
        } else
        {
            Object newArray[] = Arrays.copyOf(array, capacity);
            return new ProtobufArrayList(newArray, size);
        }
    }

    public boolean add(Object element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            Object newArray[] = Arrays.copyOf(array, length);
            array = newArray;
        }
        array[size++] = element;
        modCount++;
        return true;
    }

    public void add(int index, Object element)
    {
        ensureIsMutable();
        if(index < 0 || index > size)
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        if(size < array.length)
        {
            System.arraycopy(((Object) (array)), index, ((Object) (array)), index + 1, size - index);
        } else
        {
            int length = (size * 3) / 2 + 1;
            Object newArray[] = createArray(length);
            System.arraycopy(((Object) (array)), 0, ((Object) (newArray)), 0, index);
            System.arraycopy(((Object) (array)), index, ((Object) (newArray)), index + 1, size - index);
            array = newArray;
        }
        array[index] = element;
        size++;
        modCount++;
    }

    public Object get(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public Object remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        Object value = array[index];
        if(index < size - 1)
            System.arraycopy(((Object) (array)), index + 1, ((Object) (array)), index, size - index - 1);
        size--;
        modCount++;
        return value;
    }

    public Object set(int index, Object element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        Object toReturn = array[index];
        array[index] = element;
        modCount++;
        return toReturn;
    }

    public int size()
    {
        return size;
    }

    private static Object[] createArray(int capacity)
    {
        return (Object[])new Object[capacity];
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

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    private static final ProtobufArrayList EMPTY_LIST;
    private Object array[];
    private int size;

    static 
    {
        EMPTY_LIST = new ProtobufArrayList(new Object[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
