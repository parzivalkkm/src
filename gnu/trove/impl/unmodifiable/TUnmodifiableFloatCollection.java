// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableFloatCollection.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TFloatCollection;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.procedure.TFloatProcedure;
import java.io.Serializable;
import java.util.Collection;

public class TUnmodifiableFloatCollection
    implements TFloatCollection, Serializable
{

    public TUnmodifiableFloatCollection(TFloatCollection c)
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

    public boolean contains(float o)
    {
        return c.contains(o);
    }

    public float[] toArray()
    {
        return c.toArray();
    }

    public float[] toArray(float a[])
    {
        return c.toArray(a);
    }

    public String toString()
    {
        return c.toString();
    }

    public float getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TFloatProcedure procedure)
    {
        return c.forEach(procedure);
    }

    public TFloatIterator iterator()
    {
        return new TFloatIterator() {

            public boolean hasNext()
            {
                return i.hasNext();
            }

            public float next()
            {
                return i.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TFloatIterator i;
            final TUnmodifiableFloatCollection this$0;

            
            {
                this$0 = TUnmodifiableFloatCollection.this;
                super();
                i = c.iterator();
            }
        }
;
    }

    public boolean add(float e)
    {
        throw new UnsupportedOperationException();
    }

    public boolean remove(float o)
    {
        throw new UnsupportedOperationException();
    }

    public boolean containsAll(Collection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(TFloatCollection coll)
    {
        return c.containsAll(coll);
    }

    public boolean containsAll(float array[])
    {
        return c.containsAll(array);
    }

    public boolean addAll(TFloatCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(float array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(TFloatCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(float array[])
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(TFloatCollection coll)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(float array[])
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0x19420080cb5ef71eL;
    final TFloatCollection c;
}
