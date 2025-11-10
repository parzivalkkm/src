// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatArrayList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, PrimitiveNonBoxingCollection, Internal

final class FloatArrayList extends AbstractProtobufList
    implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection
{

    public static FloatArrayList emptyList()
    {
        return EMPTY_LIST;
    }

    FloatArrayList()
    {
        this(new float[10], 0);
    }

    private FloatArrayList(float other[], int size)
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
        if(!(o instanceof FloatArrayList))
            return super.equals(o);
        FloatArrayList other = (FloatArrayList)o;
        if(size != other.size)
            return false;
        float arr[] = other.array;
        for(int i = 0; i < size; i++)
            if(Float.floatToIntBits(array[i]) != Float.floatToIntBits(arr[i]))
                return false;

        return true;
    }

    public int hashCode()
    {
        int result = 1;
        for(int i = 0; i < size; i++)
            result = 31 * result + Float.floatToIntBits(array[i]);

        return result;
    }

    public Internal.FloatList mutableCopyWithCapacity(int capacity)
    {
        if(capacity < size)
            throw new IllegalArgumentException();
        else
            return new FloatArrayList(Arrays.copyOf(array, capacity), size);
    }

    public Float get(int index)
    {
        return Float.valueOf(getFloat(index));
    }

    public float getFloat(int index)
    {
        ensureIndexInRange(index);
        return array[index];
    }

    public int indexOf(Object element)
    {
        if(!(element instanceof Float))
            return -1;
        float unboxedElement = ((Float)element).floatValue();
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

    public Float set(int index, Float element)
    {
        return Float.valueOf(setFloat(index, element.floatValue()));
    }

    public float setFloat(int index, float element)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        float previousValue = array[index];
        array[index] = element;
        return previousValue;
    }

    public boolean add(Float element)
    {
        addFloat(element.floatValue());
        return true;
    }

    public void add(int index, Float element)
    {
        addFloat(index, element.floatValue());
    }

    public void addFloat(float element)
    {
        ensureIsMutable();
        if(size == array.length)
        {
            int length = (size * 3) / 2 + 1;
            float newArray[] = new float[length];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
        array[size++] = element;
    }

    private void addFloat(int index, float element)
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
            float newArray[] = new float[length];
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
        if(!(collection instanceof FloatArrayList))
            return super.addAll(collection);
        FloatArrayList list = (FloatArrayList)collection;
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

    public Float remove(int index)
    {
        ensureIsMutable();
        ensureIndexInRange(index);
        float value = array[index];
        if(index < size - 1)
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
        modCount++;
        return Float.valueOf(value);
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
        return set(i, (Float)obj);
    }

    public volatile Object remove(int i)
    {
        return remove(i);
    }

    public volatile void add(int i, Object obj)
    {
        add(i, (Float)obj);
    }

    public volatile boolean add(Object obj)
    {
        return add((Float)obj);
    }

    public volatile Internal.ProtobufList mutableCopyWithCapacity(int i)
    {
        return mutableCopyWithCapacity(i);
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    private static final FloatArrayList EMPTY_LIST;
    private float array[];
    private int size;

    static 
    {
        EMPTY_LIST = new FloatArrayList(new float[0], 0);
        EMPTY_LIST.makeImmutable();
    }
}
