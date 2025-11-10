// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WorkList.java

package polyglot.util;

import java.util.*;

public class WorkList
{

    public WorkList()
    {
        pending = new LinkedList();
        results = new HashMap();
        size = 0;
    }

    public void addWork(Object o)
    {
        if(!results.containsKey(o))
        {
            results.put(o, NOT_CALCULATED);
            pending.addLast(o);
            size++;
        }
    }

    public void addWork(Collection c)
    {
        for(Iterator i = c.iterator(); i.hasNext(); addWork(i.next()));
    }

    public boolean finished()
    {
        return size == 0;
    }

    public Object getWork()
    {
        if(size > 0)
            return pending.getFirst();
        else
            throw new NoSuchElementException("WorkList.getWork");
    }

    public void finishWork(Object work, Object result)
    {
        if(results.get(work) == NOT_CALCULATED)
        {
            ListIterator i = pending.listIterator();
            do
            {
                if(!i.hasNext())
                    break;
                if(i.next().equals(work))
                    i.remove();
            } while(true);
        }
        results.put(work, result);
    }

    public void finishWork(Object work)
    {
        finishWork(work, null);
    }

    public boolean isFinished(Object work)
    {
        return results.containsKey(work) && results.get(work) != NOT_CALCULATED;
    }

    public Map getMap()
    {
        return Collections.unmodifiableMap(results);
    }

    LinkedList pending;
    HashMap results;
    int size;
    public static final Object NOT_CALCULATED = new Object();

}
