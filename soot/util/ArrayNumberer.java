// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayNumberer.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            Numberable, IterableNumberer

public class ArrayNumberer
    implements IterableNumberer
{

    public ArrayNumberer()
    {
        numberToObj = (Numberable[])new Numberable[1024];
        lastNumber = 0;
    }

    public ArrayNumberer(Numberable elements[])
    {
        numberToObj = elements;
        lastNumber = elements.length;
    }

    private void resize(int n)
    {
        numberToObj = (Numberable[])Arrays.copyOf(numberToObj, n);
    }

    public synchronized void add(Numberable o)
    {
        if(o.getNumber() != 0)
            return;
        int chosenNumber = -1;
        if(freeNumbers != null)
        {
            int ns = freeNumbers.nextSetBit(0);
            if(ns != -1)
            {
                chosenNumber = ns;
                freeNumbers.clear(ns);
            }
        }
        if(chosenNumber == -1)
            chosenNumber = ++lastNumber;
        if(chosenNumber >= numberToObj.length)
            resize(numberToObj.length * 2);
        numberToObj[chosenNumber] = o;
        o.setNumber(chosenNumber);
    }

    public long get(Numberable o)
    {
        if(o == null)
            return 0L;
        int ret = o.getNumber();
        if(ret == 0)
            throw new RuntimeException((new StringBuilder()).append("unnumbered: ").append(o).toString());
        else
            return (long)ret;
    }

    public Numberable get(long number)
    {
        if(number == 0L)
            return null;
        Numberable ret = numberToObj[(int)number];
        if(ret == null)
            return null;
        else
            return ret;
    }

    public int size()
    {
        return lastNumber;
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public final boolean hasNext()
            {
                return cur <= lastNumber && cur < numberToObj.length && numberToObj[cur] != null;
            }

            public final Numberable next()
            {
                if(hasNext())
                    return numberToObj[cur++];
                else
                    throw new NoSuchElementException();
            }

            public final void remove()
            {
                ArrayNumberer.this.remove(numberToObj[cur - 1]);
            }

            public volatile Object next()
            {
                return next();
            }

            int cur;
            final ArrayNumberer this$0;

            
            {
                this.this$0 = ArrayNumberer.this;
                super();
                cur = 1;
            }
        }
;
    }

    public boolean remove(Numberable o)
    {
        if(o == null)
            return false;
        int num = o.getNumber();
        if(num == 0)
            return false;
        if(freeNumbers == null)
            freeNumbers = new BitSet(2 * num);
        numberToObj[num] = null;
        o.setNumber(0);
        freeNumbers.set(num);
        return true;
    }

    public volatile Object get(long l)
    {
        return get(l);
    }

    public volatile long get(Object obj)
    {
        return get((Numberable)obj);
    }

    public volatile boolean remove(Object obj)
    {
        return remove((Numberable)obj);
    }

    public volatile void add(Object obj)
    {
        add((Numberable)obj);
    }

    protected Numberable numberToObj[];
    protected int lastNumber;
    protected BitSet freeNumbers;
}
