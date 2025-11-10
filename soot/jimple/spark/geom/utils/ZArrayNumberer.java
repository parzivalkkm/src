// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZArrayNumberer.java

package soot.jimple.spark.geom.utils;

import java.util.*;
import soot.util.IterableNumberer;
import soot.util.Numberable;

public class ZArrayNumberer
    implements IterableNumberer, Iterable
{
    final class NumbererIterator
        implements Iterator
    {

        public final boolean hasNext()
        {
            for(; cur < lastNumber && numberToObj[cur] == null; cur++);
            return cur < lastNumber;
        }

        public final Numberable next()
        {
            Numberable temp = numberToObj[cur++];
            lastElement = temp;
            return temp;
        }

        public final void remove()
        {
            ZArrayNumberer.this.remove(lastElement);
        }

        public volatile Object next()
        {
            return next();
        }

        int cur;
        Numberable lastElement;
        final ZArrayNumberer this$0;

        NumbererIterator()
        {
            this.this$0 = ZArrayNumberer.this;
            super();
            cur = 0;
            lastElement = null;
        }
    }


    public ZArrayNumberer()
    {
        lastNumber = 0;
        filledCells = 0;
        numberToObj = new Numberable[1023];
        objContainer = new HashMap(1023);
    }

    public ZArrayNumberer(int initSize)
    {
        lastNumber = 0;
        filledCells = 0;
        numberToObj = new Numberable[initSize];
        objContainer = new HashMap(initSize);
    }

    public void add(Numberable o)
    {
        if(o.getNumber() != -1 && numberToObj[o.getNumber()] == o)
            return;
        numberToObj[lastNumber] = o;
        o.setNumber(lastNumber);
        objContainer.put(o, o);
        lastNumber++;
        filledCells++;
        if(lastNumber >= numberToObj.length)
        {
            Numberable newnto[] = new Numberable[numberToObj.length * 2];
            System.arraycopy(numberToObj, 0, newnto, 0, numberToObj.length);
            numberToObj = newnto;
        }
    }

    public void clear()
    {
        for(int i = 0; i < lastNumber; i++)
            numberToObj[i] = null;

        lastNumber = 0;
        filledCells = 0;
        objContainer.clear();
    }

    public long get(Numberable o)
    {
        if(o == null)
            return -1L;
        else
            return (long)o.getNumber();
    }

    public Numberable get(long number)
    {
        Numberable ret = numberToObj[(int)number];
        return ret;
    }

    public Numberable searchFor(Numberable o)
    {
        return (Numberable)objContainer.get(o);
    }

    public boolean remove(Numberable o)
    {
        int id = o.getNumber();
        if(id < 0 || numberToObj[id] != o)
        {
            return false;
        } else
        {
            numberToObj[id] = null;
            o.setNumber(-1);
            filledCells--;
            return true;
        }
    }

    public int size()
    {
        return filledCells;
    }

    public void reassign()
    {
        int i = 0;
        for(int j = lastNumber - 1; i < j; i++)
        {
            if(numberToObj[i] != null)
                continue;
            for(; j > i && numberToObj[j] == null; j--);
            if(i == j)
                break;
            numberToObj[i] = numberToObj[j];
            numberToObj[i].setNumber(i);
            numberToObj[j] = null;
        }

        lastNumber = i;
    }

    public Iterator iterator()
    {
        return new NumbererIterator();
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

    final Map objContainer;
    Numberable numberToObj[];
    int lastNumber;
    int filledCells;
}
