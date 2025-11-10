// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformedIterator.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Iterator;

abstract class TransformedIterator
    implements Iterator
{

    TransformedIterator(Iterator backingIterator)
    {
        this.backingIterator = (Iterator)Preconditions.checkNotNull(backingIterator);
    }

    abstract Object transform(Object obj);

    public final boolean hasNext()
    {
        return backingIterator.hasNext();
    }

    public final Object next()
    {
        return transform(backingIterator.next());
    }

    public final void remove()
    {
        backingIterator.remove();
    }

    final Iterator backingIterator;
}
