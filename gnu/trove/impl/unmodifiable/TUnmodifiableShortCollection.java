// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableShortCollection.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TShortCollection;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.procedure.TShortProcedure;
import java.io.Serializable;
import java.util.Collection;

public class TUnmodifiableShortCollection
    implements TShortCollection, Serializable
{

    public TUnmodifiableShortCollection(TShortCollection c)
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

    public boolean contains(short o)
    {
        return c.contains(o);
    }

    public short[] toArray()
    {
        return c.toArray();
    }

    public short[] toArray(short a[])
    {
        return c.toArray(a);
    }

    public String toString()
    {
        return c.toString();
    }

    public short getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TShortProcedure procedure)
    {
        return c.forEach(procedure);
    }

    public TShortIterator iterator()
    {
        return new TShortIterator() {

            public boolean hasNext()
            {
                return i.hasNext();
            }

            public short next()
            {
                return i.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TShortIterator i;
            final TUnmodifiableShortCollection this$0;

            
            {
                this$0 = TUnmodifiableShortCollection.this;
                super();
                i = c.iterator();
            }
        }
;
    }

    public boolean add(short e)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(short o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(TShortCollection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(short array[])
    {
        return c.containsAll(array);
    }

    public boolean addAll(TShortCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(short array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(TShortCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(short array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(TShortCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(short array[])
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0x19420080cb5ef71eL;
    final TShortCollection c;
}
