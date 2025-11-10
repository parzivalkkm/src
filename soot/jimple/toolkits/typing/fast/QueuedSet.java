// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QueuedSet.java

package soot.jimple.toolkits.typing.fast;

import java.util.*;

public class QueuedSet
{

    public QueuedSet()
    {
        hs = new HashSet();
        ll = new LinkedList();
    }

    public QueuedSet(List os)
    {
        this();
        Object o;
        for(Iterator iterator = os.iterator(); iterator.hasNext(); hs.add(o))
        {
            o = iterator.next();
            ll.addLast(o);
        }

    }

    public QueuedSet(QueuedSet qs)
    {
        this(((List) (qs.ll)));
    }

    public boolean isEmpty()
    {
        return ll.isEmpty();
    }

    public boolean addLast(Object o)
    {
        boolean r = hs.contains(o);
        if(!r)
        {
            ll.addLast(o);
            hs.add(o);
        }
        return r;
    }

    public int addLast(List os)
    {
        int r = 0;
        Iterator iterator = os.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object o = iterator.next();
            if(addLast(o))
                r++;
        } while(true);
        return r;
    }

    public Object removeFirst()
    {
        Object r = ll.removeFirst();
        hs.remove(r);
        return r;
    }

    private final Set hs;
    private final LinkedList ll;
}
