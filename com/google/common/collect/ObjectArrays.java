// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectArrays.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Platform

public final class ObjectArrays
{

    private ObjectArrays()
    {
    }

    public static Object[] newArray(Class type, int length)
    {
        return (Object[])(Object[])Array.newInstance(type, length);
    }

    public static Object[] newArray(Object reference[], int length)
    {
        return Platform.newArray(reference, length);
    }

    public static Object[] concat(Object first[], Object second[], Class type)
    {
        Object result[] = newArray(type, first.length + second.length);
        System.arraycopy(((Object) (first)), 0, ((Object) (result)), 0, first.length);
        System.arraycopy(((Object) (second)), 0, ((Object) (result)), first.length, second.length);
        return result;
    }

    public static Object[] concat(Object element, Object array[])
    {
        Object result[] = newArray(array, array.length + 1);
        result[0] = element;
        System.arraycopy(((Object) (array)), 0, ((Object) (result)), 1, array.length);
        return result;
    }

    public static Object[] concat(Object array[], Object element)
    {
        Object result[] = Arrays.copyOf(array, array.length + 1);
        result[array.length] = element;
        return result;
    }

    static Object[] toArrayImpl(Collection c, Object array[])
    {
        int size = c.size();
        if(array.length < size)
            array = newArray(array, size);
        fillArray(c, array);
        if(array.length > size)
            array[size] = null;
        return array;
    }

    static Object[] toArrayImpl(Object src[], int offset, int len, Object dst[])
    {
        Preconditions.checkPositionIndexes(offset, offset + len, src.length);
        if(dst.length < len)
            dst = newArray(dst, len);
        else
        if(dst.length > len)
            dst[len] = null;
        System.arraycopy(((Object) (src)), offset, ((Object) (dst)), 0, len);
        return dst;
    }

    static Object[] toArrayImpl(Collection c)
    {
        return fillArray(c, new Object[c.size()]);
    }

    static Object[] copyAsObjectArray(Object elements[], int offset, int length)
    {
        Preconditions.checkPositionIndexes(offset, offset + length, elements.length);
        if(length == 0)
        {
            return new Object[0];
        } else
        {
            Object result[] = new Object[length];
            System.arraycopy(((Object) (elements)), offset, ((Object) (result)), 0, length);
            return result;
        }
    }

    private static Object[] fillArray(Iterable elements, Object array[])
    {
        int i = 0;
        for(Iterator iterator = elements.iterator(); iterator.hasNext();)
        {
            Object element = iterator.next();
            array[i++] = element;
        }

        return array;
    }

    static void swap(Object array[], int i, int j)
    {
        Object temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    static transient Object[] checkElementsNotNull(Object array[])
    {
        return checkElementsNotNull(array, array.length);
    }

    static Object[] checkElementsNotNull(Object array[], int length)
    {
        for(int i = 0; i < length; i++)
            checkElementNotNull(array[i], i);

        return array;
    }

    static Object checkElementNotNull(Object element, int index)
    {
        if(element == null)
            throw new NullPointerException((new StringBuilder()).append("at index ").append(index).toString());
        else
            return element;
    }
}
