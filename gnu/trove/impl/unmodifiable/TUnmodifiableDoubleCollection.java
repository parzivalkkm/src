// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableDoubleCollection.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TDoubleCollection;
import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.procedure.TDoubleProcedure;
import java.io.Serializable;
import java.util.Collection;

public class TUnmodifiableDoubleCollection
    implements TDoubleCollection, Serializable
{

    public TUnmodifiableDoubleCollection(TDoubleCollection c)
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

    public boolean contains(double o)
    {
        return c.contains(o);
    }

    public double[] toArray()
    {
        return c.toArray();
    }

    public double[] toArray(double a[])
    {
        return c.toArray(a);
    }

    public String toString()
    {
        return c.toString();
    }

    public double getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TDoubleProcedure procedure)
    {
        return c.forEach(procedure);
    }

    public TDoubleIterator iterator()
    {
        return new TDoubleIterator() {

            public boolean hasNext()
            {
                return i.hasNext();
            }

            public double next()
            {
                return i.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TDoubleIterator i;
            final TUnmodifiableDoubleCollection this$0;

            
            {
                this$0 = TUnmodifiableDoubleCollection.this;
                super();
                i = c.iterator();
            }
        }
;
    }

    public boolean add(double e)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(double o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(TDoubleCollection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(double array[])
    {
        return c.containsAll(array);
    }

    public boolean addAll(TDoubleCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(double array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(TDoubleCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(double array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(TDoubleCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(double array[])
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0x19420080cb5ef71eL;
    final TDoubleCollection c;
}
