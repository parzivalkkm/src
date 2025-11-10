// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayUtils.java

package org.yaml.snakeyaml.util;

import java.util.*;

public class ArrayUtils
{
    private static class CompositeUnmodifiableArrayList extends AbstractList
    {

        public Object get(int index)
        {
            Object element;
            if(index < array1.length)
                element = array1[index];
            else
            if(index - array1.length < array2.length)
                element = array2[index - array1.length];
            else
                throw new IndexOutOfBoundsException((new StringBuilder()).append("Index: ").append(index).append(", Size: ").append(size()).toString());
            return element;
        }

        public int size()
        {
            return array1.length + array2.length;
        }

        private final Object array1[];
        private final Object array2[];

        CompositeUnmodifiableArrayList(Object array1[], Object array2[])
        {
            this.array1 = array1;
            this.array2 = array2;
        }
    }

    private static class UnmodifiableArrayList extends AbstractList
    {

        public Object get(int index)
        {
            if(index >= array.length)
                throw new IndexOutOfBoundsException((new StringBuilder()).append("Index: ").append(index).append(", Size: ").append(size()).toString());
            else
                return array[index];
        }

        public int size()
        {
            return array.length;
        }

        private final Object array[];

        UnmodifiableArrayList(Object array[])
        {
            this.array = array;
        }
    }


    private ArrayUtils()
    {
    }

    public static List toUnmodifiableList(Object elements[])
    {
        return ((List) (elements.length != 0 ? new UnmodifiableArrayList(elements) : Collections.emptyList()));
    }

    public static List toUnmodifiableCompositeList(Object array1[], Object array2[])
    {
        List result;
        if(array1.length == 0)
            result = toUnmodifiableList(array2);
        else
        if(array2.length == 0)
            result = toUnmodifiableList(array1);
        else
            result = new CompositeUnmodifiableArrayList(array1, array2);
        return result;
    }
}
