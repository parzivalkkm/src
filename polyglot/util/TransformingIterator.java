// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformingIterator.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            Transformation

public final class TransformingIterator
    implements Iterator
{

    public TransformingIterator(Iterator iter, Transformation trans)
    {
        this(new Iterator[] {
            iter
        }, trans);
    }

    public TransformingIterator(Collection iters, Transformation trans)
    {
        index = 0;
        backing_iterators = (Iterator[])iters.toArray(new Iterator[0]);
        transformation = trans;
        if(backing_iterators.length > 0)
            current_iter = backing_iterators[0];
        findNextItem();
    }

    public TransformingIterator(Iterator iters[], Transformation trans)
    {
        index = 0;
        backing_iterators = (Iterator[])iters.clone();
        transformation = trans;
        if(iters.length > 0)
            current_iter = iters[0];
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
        throw new UnsupportedOperationException("TransformingIterator.remove");
    }

    private void findNextItem()
    {
        do
        {
            if(current_iter == null)
                break;
            while(current_iter.hasNext()) 
            {
                Object o = current_iter.next();
                Object res = transformation.transform(o);
                if(res != Transformation.NOTHING)
                {
                    next_item = res;
                    return;
                }
            }
            index++;
            if(index < backing_iterators.length)
                current_iter = backing_iterators[index];
            else
                current_iter = null;
        } while(true);
        next_item = null;
    }

    Object next_item;
    Iterator current_iter;
    int index;
    Iterator backing_iterators[];
    Transformation transformation;
}
