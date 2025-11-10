// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySet.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.*;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            ObjectVisitor

public class ArraySet extends AbstractSet
{
    public class ArraySetIterator
        implements Iterator
    {

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext()
        {
            return ind < setSize;
        }

        public Object next()
        {
            if(ind >= setSize)
                throw new NoSuchElementException();
            else
                return get(ind++);
        }

        int ind;
        final int setSize;
        final ArraySet this$0;

        public ArraySetIterator()
        {
            this.this$0 = ArraySet.this;
            super();
            ind = 0;
            setSize = size();
        }
    }


    public static final ArraySet empty()
    {
        return EMPTY;
    }

    public ArraySet(int numElems_, boolean checkDupes)
    {
        _curIndex = 0;
        _elems = (Object[])new Object[numElems_];
        this.checkDupes = checkDupes;
    }

    public ArraySet()
    {
        this(1, true);
    }

    public ArraySet(ArraySet other)
    {
        _curIndex = 0;
        int size = other._curIndex;
        _elems = (Object[])new Object[size];
        checkDupes = other.checkDupes;
        _curIndex = size;
        System.arraycopy(((Object) (other._elems)), 0, ((Object) (_elems)), 0, size);
    }

    public ArraySet(Collection other)
    {
        this(other.size(), true);
        addAll(other);
    }

    public boolean add(Object obj_)
    {
        if(!$assertionsDisabled && obj_ == null)
            throw new AssertionError();
        if(checkDupes && contains(obj_))
            return false;
        if(_curIndex == _elems.length)
        {
            Object tmp[] = _elems;
            _elems = (Object[])new Object[tmp.length * 2];
            System.arraycopy(((Object) (tmp)), 0, ((Object) (_elems)), 0, tmp.length);
        }
        _elems[_curIndex] = obj_;
        _curIndex++;
        return true;
    }

    public boolean addAll(ArraySet other)
    {
        boolean ret = false;
        for(int i = 0; i < other.size(); i++)
        {
            boolean added = add(other.get(i));
            ret = ret || added;
        }

        return ret;
    }

    public boolean contains(Object obj_)
    {
        for(int i = 0; i < _curIndex; i++)
            if(_elems[i].equals(obj_))
                return true;

        return false;
    }

    public boolean intersects(ArraySet other)
    {
        for(int i = 0; i < other.size(); i++)
            if(contains(other.get(i)))
                return true;

        return false;
    }

    public void forall(ObjectVisitor visitor_)
    {
        for(int i = 0; i < _curIndex; i++)
            visitor_.visit(_elems[i]);

    }

    public int size()
    {
        return _curIndex;
    }

    public Object get(int i)
    {
        return _elems[i];
    }

    public boolean remove(Object obj_)
    {
        int ind;
        for(ind = 0; ind < _curIndex && !_elems[ind].equals(obj_); ind++);
        if(ind == _curIndex)
            return false;
        else
            return remove(ind);
    }

    public boolean remove(int ind)
    {
        System.arraycopy(((Object) (_elems)), ind + 1, ((Object) (_elems)), ind, _curIndex - (ind + 1));
        _curIndex--;
        return true;
    }

    public void clear()
    {
        _curIndex = 0;
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public String toString()
    {
        StringBuffer ret = new StringBuffer();
        ret.append('[');
        for(int i = 0; i < size(); i++)
        {
            ret.append(get(i).toString());
            if(i + 1 < size())
                ret.append(", ");
        }

        ret.append(']');
        return ret.toString();
    }

    public Object[] toArray()
    {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection c)
    {
        boolean ret = false;
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object element = iterator1.next();
            boolean added = add(element);
            ret = ret || added;
        }

        return ret;
    }

    public Iterator iterator()
    {
        return new ArraySetIterator();
    }

    public Object[] toArray(Object a[])
    {
        for(int i = 0; i < _curIndex; i++)
        {
            Object t = _elems[i];
            a[i] = t;
        }

        return a;
    }

    private static final ArraySet EMPTY = new ArraySet(0, true) {

        public boolean add(Object obj_)
        {
            throw new RuntimeException();
        }

    }
;
    private Object _elems[];
    private int _curIndex;
    private final boolean checkDupes;
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/genericutil/ArraySet.desiredAssertionStatus();

}
