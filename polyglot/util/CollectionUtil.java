// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionUtil.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            TransformingIterator, Transformation

public class CollectionUtil
{

    public CollectionUtil()
    {
    }

    public static List add(List l, Object o)
    {
        l.add(o);
        return l;
    }

    public static boolean equals(Collection a, Collection b)
    {
        if(a == b)
            return true;
        if((a == null) ^ (b == null))
            return false;
        Iterator i = a.iterator();
        Iterator j;
        for(j = b.iterator(); i.hasNext() && j.hasNext();)
        {
            Object o = i.next();
            Object p = j.next();
            if(o != p)
                return false;
        }

        return !i.hasNext() && !j.hasNext();
    }

    public static List list(Object o)
    {
        return Collections.singletonList(o);
    }

    public static List list(Object o1, Object o2)
    {
        List l = new ArrayList(2);
        l.add(o1);
        l.add(o2);
        return l;
    }

    public static List list(Object o1, Object o2, Object o3)
    {
        List l = new ArrayList(3);
        l.add(o1);
        l.add(o2);
        l.add(o3);
        return l;
    }

    public static List list(Object o1, Object o2, Object o3, Object o4)
    {
        List l = new ArrayList(3);
        l.add(o1);
        l.add(o2);
        l.add(o3);
        l.add(o4);
        return l;
    }

    public static Object firstOrElse(Collection l, Object alt)
    {
        Iterator i = l.iterator();
        if(i.hasNext())
            return i.next();
        else
            return alt;
    }

    public static Iterator pairs(Collection l)
    {
        List x = new LinkedList();
        Object prev = null;
        for(Iterator i = l.iterator(); i.hasNext();)
        {
            Object curr = i.next();
            if(prev != null)
                x.add(((Object) (new Object[] {
                    prev, curr
                })));
            prev = curr;
        }

        return x.iterator();
    }

    public static List map(List l, Transformation t)
    {
        List m = new ArrayList(l.size());
        for(Iterator i = new TransformingIterator(l.iterator(), t); i.hasNext(); m.add(i.next()));
        return m;
    }
}
