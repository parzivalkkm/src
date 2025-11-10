// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySortedSet.java

package org.jf.util;

import com.google.common.collect.Iterators;
import java.util.*;

public class ArraySortedSet
    implements SortedSet
{

    private ArraySortedSet(Comparator comparator, Object arr[])
    {
        this.comparator = comparator;
        this.arr = arr;
    }

    public static ArraySortedSet of(Comparator comparator, Object arr[])
    {
        return new ArraySortedSet(comparator, arr);
    }

    public int size()
    {
        return arr.length;
    }

    public boolean isEmpty()
    {
        return arr.length > 0;
    }

    public boolean contains(Object o)
    {
        return Arrays.binarySearch(arr, o, comparator) >= 0;
    }

    public Iterator iterator()
    {
        return Iterators.forArray(arr);
    }

    public Object[] toArray()
    {
        return (Object[])((Object []) (arr)).clone();
    }

    public Object[] toArray(Object a[])
    {
        if(a.length <= arr.length)
        {
            System.arraycopy(((Object) (arr)), 0, ((Object) (a)), 0, arr.length);
            return a;
        } else
        {
            return Arrays.copyOf(arr, arr.length);
        }
    }

    public boolean add(Object t)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection c)
    {
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            if(!contains(o))
                return false;
        }

        return true;
    }

    public boolean addAll(Collection c)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection c)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection c)
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    public Comparator comparator()
    {
        return comparator;
    }

    public SortedSet subSet(Object fromElement, Object toElement)
    {
        throw new UnsupportedOperationException();
    }

    public SortedSet headSet(Object toElement)
    {
        throw new UnsupportedOperationException();
    }

    public SortedSet tailSet(Object fromElement)
    {
        throw new UnsupportedOperationException();
    }

    public Object first()
    {
        if(arr.length == 0)
            throw new NoSuchElementException();
        else
            return arr[0];
    }

    public Object last()
    {
        if(arr.length == 0)
            throw new NoSuchElementException();
        else
            return arr[arr.length - 1];
    }

    public int hashCode()
    {
        int result = 0;
        Object aobj[] = arr;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object o = aobj[j];
            result += o.hashCode();
        }

        return result;
    }

    public boolean equals(Object o)
    {
        if(o == null)
            return false;
        if(o instanceof SortedSet)
        {
            SortedSet other = (SortedSet)o;
            if(arr.length != other.size())
                return false;
            else
                return Iterators.elementsEqual(iterator(), other.iterator());
        }
        if(o instanceof Set)
        {
            Set other = (Set)o;
            if(arr.length != other.size())
                return false;
            else
                return containsAll(other);
        } else
        {
            return false;
        }
    }

    private final Comparator comparator;
    private final Object arr[];
}
