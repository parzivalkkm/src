// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultiset.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Multiset, Multisets

abstract class AbstractMultiset extends AbstractCollection
    implements Multiset
{
    class EntrySet extends Multisets.EntrySet
    {

        Multiset multiset()
        {
            return AbstractMultiset.this;
        }

        public Iterator iterator()
        {
            return entryIterator();
        }

        public int size()
        {
            return distinctElements();
        }

        final AbstractMultiset this$0;

        EntrySet()
        {
            this.this$0 = AbstractMultiset.this;
            super();
        }
    }

    class ElementSet extends Multisets.ElementSet
    {

        Multiset multiset()
        {
            return AbstractMultiset.this;
        }

        public Iterator iterator()
        {
            return elementIterator();
        }

        final AbstractMultiset this$0;

        ElementSet()
        {
            this.this$0 = AbstractMultiset.this;
            super();
        }
    }


    AbstractMultiset()
    {
    }

    public boolean isEmpty()
    {
        return entrySet().isEmpty();
    }

    public boolean contains(Object element)
    {
        return count(element) > 0;
    }

    public final boolean add(Object element)
    {
        add(element, 1);
        return true;
    }

    public int add(Object element, int occurrences)
    {
        throw new UnsupportedOperationException();
    }

    public final boolean remove(Object element)
    {
        return remove(element, 1) > 0;
    }

    public int remove(Object element, int occurrences)
    {
        throw new UnsupportedOperationException();
    }

    public int setCount(Object element, int count)
    {
        return Multisets.setCountImpl(this, element, count);
    }

    public boolean setCount(Object element, int oldCount, int newCount)
    {
        return Multisets.setCountImpl(this, element, oldCount, newCount);
    }

    public final boolean addAll(Collection elementsToAdd)
    {
        return Multisets.addAllImpl(this, elementsToAdd);
    }

    public final boolean removeAll(Collection elementsToRemove)
    {
        return Multisets.removeAllImpl(this, elementsToRemove);
    }

    public final boolean retainAll(Collection elementsToRetain)
    {
        return Multisets.retainAllImpl(this, elementsToRetain);
    }

    public abstract void clear();

    public Set elementSet()
    {
        Set result = elementSet;
        if(result == null)
            elementSet = result = createElementSet();
        return result;
    }

    Set createElementSet()
    {
        return new ElementSet();
    }

    abstract Iterator elementIterator();

    public Set entrySet()
    {
        Set result = entrySet;
        if(result == null)
            entrySet = result = createEntrySet();
        return result;
    }

    Set createEntrySet()
    {
        return new EntrySet();
    }

    abstract Iterator entryIterator();

    abstract int distinctElements();

    public final boolean equals(Object object)
    {
        return Multisets.equalsImpl(this, object);
    }

    public final int hashCode()
    {
        return entrySet().hashCode();
    }

    public final String toString()
    {
        return entrySet().toString();
    }

    private transient Set elementSet;
    private transient Set entrySet;
}
