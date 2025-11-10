// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformedListIterator.java

package com.google.common.collect;

import java.util.ListIterator;

// Referenced classes of package com.google.common.collect:
//            TransformedIterator, Iterators

abstract class TransformedListIterator extends TransformedIterator
    implements ListIterator
{

    TransformedListIterator(ListIterator backingIterator)
    {
        super(backingIterator);
    }

    private ListIterator backingIterator()
    {
        return Iterators.cast(backingIterator);
    }

    public final boolean hasPrevious()
    {
        return backingIterator().hasPrevious();
    }

    public final Object previous()
    {
        return transform(backingIterator().previous());
    }

    public final int nextIndex()
    {
        return backingIterator().nextIndex();
    }

    public final int previousIndex()
    {
        return backingIterator().previousIndex();
    }

    public void set(Object element)
    {
        throw new UnsupportedOperationException();
    }

    public void add(Object element)
    {
        throw new UnsupportedOperationException();
    }
}
