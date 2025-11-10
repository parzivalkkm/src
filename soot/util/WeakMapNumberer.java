// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakMapNumberer.java

package soot.util;

import java.lang.ref.WeakReference;
import java.util.*;

// Referenced classes of package soot.util:
//            Numberable, IterableNumberer

public class WeakMapNumberer
    implements IterableNumberer
{

    public WeakMapNumberer()
    {
        nextIndex = 1;
    }

    public synchronized void add(Numberable o)
    {
        if(o.getNumber() != 0)
            return;
        if(!map.containsKey(o))
        {
            Integer key = Integer.valueOf(nextIndex);
            map.put(o, key);
            rmap.put(key, new WeakReference(o));
            o.setNumber(nextIndex++);
        }
    }

    public boolean remove(Numberable o)
    {
        if(o == null)
            return false;
        int num = o.getNumber();
        if(num == 0)
            return false;
        o.setNumber(0);
        Integer i = (Integer)map.remove(o);
        if(i == null)
        {
            return false;
        } else
        {
            rmap.remove(i);
            return true;
        }
    }

    public long get(Numberable o)
    {
        if(o == null)
            return 0L;
        Integer i = (Integer)map.get(o);
        if(i == null)
            throw new RuntimeException((new StringBuilder()).append("couldn't find ").append(o).toString());
        else
            return (long)i.intValue();
    }

    public Numberable get(long number)
    {
        if(number == 0L)
            return null;
        else
            return (Numberable)((WeakReference)rmap.get(Integer.valueOf((int)number))).get();
    }

    public int size()
    {
        return nextIndex - 1;
    }

    public boolean contains(Numberable o)
    {
        return map.containsKey(o);
    }

    public Iterator iterator()
    {
        return map.keySet().iterator();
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

    final Map map = new WeakHashMap();
    final Map rmap = new WeakHashMap();
    int nextIndex;
}
