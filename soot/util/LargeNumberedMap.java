// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LargeNumberedMap.java

package soot.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package soot.util:
//            INumberedMap, IterableNumberer, Numberable

public final class LargeNumberedMap
    implements INumberedMap
{

    public LargeNumberedMap(IterableNumberer universe)
    {
        this.universe = universe;
        int size = universe.size();
        values = newArray(size >= 8 ? size : 8);
    }

    private static Object[] newArray(int size)
    {
        return (Object[])new Object[size];
    }

    public boolean put(Numberable key, Object value)
    {
        int number = key.getNumber();
        if(number == 0)
            throw new RuntimeException(String.format("oops, forgot to initialize. Object is of type %s, and looks like this: %s", new Object[] {
                key.getClass().getName(), key.toString()
            }));
        if(number >= values.length)
        {
            Object oldValues[] = values;
            values = newArray(Math.max(universe.size() * 2, number) + 5);
            System.arraycopy(((Object) (oldValues)), 0, ((Object) (values)), 0, oldValues.length);
        }
        boolean ret = values[number] != value;
        values[number] = value;
        return ret;
    }

    public Object get(Numberable key)
    {
        int i = key.getNumber();
        if(i >= values.length)
            return null;
        else
            return values[i];
    }

    public void remove(Numberable key)
    {
        int i = key.getNumber();
        if(i < values.length)
            values[i] = null;
    }

    public Iterator keyIterator()
    {
        return new Iterator() {

            private void advance()
            {
                for(; cur < values.length && values[cur] == null; cur++);
            }

            public boolean hasNext()
            {
                advance();
                return cur < values.length;
            }

            public Numberable next()
            {
                if(!hasNext())
                    throw new NoSuchElementException();
                else
                    return (Numberable)universe.get(cur++);
            }

            public void remove()
            {
                values[cur - 1] = null;
            }

            public volatile Object next()
            {
                return next();
            }

            int cur;
            final LargeNumberedMap this$0;

            
            {
                this.this$0 = LargeNumberedMap.this;
                super();
                cur = 0;
            }
        }
;
    }

    private final IterableNumberer universe;
    private Object values[];


}
