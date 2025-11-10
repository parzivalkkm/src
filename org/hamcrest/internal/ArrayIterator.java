// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayIterator.java

package org.hamcrest.internal;

import java.lang.reflect.Array;
import java.util.Iterator;

public class ArrayIterator
    implements Iterator
{

    public ArrayIterator(Object array)
    {
        currentIndex = 0;
        if(!array.getClass().isArray())
        {
            throw new IllegalArgumentException("not an array");
        } else
        {
            this.array = array;
            return;
        }
    }

    public boolean hasNext()
    {
        return currentIndex < Array.getLength(array);
    }

    public Object next()
    {
        return Array.get(array, currentIndex++);
    }

    public void remove()
    {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }

    private final Object array;
    private int currentIndex;
}
