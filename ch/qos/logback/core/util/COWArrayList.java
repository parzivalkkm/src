// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   COWArrayList.java

package ch.qos.logback.core.util;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class COWArrayList
    implements List
{

    public COWArrayList(Object modelArray[])
    {
        fresh = new AtomicBoolean(false);
        underlyingList = new CopyOnWriteArrayList();
        this.modelArray = modelArray;
    }

    public int size()
    {
        return underlyingList.size();
    }

    public boolean isEmpty()
    {
        return underlyingList.isEmpty();
    }

    public boolean contains(Object o)
    {
        return underlyingList.contains(o);
    }

    public Iterator iterator()
    {
        return underlyingList.iterator();
    }

    private void refreshCopyIfNecessary()
    {
        if(!isFresh())
            refreshCopy();
    }

    private boolean isFresh()
    {
        return fresh.get();
    }

    private void refreshCopy()
    {
        ourCopy = underlyingList.toArray(modelArray);
        fresh.set(true);
    }

    public Object[] toArray()
    {
        refreshCopyIfNecessary();
        return ourCopy;
    }

    public Object[] toArray(Object a[])
    {
        refreshCopyIfNecessary();
        return ourCopy;
    }

    public Object[] asTypedArray()
    {
        refreshCopyIfNecessary();
        return ourCopy;
    }

    private void markAsStale()
    {
        fresh.set(false);
    }

    public void addIfAbsent(Object e)
    {
        underlyingList.addIfAbsent(e);
        markAsStale();
    }

    public boolean add(Object e)
    {
        boolean result = underlyingList.add(e);
        markAsStale();
        return result;
    }

    public boolean remove(Object o)
    {
        boolean result = underlyingList.remove(o);
        markAsStale();
        return result;
    }

    public boolean containsAll(Collection c)
    {
        return underlyingList.containsAll(c);
    }

    public boolean addAll(Collection c)
    {
        markAsStale();
        boolean result = underlyingList.addAll(c);
        return result;
    }

    public boolean addAll(int index, Collection col)
    {
        markAsStale();
        boolean result = underlyingList.addAll(index, col);
        return result;
    }

    public boolean removeAll(Collection col)
    {
        markAsStale();
        boolean result = underlyingList.removeAll(col);
        return result;
    }

    public boolean retainAll(Collection col)
    {
        markAsStale();
        boolean result = underlyingList.retainAll(col);
        return result;
    }

    public void clear()
    {
        markAsStale();
        underlyingList.clear();
    }

    public Object get(int index)
    {
        refreshCopyIfNecessary();
        return ourCopy[index];
    }

    public Object set(int index, Object element)
    {
        markAsStale();
        Object e = underlyingList.set(index, element);
        return e;
    }

    public void add(int index, Object element)
    {
        markAsStale();
        underlyingList.add(index, element);
    }

    public Object remove(int index)
    {
        markAsStale();
        Object e = underlyingList.remove(index);
        return e;
    }

    public int indexOf(Object o)
    {
        return underlyingList.indexOf(o);
    }

    public int lastIndexOf(Object o)
    {
        return underlyingList.lastIndexOf(o);
    }

    public ListIterator listIterator()
    {
        return underlyingList.listIterator();
    }

    public ListIterator listIterator(int index)
    {
        return underlyingList.listIterator(index);
    }

    public List subList(int fromIndex, int toIndex)
    {
        return underlyingList.subList(fromIndex, toIndex);
    }

    AtomicBoolean fresh;
    CopyOnWriteArrayList underlyingList;
    Object ourCopy[];
    final Object modelArray[];
}
