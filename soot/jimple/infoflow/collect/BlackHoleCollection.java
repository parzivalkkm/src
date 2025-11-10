// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlackHoleCollection.java

package soot.jimple.infoflow.collect;

import java.util.Collection;
import java.util.Iterator;

public class BlackHoleCollection
    implements Collection
{

    public BlackHoleCollection()
    {
    }

    public int size()
    {
        return 0;
    }

    public boolean isEmpty()
    {
        return true;
    }

    public boolean contains(Object o)
    {
        return false;
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return false;
            }

            public Object next()
            {
                return null;
            }

            public void remove()
            {
            }

            final BlackHoleCollection this$0;

            
            {
                this.this$0 = BlackHoleCollection.this;
                super();
            }
        }
;
    }

    public Object[] toArray()
    {
        return new Object[0];
    }

    public Object[] toArray(Object a[])
    {
        return a;
    }

    public boolean add(Object e)
    {
        return true;
    }

    public boolean remove(Object o)
    {
        return false;
    }

    public boolean containsAll(Collection c)
    {
        return false;
    }

    public boolean addAll(Collection c)
    {
        return true;
    }

    public boolean removeAll(Collection c)
    {
        return false;
    }

    public boolean retainAll(Collection c)
    {
        return false;
    }

    public void clear()
    {
    }
}
