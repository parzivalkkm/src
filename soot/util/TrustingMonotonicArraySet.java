// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeterministicHashMap.java

package soot.util;

import java.util.*;

class TrustingMonotonicArraySet extends AbstractSet
{
    private class ArrayIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return nextIndex < numElements;
        }

        public Object next()
            throws NoSuchElementException
        {
            if(nextIndex >= numElements)
                throw new NoSuchElementException();
            else
                return elements[nextIndex++];
        }

        public void remove()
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

        private int nextIndex;
        final TrustingMonotonicArraySet this$0;

        ArrayIterator()
        {
            this$0 = TrustingMonotonicArraySet.this;
            super();
            nextIndex = 0;
        }
    }


    public TrustingMonotonicArraySet()
    {
        maxElements = 8;
        Object newElements[] = (Object[])new Object[8];
        elements = newElements;
        numElements = 0;
    }

    public TrustingMonotonicArraySet(Object elements[])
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

    public void clear()
    {
        numElements = 0;
    }

    public boolean contains(Object obj)
    {
        for(int i = 0; i < numElements; i++)
            if(elements[i].equals(obj))
                return true;

        return false;
    }

    public boolean add(Object e)
    {
        if(numElements == maxElements)
            doubleCapacity();
        elements[numElements++] = e;
        return true;
    }

    public int size()
    {
        return numElements;
    }

    public Iterator iterator()
    {
        return new ArrayIterator();
    }

    private void removeElementAt(int index)
    {
        throw new UnsupportedOperationException();
    }

    private void doubleCapacity()
    {
        int newSize = maxElements * 2;
        Object newElements[] = (Object[])new Object[newSize];
        System.arraycopy(((Object) (elements)), 0, ((Object) (newElements)), 0, numElements);
        elements = newElements;
        maxElements = newSize;
    }

    public Object[] toArray()
    {
        Object array[] = (Object[])new Object[numElements];
        System.arraycopy(((Object) (elements)), 0, ((Object) (array)), 0, numElements);
        return array;
    }

    private static final int DEFAULT_SIZE = 8;
    private int numElements;
    private int maxElements;
    private Object elements[];



}
