// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcatenatedIterator.java

package polyglot.util;

import java.util.*;

public final class ConcatenatedIterator
    implements Iterator
{

    public ConcatenatedIterator(Iterator iter1, Iterator iter2)
    {
        this(new Iterator[] {
            iter1, iter2
        });
    }

    public ConcatenatedIterator(Iterator iters[])
    {
        backing_iterators = (Iterator[])iters.clone();
        findNextItem();
    }

    public ConcatenatedIterator(Collection iters)
    {
        backing_iterators = (Iterator[])iters.toArray(new Iterator[0]);
        findNextItem();
    }

    public Object next()
    {
        Object res = next_item;
        if(res == null)
        {
            throw new NoSuchElementException();
        } else
        {
            findNextItem();
            return res;
        }
    }

    public boolean hasNext()
    {
        return next_item != null;
    }

    public void remove()
    {
        throw new UnsupportedOperationException("ConcatenatedIterator.remove");
    }

    private void findNextItem()
    {
        for(; index < backing_iterators.length; index++)
        {
            Iterator it = backing_iterators[index];
            if(it.hasNext())
            {
                next_item = it.next();
                return;
            }
        }

        next_item = null;
    }

    Object next_item;
    Iterator backing_iterators[];
    int index;
}
