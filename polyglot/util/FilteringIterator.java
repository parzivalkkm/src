// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteringIterator.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            Predicate

public final class FilteringIterator
    implements Iterator
{

    public FilteringIterator(Collection coll, Predicate pred)
    {
        this(coll.iterator(), pred);
    }

    public FilteringIterator(Iterator iter, Predicate pred)
    {
        backing_iterator = iter;
        predicate = pred;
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
        throw new UnsupportedOperationException("FilteringIterator.remove");
    }

    private void findNextItem()
    {
        while(backing_iterator.hasNext()) 
        {
            Object o = backing_iterator.next();
            if(predicate.isTrue(o))
            {
                next_item = o;
                return;
            }
        }
        next_item = null;
    }

    Object next_item;
    Iterator backing_iterator;
    Predicate predicate;
}
