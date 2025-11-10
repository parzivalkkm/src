// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingMultiset.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingCollection, Multiset, Iterators, Multisets

public abstract class ForwardingMultiset extends ForwardingCollection
    implements Multiset
{
    protected class StandardElementSet extends Multisets.ElementSet
    {

        Multiset multiset()
        {
            return ForwardingMultiset.this;
        }

        public Iterator iterator()
        {
            return Multisets.elementIterator(multiset().entrySet().iterator());
        }

        final ForwardingMultiset this$0;

        public StandardElementSet()
        {
            this.this$0 = ForwardingMultiset.this;
            super();
        }
    }


    protected ForwardingMultiset()
    {
    }

    protected abstract Multiset _mthdelegate();

    public int count(Object element)
    {
        return _mthdelegate().count(element);
    }

    public int add(Object element, int occurrences)
    {
        return _mthdelegate().add(element, occurrences);
    }

    public int remove(Object element, int occurrences)
    {
        return _mthdelegate().remove(element, occurrences);
    }

    public Set elementSet()
    {
        return _mthdelegate().elementSet();
    }

    public Set entrySet()
    {
        return _mthdelegate().entrySet();
    }

    public boolean equals(Object object)
    {
        return object == this || _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    public int setCount(Object element, int count)
    {
        return _mthdelegate().setCount(element, count);
    }

    public boolean setCount(Object element, int oldCount, int newCount)
    {
        return _mthdelegate().setCount(element, oldCount, newCount);
    }

    protected boolean standardContains(Object object)
    {
        return count(object) > 0;
    }

    protected void standardClear()
    {
        Iterators.clear(entrySet().iterator());
    }

    protected int standardCount(Object object)
    {
        for(Iterator iterator = entrySet().iterator(); iterator.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)iterator.next();
            if(Objects.equal(entry.getElement(), object))
                return entry.getCount();
        }

        return 0;
    }

    protected boolean standardAdd(Object element)
    {
        add(element, 1);
        return true;
    }

    protected boolean standardAddAll(Collection elementsToAdd)
    {
        return Multisets.addAllImpl(this, elementsToAdd);
    }

    protected boolean standardRemove(Object element)
    {
        return remove(element, 1) > 0;
    }

    protected boolean standardRemoveAll(Collection elementsToRemove)
    {
        return Multisets.removeAllImpl(this, elementsToRemove);
    }

    protected boolean standardRetainAll(Collection elementsToRetain)
    {
        return Multisets.retainAllImpl(this, elementsToRetain);
    }

    protected int standardSetCount(Object element, int count)
    {
        return Multisets.setCountImpl(this, element, count);
    }

    protected boolean standardSetCount(Object element, int oldCount, int newCount)
    {
        return Multisets.setCountImpl(this, element, oldCount, newCount);
    }

    protected Iterator standardIterator()
    {
        return Multisets.iteratorImpl(this);
    }

    protected int standardSize()
    {
        return Multisets.linearTimeSizeImpl(this);
    }

    protected boolean standardEquals(Object object)
    {
        return Multisets.equalsImpl(this, object);
    }

    protected int standardHashCode()
    {
        return entrySet().hashCode();
    }

    protected String standardToString()
    {
        return entrySet().toString();
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
