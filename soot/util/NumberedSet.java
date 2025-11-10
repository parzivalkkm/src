// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberedSet.java

package soot.util;

import java.util.Iterator;

// Referenced classes of package soot.util:
//            Numberable, BitVector, IterableNumberer, BitSetIterator

public final class NumberedSet
{
    private class NumberedSetIterator
        implements Iterator
    {

        protected final void seekNext()
        {
            Numberable temp[] = array;
            try
            {
                while(temp[cur] == null) 
                    cur++;
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                cur = -1;
            }
        }

        public final boolean hasNext()
        {
            return cur != -1;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public final Numberable next()
        {
            Numberable ret = array[cur];
            cur++;
            seekNext();
            return ret;
        }

        public volatile Object next()
        {
            return next();
        }

        private int cur;
        final NumberedSet this$0;

        NumberedSetIterator()
        {
            this$0 = NumberedSet.this;
            super();
            cur = 0;
            seekNext();
        }
    }

    private class BitSetIterator
        implements Iterator
    {

        public final boolean hasNext()
        {
            return iter.hasNext();
        }

        public final Numberable next()
        {
            return (Numberable)universe.get(iter.next());
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final soot.util.BitSetIterator iter;
        final NumberedSet this$0;

        BitSetIterator()
        {
            this$0 = NumberedSet.this;
            super();
            iter = bits.iterator();
        }
    }


    public NumberedSet(IterableNumberer universe)
    {
        array = new Numberable[8];
        size = 0;
        this.universe = universe;
    }

    public boolean add(Numberable o)
    {
        if(array != null)
        {
            int pos = findPosition(o);
            if(array[pos] == o)
                return false;
            size++;
            if(size * 3 > array.length * 2)
            {
                doubleSize();
                if(array != null)
                {
                    pos = findPosition(o);
                } else
                {
                    int number = o.getNumber();
                    if(number == 0)
                        throw new RuntimeException("unnumbered");
                    else
                        return bits.set(number);
                }
            }
            array[pos] = o;
            return true;
        }
        int number = o.getNumber();
        if(number == 0)
            throw new RuntimeException("unnumbered");
        if(bits.set(number))
        {
            size++;
            return true;
        } else
        {
            return false;
        }
    }

    public boolean contains(Numberable o)
    {
        if(array != null)
            return array[findPosition(o)] != null;
        int number = o.getNumber();
        if(number == 0)
            throw new RuntimeException("unnumbered");
        else
            return bits.get(number);
    }

    private int findPosition(Numberable o)
    {
        int number = o.getNumber();
        if(number == 0)
            throw new RuntimeException("unnumbered");
        number &= array.length - 1;
        do
        {
            Numberable temp = array[number];
            if(temp == o || temp == null)
                return number;
            number = number + 1 & array.length - 1;
        } while(true);
    }

    private void doubleSize()
    {
        int uniSize = universe.size();
        if(array.length * 128 > uniSize)
        {
            bits = new BitVector(uniSize);
            Numberable oldArray[] = array;
            array = null;
            Numberable anumberable[] = oldArray;
            int i = anumberable.length;
            for(int k = 0; k < i; k++)
            {
                Numberable element = anumberable[k];
                if(element != null)
                    bits.set(element.getNumber());
            }

        } else
        {
            Numberable oldArray[] = array;
            array = new Numberable[array.length * 2];
            Numberable anumberable1[] = oldArray;
            int j = anumberable1.length;
            for(int l = 0; l < j; l++)
            {
                Numberable element = anumberable1[l];
                if(element != null)
                    array[findPosition(element)] = element;
            }

        }
    }

    public final int size()
    {
        return size;
    }

    public Iterator iterator()
    {
        if(array == null)
            return new BitSetIterator();
        else
            return new NumberedSetIterator();
    }

    private final IterableNumberer universe;
    private Numberable array[];
    private BitVector bits;
    private int size;



}
