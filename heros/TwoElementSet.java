// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TwoElementSet.java

package heros;

import java.util.*;

public class TwoElementSet extends AbstractSet
{

    public TwoElementSet(Object first, Object second)
    {
        this.first = first;
        this.second = second;
    }

    public static TwoElementSet twoElementSet(Object first, Object second)
    {
        return new TwoElementSet(first, second);
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return elementsRead < 2;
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

            int elementsRead;
            final TwoElementSet this$0;

            
            {
                this.this$0 = TwoElementSet.this;
                super();
                elementsRead = 0;
            }
        }
;
    }

    public int size()
    {
        return 2;
    }

    protected final Object first;
    protected final Object second;
}
