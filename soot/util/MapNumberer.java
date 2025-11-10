// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapNumberer.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            Numberer

public class MapNumberer
    implements Numberer
{

    public MapNumberer()
    {
        nextIndex = 1;
        al.add(null);
    }

    public void add(Object o)
    {
        if(!map.containsKey(o))
        {
            map.put(o, Integer.valueOf(nextIndex));
            al.add(o);
            nextIndex++;
        }
    }

    public Object get(long number)
    {
        return al.get((int)number);
    }

    public long get(Object o)
    {
        if(o == null)
            return 0L;
        Integer i = (Integer)map.get(o);
        if(i == null)
            throw new RuntimeException((new StringBuilder()).append("couldn't find ").append(o).toString());
        else
            return (long)i.intValue();
    }

    public int size()
    {
        return nextIndex - 1;
    }

    public boolean contains(Object o)
    {
        return map.containsKey(o);
    }

    public boolean remove(Object o)
    {
        Integer i = (Integer)map.remove(o);
        if(i == null)
        {
            return false;
        } else
        {
            al.set(i.intValue(), null);
            return true;
        }
    }

    final Map map = new HashMap();
    final ArrayList al = new ArrayList();
    int nextIndex;
}
