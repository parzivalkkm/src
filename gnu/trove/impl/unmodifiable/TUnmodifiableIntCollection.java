// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableIntCollection.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TIntCollection;
import gnu.trove.iterator.TIntIterator;
import gnu.trove.procedure.TIntProcedure;
import java.io.Serializable;
import java.util.Collection;

public class TUnmodifiableIntCollection
    implements TIntCollection, Serializable
{

    public TUnmodifiableIntCollection(TIntCollection c)
    {
        if(c == null)
        {
            throw new NullPointerException();
        } else
        {
            this.c = c;
            return;
        }
    }

    public int size()
    {
        return c.size();
    }

    public boolean isEmpty()
    {
        return c.isEmpty();
    }

    public boolean contains(int o)
    {
        return c.contains(o);
    }

    public int[] toArray()
    {
        return c.toArray();
    }

    public int[] toArray(int a[])
    {
        return c.toArray(a);
    }

    public String toString()
    {
        return c.toString();
    }

    public int getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TIntProcedure procedure)
    {
        return c.forEach(procedure);
    }

    public TIntIterator iterator()
    {
        return new TIntIterator() {

            public boolean hasNext()
            {
                return i.hasNext();
            }

            public int next()
            {
                return i.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TIntIterator i;
            final TUnmodifiableIntCollection this$0;

            
            {
                this$0 = TUnmodifiableIntCollection.this;
                super();
                i = c.iterator();
            }
        }
;
    }

    public boolean add(int e)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(int o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(TIntCollection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(int array[])
    {
        return c.containsAll(array);
    }

    public boolean addAll(TIntCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(int array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(TIntCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(int array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(TIntCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(int array[])
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0x19420080cb5ef71eL;
    final TIntCollection c;
}
