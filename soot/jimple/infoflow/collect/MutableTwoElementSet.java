// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableTwoElementSet.java

package soot.jimple.infoflow.collect;

import java.util.*;

public class MutableTwoElementSet extends AbstractSet
{

    public MutableTwoElementSet()
    {
        first = null;
        second = null;
    }

    public MutableTwoElementSet(Object first, Object second)
    {
        this.first = first;
        this.second = second;
    }

    public boolean add(Object item)
    {
        if(first == null)
        {
            first = item;
            return true;
        }
        if(first != null && first.equals(item))
            return false;
        if(second == null)
        {
            second = item;
            return true;
        }
        if(second != null && second.equals(item))
            return false;
        else
            throw new RuntimeException("Capacity exceeded");
    }

    public static MutableTwoElementSet twoElementSet(Object first, Object second)
    {
        return new MutableTwoElementSet(first, second);
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if(size < 0)
                    size = MutableTwoElementSet.this.size();
                return elementsRead < size;
            }

            public Object next()
            {
                switch(elementsRead)
                {
                case 0: // '\0'
                    elementsRead++;
                    return first;

                case 1: // '\001'
                    elementsRead++;
                    return second;
                }
                throw new NoSuchElementException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            int size;
            int elementsRead;
            final MutableTwoElementSet this$0;

            
            {
                this.this$0 = MutableTwoElementSet.this;
                super();
                size = -1;
                elementsRead = 0;
            }
        }
;
    }

    public int size()
    {
        int size = 0;
        if(first != null)
            size++;
        if(second != null)
            size++;
        return size;
    }

    protected Object first;
    protected Object second;
}
