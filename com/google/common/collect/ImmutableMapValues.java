// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMapValues.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            ImmutableCollection, ImmutableMap, Iterators, ImmutableSet, 
//            UnmodifiableIterator, ImmutableList

final class ImmutableMapValues extends ImmutableCollection
{
    private static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return map.values();
        }

        final ImmutableMap map;
        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableMap map)
        {
            this.map = map;
        }
    }


    ImmutableMapValues(ImmutableMap map)
    {
        this.map = map;
    }

    public int size()
    {
        return map.size();
    }

    public UnmodifiableIterator iterator()
    {
        return new UnmodifiableIterator() {

            public boolean hasNext()
            {
                return entryItr.hasNext();
            }

            public Object next()
            {
                return ((java.util.Map.Entry)entryItr.next()).getValue();
            }

            final UnmodifiableIterator entryItr;
            final ImmutableMapValues this$0;

            
            {
                this.this$0 = ImmutableMapValues.this;
                super();
                entryItr = map.entrySet().iterator();
            }
        }
;
    }

    public boolean contains(Object object)
    {
        return object != null && Iterators.contains(iterator(), object);
    }

    boolean isPartialView()
    {
        return true;
    }

    public ImmutableList asList()
    {
        final ImmutableList entryList = map.entrySet().asList();
        return new ImmutableList() {

            public Object get(int index)
            {
                return ((java.util.Map.Entry)entryList.get(index)).getValue();
            }

            boolean isPartialView()
            {
                return true;
            }

            public int size()
            {
                return entryList.size();
            }

            final ImmutableList val$entryList;
            final ImmutableMapValues this$0;

            
            {
                this.this$0 = ImmutableMapValues.this;
                entryList = immutablelist;
                super();
            }
        }
;
    }

    Object writeReplace()
    {
        return new SerializedForm(map);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final ImmutableMap map;

}
