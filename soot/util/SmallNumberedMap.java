// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmallNumberedMap.java

package soot.util;

import java.lang.reflect.Array;
import java.util.Iterator;

// Referenced classes of package soot.util:
//            Numberable, INumberedMap

public final class SmallNumberedMap
    implements INumberedMap
{
    private class SmallNumberedMapIterator
        implements Iterator
    {

        protected final void seekNext()
        {
            Object temp[] = values;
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

        public final void remove()
        {
            array[cur - 1] = null;
            values[cur - 1] = null;
        }

        public final boolean hasNext()
        {
            return cur != -1;
        }

        public final Object next()
        {
            Object ret = data[cur];
            cur++;
            seekNext();
            return ret;
        }

        private final Object data[];
        private int cur;
        final SmallNumberedMap this$0;

        SmallNumberedMapIterator(Object data[])
        {
            this$0 = SmallNumberedMap.this;
            super();
            this.data = data;
            cur = 0;
            seekNext();
        }
    }


    public SmallNumberedMap()
    {
        array = (Numberable[])newArray(soot/util/Numberable, 8);
        values = newArray(java/lang/Object, 8);
        size = 0;
    }

    private static Object[] newArray(Class componentType, int length)
    {
        return (Object[])(Object[])Array.newInstance(componentType, length);
    }

    public boolean put(Numberable key, Object value)
    {
        int pos = findPosition(key);
        if(array[pos] == key)
            if(values[pos] == value)
            {
                return false;
            } else
            {
                values[pos] = value;
                return true;
            }
        size++;
        if(size * 3 > array.length * 2)
        {
            doubleSize();
            pos = findPosition(key);
        }
        array[pos] = key;
        values[pos] = value;
        return true;
    }

    public Object get(Numberable key)
    {
        return values[findPosition(key)];
    }

    public void remove(Numberable key)
    {
        int pos = findPosition(key);
        if(array[pos] == key)
        {
            array[pos] = null;
            values[pos] = null;
            size--;
        }
    }

    public int nonNullSize()
    {
        int ret = 0;
        Object aobj[] = values;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object element = aobj[j];
            if(element != null)
                ret++;
        }

        return ret;
    }

    public Iterator keyIterator()
    {
        return new SmallNumberedMapIterator(array);
    }

    public Iterator iterator()
    {
        return new SmallNumberedMapIterator(values);
    }

    private int findPosition(Numberable o)
    {
        int number = o.getNumber();
        if(number == 0)
            throw new RuntimeException("unnumbered");
        number &= array.length - 1;
        do
        {
            Numberable key = array[number];
            if(key == o || key == null)
                return number;
            number = number + 1 & array.length - 1;
        } while(true);
    }

    private void doubleSize()
    {
        Numberable oldArray[] = array;
        Object oldValues[] = values;
        int oldLength = oldArray.length;
        int newLength = oldLength * 2;
        array = (Numberable[])newArray(soot/util/Numberable, newLength);
        values = newArray(java/lang/Object, newLength);
        for(int i = 0; i < oldLength; i++)
        {
            Numberable element = oldArray[i];
            if(element != null)
            {
                int pos = findPosition(element);
                array[pos] = element;
                values[pos] = oldValues[i];
            }
        }

    }

    private Numberable array[];
    private Object values[];
    private int size;


}
