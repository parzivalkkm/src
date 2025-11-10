// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedArrayList.java

package org.graphstream.algorithm;

import java.util.*;

public class FixedArrayList
    implements Collection, RandomAccess
{
    protected class FixedArrayIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            int n = elements.size();
            for(int j = i + 1; j < n; j++)
                if(elements.get(j) != null)
                    return true;

            return false;
        }

        public Object next()
        {
            int n = elements.size();
            for(int j = i + 1; j < n; j++)
            {
                Object e = elements.get(j);
                if(e != null)
                {
                    i = j;
                    return e;
                }
            }

            throw new NoSuchElementException("no more elements in iterator");
        }

        public void remove()
            throws UnsupportedOperationException
        {
            if(i >= 0 && i < elements.size() && elements.get(i) != null)
                removeIt(i);
            else
                throw new IllegalStateException("no such element");
        }

        int i;
        final FixedArrayList this$0;

        public FixedArrayIterator()
        {
            this$0 = FixedArrayList.this;
            super();
            i = -1;
        }
    }


    public FixedArrayList()
    {
        elements = new ArrayList();
        freeIndices = new ArrayList();
        lastIndex = -1;
        elements = new ArrayList();
        freeIndices = new ArrayList(16);
    }

    public FixedArrayList(int capacity)
    {
        elements = new ArrayList();
        freeIndices = new ArrayList();
        lastIndex = -1;
        elements = new ArrayList(capacity);
        freeIndices = new ArrayList(16);
    }

    public int size()
    {
        return elements.size() - freeIndices.size();
    }

    public int realSize()
    {
        return elements.size();
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public boolean hasIndex(int i)
    {
        if(i > 0 && i < elements.size())
            return elements.get(i) != null;
        else
            return false;
    }

    public Object get(int i)
    {
        Object e = elements.get(i);
        if(e == null)
            throw new NoSuchElementException((new StringBuilder()).append("no element at index ").append(i).toString());
        else
            return e;
    }

    public Object unsafeGet(int i)
    {
        return elements.get(i);
    }

    public boolean contains(Object o)
    {
        int n = elements.size();
        for(int i = 0; i < n; i++)
        {
            Object e = elements.get(i);
            if(e == null)
                continue;
            if(e == o)
                return true;
            if(elements.equals(o))
                return true;
        }

        return false;
    }

    public boolean containsAll(Collection c)
    {
        for(Iterator i$ = c.iterator(); i$.hasNext();)
        {
            Object o = i$.next();
            if(!contains(o))
                return false;
        }

        return true;
    }

    public boolean equals(Object o)
    {
        if(o instanceof FixedArrayList)
        {
            FixedArrayList other = (FixedArrayList)o;
            int n = size();
            if(other.size() == n)
            {
                for(int i = 0; i < n; i++)
                {
                    Object e0 = elements.get(i);
                    Object e1 = other.elements.get(i);
                    if(e0 == e1)
                        continue;
                    if(e0 == null && e1 != null)
                        return false;
                    if(e0 != null && e1 == null)
                        return false;
                    if(!e0.equals(e1))
                        return false;
                }

                return true;
            }
        }
        return false;
    }

    public Iterator iterator()
    {
        return new FixedArrayIterator();
    }

    public int getLastIndex()
    {
        return lastIndex;
    }

    public int getNextAddIndex()
    {
        int n = freeIndices.size();
        if(n > 0)
            return ((Integer)freeIndices.get(n - 1)).intValue();
        else
            return elements.size();
    }

    public Object[] toArray()
    {
        int n = size();
        int m = elements.size();
        int j = 0;
        Object a[] = new Object[n];
        for(int i = 0; i < m; i++)
        {
            Object e = elements.get(i);
            if(e != null)
                a[j++] = e;
        }

        if(!$assertionsDisabled && j != n)
            throw new AssertionError();
        else
            return a;
    }

    public Object[] toArray(Object a[])
    {
        throw new RuntimeException("not implemented yet");
    }

    public boolean add(Object element)
        throws NullPointerException
    {
        if(element == null)
            throw new NullPointerException("this array cannot contain null value");
        int n = freeIndices.size();
        if(n > 0)
        {
            int i = ((Integer)freeIndices.remove(n - 1)).intValue();
            elements.set(i, element);
            lastIndex = i;
        } else
        {
            elements.add(element);
            lastIndex = elements.size() - 1;
        }
        return true;
    }

    public boolean addAll(Collection c)
        throws UnsupportedOperationException
    {
        for(Iterator k = c.iterator(); k.hasNext(); add(k.next()));
        return true;
    }

    public boolean addAt(int i, Object element)
    {
        if(i >= elements.size())
        {
            int n = elements.size();
            int d = i - n;
            for(int j = 0; j < d; j++)
            {
                elements.add(null);
                freeIndices.add(Integer.valueOf(n + j));
            }

            elements.add(element);
            if(!$assertionsDisabled && elements.size() - 1 != i)
                throw new AssertionError();
            lastIndex = i;
        } else
        if(elements.get(i) == null)
        {
            elements.set(i, element);
            freeIndices.remove(freeIndices.lastIndexOf(Integer.valueOf(i)));
        } else
        {
            return false;
        }
        return true;
    }

    public Object remove(int i)
    {
        int n = elements.size();
        if(i < 0 || i >= n)
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("index ").append(i).append(" does not exist").toString());
        if(n > 0)
        {
            if(elements.get(i) == null)
                throw new NullPointerException((new StringBuilder()).append("no element stored at index ").append(i).toString());
            if(i == n - 1)
            {
                return elements.remove(i);
            } else
            {
                Object e = elements.get(i);
                elements.set(i, null);
                freeIndices.add(Integer.valueOf(i));
                return e;
            }
        } else
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("index ").append(i).append(" does not exist").toString());
        }
    }

    protected void removeIt(int i)
    {
        remove(i);
    }

    public boolean remove(Object e)
    {
        int n = elements.size();
        for(int i = 0; i < n; i++)
            if(elements.get(i) == e)
            {
                elements.remove(i);
                return true;
            }

        return false;
    }

    public boolean removeAll(Collection c)
    {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public boolean retainAll(Collection c)
    {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public void clear()
    {
        elements.clear();
        freeIndices.clear();
    }

    protected ArrayList elements;
    protected ArrayList freeIndices;
    protected int lastIndex;
    static final boolean $assertionsDisabled = !org/graphstream/algorithm/FixedArrayList.desiredAssertionStatus();

}
