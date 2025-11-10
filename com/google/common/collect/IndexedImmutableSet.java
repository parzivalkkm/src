// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedImmutableSet.java

package com.google.common.collect;

import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            ImmutableSet, ImmutableList, UnmodifiableIterator

abstract class IndexedImmutableSet extends ImmutableSet
{

    IndexedImmutableSet()
    {
    }

    abstract Object get(int i);

    public UnmodifiableIterator iterator()
    {
        return asList().iterator();
    }

    int copyIntoArray(Object dst[], int offset)
    {
        return asList().copyIntoArray(dst, offset);
    }

    ImmutableList createAsList()
    {
        return new ImmutableList() {

            public Object get(int index)
            {
                return IndexedImmutableSet.this.get(index);
            }

            boolean isPartialView()
            {
                return IndexedImmutableSet.this.isPartialView();
            }

            public int size()
            {
                return IndexedImmutableSet.this.size();
            }

            final IndexedImmutableSet this$0;

            
            {
                this.this$0 = IndexedImmutableSet.this;
                super();
            }
        }
;
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }
}
