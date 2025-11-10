// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySet.java

package soot.util;

import java.util.*;

public class ArraySet extends AbstractSet
{
    private class ArrayIterator
        implements Iterator
    {

        public final boolean hasNext()
        {
            return nextIndex < numElements;
        }

        public final Object next()
            throws NoSuchElementException
        {
            if(nextIndex >= numElements)
                throw new NoSuchElementException();
            else
                return elements[nextIndex++];
        }

        public final void remove()
            throws NoSuchElementException
        {
            if(nextIndex == 0)
            {
                throw new NoSuchElementException();
            } else
            {
                removeElementAt(nextIndex - 1);
                nextIndex = nextIndex - 1;
                return;
            }
        }

        int nextIndex;
        final ArraySet this$0;

        ArrayIterator()
        {
            this$0 = ArraySet.this;
            super();
            nextIndex = 0;
        }
    }


    public ArraySet(int size)
    {
        maxElements = size;
        Object newElements[] = (Object[])new Object[size];
        elements = newElements;
        numElements = 0;
    }

    public ArraySet()
    {
        this(8);
    }

    public ArraySet(Object elements[])
    {
        this();
        Object aobj[] = elements;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object element = aobj[j];
            add(element);
        }

    }

    public final void clear()
    {
        numElements = 0;
    }

    public final boolean contains(Object obj)
    {
        for(int i = 0; i < numElements; i++)
            if(elements[i].equals(obj))
                return true;

        return false;
    }

    public final boolean addElement(Object e)
    {
        if(e == null)
            throw new RuntimeException("oops");
        if(numElements == maxElements)
            doubleCapacity();
        elements[numElements++] = e;
        return true;
    }

    public final boolean add(Object e)
    {
        if(e == null)
            throw new RuntimeException("oops");
        if(contains(e))
            return false;
        if(numElements == maxElements)
            doubleCapacity();
        elements[numElements++] = e;
        return true;
    }

    public final boolean addAll(Collection s)
    {
        if(s instanceof ArraySet)
        {
            boolean ret = false;
            ArraySet as = (ArraySet)s;
            Object aobj[] = as.elements;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object elem = aobj[j];
                ret |= add(elem);
            }

            return ret;
        } else
        {
            return super.addAll(s);
        }
    }

    public final int size()
    {
        return numElements;
    }

    public final Iterator iterator()
    {
        return new ArrayIterator();
    }

    private void removeElementAt(int index)
    {
        if(index == numElements - 1)
        {
            numElements--;
            return;
        } else
        {
            System.arraycopy(((Object) (elements)), index + 1, ((Object) (elements)), index, numElements - (index + 1));
            numElements--;
            return;
        }
    }

    private void doubleCapacity()
    {
        int newSize = maxElements * 2 + 1;
        Object newElements[] = (Object[])new Object[newSize];
        System.arraycopy(((Object) (elements)), 0, ((Object) (newElements)), 0, numElements);
        elements = newElements;
        maxElements = newSize;
    }

    public final Object[] toArray()
    {
        Object array[] = (Object[])new Object[numElements];
        System.arraycopy(((Object) (elements)), 0, ((Object) (array)), 0, numElements);
        return array;
    }

    public final Object[] toArray(Object array[])
    {
        if(array.length < numElements)
        {
            Object ret[] = (Object[])Arrays.copyOf(elements, numElements, ((Object) (array)).getClass());
            return ret;
        }
        System.arraycopy(((Object) (elements)), 0, ((Object) (array)), 0, numElements);
        if(array.length > numElements)
            array[numElements] = null;
        return array;
    }

    public final Object[] getUnderlyingArray()
    {
        return elements;
    }

    private static final int DEFAULT_SIZE = 8;
    private int numElements;
    private int maxElements;
    private Object elements[];



}
