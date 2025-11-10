// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastStack.java

package org.jfree.util;

import java.io.Serializable;
import java.util.Arrays;
import java.util.EmptyStackException;

public final class FastStack
    implements Serializable, Cloneable
{

    public FastStack()
    {
        initialSize = 10;
    }

    public FastStack(int size)
    {
        initialSize = Math.max(1, size);
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public int size()
    {
        return size;
    }

    public void push(Object o)
    {
        if(contents == null)
        {
            contents = new Object[initialSize];
            contents[0] = o;
            size = 1;
            return;
        }
        int oldSize = size;
        size++;
        if(contents.length == size)
        {
            Object newContents[] = new Object[size + initialSize];
            System.arraycopy(((Object) (contents)), 0, ((Object) (newContents)), 0, size);
            contents = newContents;
        }
        contents[oldSize] = o;
    }

    public Object peek()
    {
        if(size == 0)
            throw new EmptyStackException();
        else
            return contents[size - 1];
    }

    public Object pop()
    {
        if(size == 0)
        {
            throw new EmptyStackException();
        } else
        {
            size--;
            Object retval = contents[size];
            contents[size] = null;
            return retval;
        }
    }

    public Object clone()
    {
        FastStack stack;
        stack = (FastStack)super.clone();
        if(contents != null)
            stack.contents = (Object[])(Object[])contents.clone();
        return stack;
        CloneNotSupportedException cne;
        cne;
        throw new IllegalStateException("Clone not supported? Why?");
    }

    public void clear()
    {
        size = 0;
        if(contents != null)
            Arrays.fill(contents, null);
    }

    public Object get(int index)
    {
        if(index >= size)
            throw new IndexOutOfBoundsException();
        else
            return contents[index];
    }

    private Object contents[];
    private int size;
    private int initialSize;
}
