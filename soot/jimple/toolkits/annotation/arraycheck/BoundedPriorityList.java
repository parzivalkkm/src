// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundedPriorityList.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;

public class BoundedPriorityList
    implements Collection
{

    public BoundedPriorityList(List list)
    {
        fulllist = list;
        worklist = new ArrayList(list);
    }

    public boolean isEmpty()
    {
        return worklist.isEmpty();
    }

    public Object removeFirst()
    {
        return worklist.remove(0);
    }

    public boolean add(Object toadd)
    {
        if(contains(toadd))
            return false;
        int index = fulllist.indexOf(toadd);
        for(ListIterator worklistIter = worklist.listIterator(); worklistIter.hasNext();)
        {
            Object tocomp = worklistIter.next();
            int tmpidx = fulllist.indexOf(tocomp);
            if(index < tmpidx)
            {
                worklistIter.add(toadd);
                return true;
            }
        }

        return false;
    }

    public boolean addAll(Collection c)
    {
        boolean addedSomething = false;
        for(Iterator iter = c.iterator(); iter.hasNext();)
        {
            Object o = iter.next();
            addedSomething |= add(o);
        }

        return addedSomething;
    }

    public boolean addAll(int index, Collection c)
    {
        throw new RuntimeException("Not supported. You should use addAll(Collection) to keep priorities.");
    }

    public void clear()
    {
        worklist.clear();
    }

    public boolean contains(Object o)
    {
        return worklist.contains(o);
    }

    public boolean containsAll(Collection c)
    {
        return worklist.containsAll(c);
    }

    public Iterator iterator()
    {
        return worklist.iterator();
    }

    public boolean remove(Object o)
    {
        return worklist.remove(o);
    }

    public boolean removeAll(Collection c)
    {
        return worklist.removeAll(c);
    }

    public boolean retainAll(Collection c)
    {
        return worklist.retainAll(c);
    }

    public int size()
    {
        return worklist.size();
    }

    public Object[] toArray()
    {
        return worklist.toArray();
    }

    public Object[] toArray(Object a[])
    {
        return worklist.toArray(a);
    }

    public String toString()
    {
        return worklist.toString();
    }

    public boolean equals(Object obj)
    {
        return worklist.equals(obj);
    }

    public int hashCode()
    {
        return worklist.hashCode();
    }

    protected final List fulllist;
    protected ArrayList worklist;
}
