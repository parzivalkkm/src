// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractForwardSequentialList.java

package org.jf.util;

import java.util.*;

// Referenced classes of package org.jf.util:
//            AbstractListIterator

public abstract class AbstractForwardSequentialList extends AbstractSequentialList
{

    public AbstractForwardSequentialList()
    {
    }

    private Iterator iterator(int index)
    {
        if(index < 0)
            throw new NoSuchElementException();
        Iterator it = iterator();
        for(int i = 0; i < index; i++)
            it.next();

        return it;
    }

    public abstract Iterator iterator();

    public ListIterator listIterator(final int initialIndex)
    {
        final Iterator initialIterator;
        try
        {
            initialIterator = iterator(initialIndex);
        }
        catch(NoSuchElementException ex)
        {
            throw new IndexOutOfBoundsException();
        }
        return new AbstractListIterator() {

            private Iterator getForwardIterator()
            {
                if(forwardIterator == null)
                    try
                    {
                        forwardIterator = iterator(index + 1);
                    }
                    catch(IndexOutOfBoundsException ex)
                    {
                        throw new NoSuchElementException();
                    }
                return forwardIterator;
            }

            public boolean hasNext()
            {
                return getForwardIterator().hasNext();
            }

            public boolean hasPrevious()
            {
                return index >= 0;
            }

            public Object next()
            {
                Object ret = getForwardIterator().next();
                index++;
                return ret;
            }

            public int nextIndex()
            {
                return index + 1;
            }

            public Object previous()
            {
                forwardIterator = null;
                try
                {
                    return iterator(index--).next();
                }
                catch(IndexOutOfBoundsException ex)
                {
                    throw new NoSuchElementException();
                }
            }

            public int previousIndex()
            {
                return index;
            }

            private int index;
            private Iterator forwardIterator;
            final int val$initialIndex;
            final Iterator val$initialIterator;
            final AbstractForwardSequentialList this$0;

            
            {
                this.this$0 = AbstractForwardSequentialList.this;
                initialIndex = i;
                initialIterator = iterator1;
                super();
                index = initialIndex - 1;
                forwardIterator = initialIterator;
            }
        }
;
    }

    public ListIterator listIterator()
    {
        return listIterator(0);
    }

}
