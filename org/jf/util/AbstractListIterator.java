// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractListIterator.java

package org.jf.util;

import java.util.ListIterator;

public abstract class AbstractListIterator
    implements ListIterator
{

    public AbstractListIterator()
    {
    }

    public boolean hasNext()
    {
        throw new UnsupportedOperationException();
    }

    public Object next()
    {
        throw new UnsupportedOperationException();
    }

    public boolean hasPrevious()
    {
        throw new UnsupportedOperationException();
    }

    public Object previous()
    {
        throw new UnsupportedOperationException();
    }

    public int nextIndex()
    {
        throw new UnsupportedOperationException();
    }

    public int previousIndex()
    {
        throw new UnsupportedOperationException();
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void set(Object t)
    {
        throw new UnsupportedOperationException();
    }

    public void add(Object t)
    {
        throw new UnsupportedOperationException();
    }
}
