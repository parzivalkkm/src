// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyChain.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            Chain

public class EmptyChain
    implements Chain
{
    private static class EmptyChainSingleton
    {

        static final EmptyChain INSTANCE = new EmptyChain();


        private EmptyChainSingleton()
        {
        }
    }

    private static class EmptyIteratorSingleton
    {

        static final Iterator INSTANCE = new Iterator() {

            public boolean hasNext()
            {
                return false;
            }

            public Object next()
            {
                throw new NoSuchElementException();
            }

            public void remove()
            {
                throw new NoSuchElementException();
            }

        }
;


        private EmptyIteratorSingleton()
        {
        }
    }


    public EmptyChain()
    {
    }

    private static Iterator emptyIterator()
    {
        Iterator retVal = EmptyIteratorSingleton.INSTANCE;
        return retVal;
    }

    public static EmptyChain v()
    {
        EmptyChain retVal = EmptyChainSingleton.INSTANCE;
        return retVal;
    }

    public String toString()
    {
        return "[]";
    }

    public boolean isEmpty()
    {
        return true;
    }

    public boolean contains(Object o)
    {
        return false;
    }

    public Object[] toArray()
    {
        return new Object[0];
    }

    public Object[] toArray(Object a[])
    {
        Object retVal[] = (Object[])new Object[0];
        return retVal;
    }

    public boolean add(Object e)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public boolean containsAll(Collection c)
    {
        return false;
    }

    public boolean addAll(Collection c)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public boolean removeAll(Collection c)
    {
        throw new RuntimeException("Cannot remove elements from an unmodifiable chain");
    }

    public boolean retainAll(Collection c)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain or remove ones from such chain");
    }

    public void clear()
    {
        throw new RuntimeException("Cannot remove elements from an unmodifiable chain");
    }

    public void insertBefore(List toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertAfter(List toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertAfter(Object toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertBefore(Object toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertBefore(Chain toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertAfter(Chain toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void swapWith(Object out, Object in)
    {
        throw new RuntimeException("Cannot replace elements in an unmodifiable chain");
    }

    public boolean remove(Object u)
    {
        throw new RuntimeException("Cannot remove elements from an unmodifiable chain");
    }

    public void addFirst(Object u)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void addLast(Object u)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void removeFirst()
    {
        throw new RuntimeException("Cannot remove elements from an unmodifiable chain");
    }

    public void removeLast()
    {
        throw new RuntimeException("Cannot remove elements from an unmodifiable chain");
    }

    public boolean follows(Object someObject, Object someReferenceObject)
    {
        return false;
    }

    public Object getFirst()
    {
        throw new NoSuchElementException();
    }

    public Object getLast()
    {
        throw new NoSuchElementException();
    }

    public Object getSuccOf(Object point)
    {
        throw new NoSuchElementException();
    }

    public Object getPredOf(Object point)
    {
        throw new NoSuchElementException();
    }

    public Iterator snapshotIterator()
    {
        return emptyIterator();
    }

    public Iterator iterator()
    {
        return emptyIterator();
    }

    public Iterator iterator(Object u)
    {
        return emptyIterator();
    }

    public Iterator iterator(Object head, Object tail)
    {
        return emptyIterator();
    }

    public int size()
    {
        return 0;
    }

    public long getModificationCount()
    {
        return 0L;
    }

    public Collection getElementsUnsorted()
    {
        return Collections.emptyList();
    }

    public void insertAfter(Collection toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    public void insertBefore(Collection toInsert, Object point)
    {
        throw new RuntimeException("Cannot add elements to an unmodifiable chain");
    }

    private static final long serialVersionUID = 0x17413b505cf00742L;
}
