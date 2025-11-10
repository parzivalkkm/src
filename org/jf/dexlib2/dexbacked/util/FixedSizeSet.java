// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedSizeSet.java

package org.jf.dexlib2.dexbacked.util;

import java.util.*;

public abstract class FixedSizeSet extends AbstractSet
{

    public FixedSizeSet()
    {
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return index < size();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public Object next()
            {
                if(!hasNext())
                    throw new NoSuchElementException();
                else
                    return readItem(index++);
            }

            int index;
            final FixedSizeSet this$0;

            
            {
                this.this$0 = FixedSizeSet.this;
                super();
                index = 0;
            }
        }
;
    }

    public abstract Object readItem(int i);
}
