// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableConverter.java

package org.jf.util;

import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package org.jf.util:
//            ArraySortedSet

public abstract class ImmutableConverter
{

    public ImmutableConverter()
    {
    }

    protected abstract boolean isImmutable(Object obj);

    protected abstract Object makeImmutable(Object obj);

    public ImmutableList toList(Iterable iterable)
    {
        boolean needsCopy;
label0:
        {
            if(iterable == null)
                return ImmutableList.of();
            needsCopy = false;
            if(iterable instanceof ImmutableList)
            {
                Iterator iterator = iterable.iterator();
                Object element;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    element = iterator.next();
                } while(isImmutable(element));
                needsCopy = true;
            } else
            {
                needsCopy = true;
            }
        }
        if(!needsCopy)
        {
            return (ImmutableList)iterable;
        } else
        {
            final Iterator iter = iterable.iterator();
            return ImmutableList.copyOf(new Iterator() {

                public boolean hasNext()
                {
                    return iter.hasNext();
                }

                public Object next()
                {
                    return makeImmutable(iter.next());
                }

                public void remove()
                {
                    iter.remove();
                }

                final Iterator val$iter;
                final ImmutableConverter this$0;

            
            {
                this.this$0 = ImmutableConverter.this;
                iter = iterator;
                super();
            }
            }
);
        }
    }

    public ImmutableSet toSet(Iterable iterable)
    {
        boolean needsCopy;
label0:
        {
            if(iterable == null)
                return ImmutableSet.of();
            needsCopy = false;
            if(iterable instanceof ImmutableSet)
            {
                Iterator iterator = iterable.iterator();
                Object element;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    element = iterator.next();
                } while(isImmutable(element));
                needsCopy = true;
            } else
            {
                needsCopy = true;
            }
        }
        if(!needsCopy)
        {
            return (ImmutableSet)iterable;
        } else
        {
            final Iterator iter = iterable.iterator();
            return ImmutableSet.copyOf(new Iterator() {

                public boolean hasNext()
                {
                    return iter.hasNext();
                }

                public Object next()
                {
                    return makeImmutable(iter.next());
                }

                public void remove()
                {
                    iter.remove();
                }

                final Iterator val$iter;
                final ImmutableConverter this$0;

            
            {
                this.this$0 = ImmutableConverter.this;
                iter = iterator;
                super();
            }
            }
);
        }
    }

    public ImmutableSortedSet toSortedSet(Comparator comparator, Iterable iterable)
    {
        boolean needsCopy;
label0:
        {
            if(iterable == null)
                return ImmutableSortedSet.of();
            needsCopy = false;
            if((iterable instanceof ImmutableSortedSet) && ((ImmutableSortedSet)iterable).comparator().equals(comparator))
            {
                Iterator iterator = iterable.iterator();
                Object element;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    element = iterator.next();
                } while(isImmutable(element));
                needsCopy = true;
            } else
            {
                needsCopy = true;
            }
        }
        if(!needsCopy)
        {
            return (ImmutableSortedSet)iterable;
        } else
        {
            final Iterator iter = iterable.iterator();
            return ImmutableSortedSet.copyOf(comparator, new Iterator() {

                public boolean hasNext()
                {
                    return iter.hasNext();
                }

                public Object next()
                {
                    return makeImmutable(iter.next());
                }

                public void remove()
                {
                    iter.remove();
                }

                final Iterator val$iter;
                final ImmutableConverter this$0;

            
            {
                this.this$0 = ImmutableConverter.this;
                iter = iterator;
                super();
            }
            }
);
        }
    }

    public SortedSet toSortedSet(Comparator comparator, SortedSet sortedSet)
    {
        if(sortedSet == null || sortedSet.size() == 0)
            return ImmutableSortedSet.of();
        Object newItems[] = new Object[sortedSet.size()];
        int index = 0;
        for(Iterator iterator = sortedSet.iterator(); iterator.hasNext();)
        {
            Object item = iterator.next();
            newItems[index++] = makeImmutable(item);
        }

        return ArraySortedSet.of(comparator, newItems);
    }
}
