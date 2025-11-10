// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIndexedListIterator.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

// Referenced classes of package com.google.common.collect:
//            UnmodifiableListIterator

abstract class AbstractIndexedListIterator extends UnmodifiableListIterator
{

    protected abstract Object get(int i);

    protected AbstractIndexedListIterator(int size)
    {
        this(size, 0);
    }

    protected AbstractIndexedListIterator(int size, int position)
    {
        Preconditions.checkPositionIndex(position, size);
        this.size = size;
        this.position = position;
    }

    public final boolean hasNext()
    {
        return position < size;
    }

    public final Object next()
    {
        if(!hasNext())
            throw new NoSuchElementException();
        else
            return get(position++);
    }

    public final int nextIndex()
    {
        return position;
    }

    public final boolean hasPrevious()
    {
        return position > 0;
    }

    public final Object previous()
    {
        if(!hasPrevious())
            throw new NoSuchElementException();
        else
            return get(--position);
    }

    public final int previousIndex()
    {
        return position - 1;
    }

    private final int size;
    private int position;
}
