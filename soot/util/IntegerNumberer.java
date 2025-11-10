// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerNumberer.java

package soot.util;


// Referenced classes of package soot.util:
//            Numberer

public class IntegerNumberer
    implements Numberer
{

    public IntegerNumberer()
    {
    }

    public void add(Long long1)
    {
    }

    public long get(Long o)
    {
        if(o == null)
            return 0L;
        else
            return o.longValue();
    }

    public Long get(long number)
    {
        if(number == 0L)
            return null;
        else
            return new Long(number);
    }

    public int size()
    {
        throw new RuntimeException("IntegerNumberer does not implement the size() method.");
    }

    public boolean remove(Long o)
    {
        return false;
    }

    public volatile Object get(long l)
    {
        return get(l);
    }

    public volatile long get(Object obj)
    {
        return get((Long)obj);
    }

    public volatile boolean remove(Object obj)
    {
        return remove((Long)obj);
    }

    public volatile void add(Object obj)
    {
        add((Long)obj);
    }
}
