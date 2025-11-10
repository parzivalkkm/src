// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableMultiset.java

package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultiset, ObjectCountHashMap, ImmutableSet, Multiset, 
//            IndexedImmutableSet

class RegularImmutableMultiset extends ImmutableMultiset
{
    private static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            ImmutableMultiset.Builder builder = new ImmutableMultiset.Builder(elements.length);
            for(int i = 0; i < elements.length; i++)
                builder.addCopies(elements[i], counts[i]);

            return builder.build();
        }

        final Object elements[];
        final int counts[];
        private static final long serialVersionUID = 0L;

        SerializedForm(Multiset multiset)
        {
            int distinct = multiset.entrySet().size();
            elements = new Object[distinct];
            counts = new int[distinct];
            int i = 0;
            for(Iterator iterator = multiset.entrySet().iterator(); iterator.hasNext();)
            {
                Multiset.Entry entry = (Multiset.Entry)iterator.next();
                elements[i] = entry.getElement();
                counts[i] = entry.getCount();
                i++;
            }

        }
    }

    private final class ElementSet extends IndexedImmutableSet
    {

        Object get(int index)
        {
            return contents.getKey(index);
        }

        public boolean contains(Object object)
        {
            return RegularImmutableMultiset.this.contains(object);
        }

        boolean isPartialView()
        {
            return true;
        }

        public int size()
        {
            return contents.size();
        }

        final RegularImmutableMultiset this$0;

        private ElementSet()
        {
            this$0 = RegularImmutableMultiset.this;
            super();
        }

    }


    RegularImmutableMultiset(ObjectCountHashMap contents)
    {
        this.contents = contents;
        long size = 0L;
        for(int i = 0; i < contents.size(); i++)
            size += contents.getValue(i);

        this.size = Ints.saturatedCast(size);
    }

    boolean isPartialView()
    {
        return false;
    }

    public int count(Object element)
    {
        return contents.get(element);
    }

    public int size()
    {
        return size;
    }

    public ImmutableSet elementSet()
    {
        ImmutableSet result = elementSet;
        return result != null ? result : (elementSet = new ElementSet());
    }

    Multiset.Entry getEntry(int index)
    {
        return contents.getEntry(index);
    }

    Object writeReplace()
    {
        return new SerializedForm(this);
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    static final RegularImmutableMultiset EMPTY = new RegularImmutableMultiset(ObjectCountHashMap.create());
    final transient ObjectCountHashMap contents;
    private final transient int size;
    private transient ImmutableSet elementSet;

}
