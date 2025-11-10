// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableLongCollection.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TLongCollection;
import gnu.trove.iterator.TLongIterator;
import gnu.trove.procedure.TLongProcedure;
import java.io.Serializable;
import java.util.Collection;

public class TUnmodifiableLongCollection
    implements TLongCollection, Serializable
{

    public TUnmodifiableLongCollection(TLongCollection c)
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

    public boolean contains(long o)
    {
        return c.contains(o);
    }

    public long[] toArray()
    {
        return c.toArray();
    }

    public long[] toArray(long a[])
    {
        return c.toArray(a);
    }

    public String toString()
    {
        return c.toString();
    }

    public long getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TLongProcedure procedure)
    {
        return c.forEach(procedure);
    }

    public TLongIterator iterator()
    {
        return new TLongIterator() {

            public boolean hasNext()
            {
                return i.hasNext();
            }

            public long next()
            {
                return i.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TLongIterator i;
            final TUnmodifiableLongCollection this$0;

            
            {
                this$0 = TUnmodifiableLongCollection.this;
                super();
                i = c.iterator();
            }
        }
;
    }

    public boolean add(long e)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(long o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(TLongCollection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(long array[])
    {
        return c.containsAll(array);
    }

    public boolean addAll(TLongCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(long array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(TLongCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(long array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(TLongCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(long array[])
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0x19420080cb5ef71eL;
    final TLongCollection c;
}
