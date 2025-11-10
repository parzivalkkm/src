// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stack.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            Util

public final class Stack
    implements Cloneable
{

    public Stack(int numElems_)
    {
        size = 0;
        elems = (Object[])new Object[numElems_];
    }

    public Stack()
    {
        this(4);
    }

    public void push(Object obj_)
    {
        if(!$assertionsDisabled && obj_ == null)
            throw new AssertionError();
        if(size == elems.length)
        {
            Object tmp[] = elems;
            elems = (Object[])new Object[tmp.length * 2];
            System.arraycopy(((Object) (tmp)), 0, ((Object) (elems)), 0, tmp.length);
        }
        elems[size] = obj_;
        size++;
    }

    public void pushAll(Collection c)
    {
        Object t;
        for(Iterator iterator = c.iterator(); iterator.hasNext(); push(t))
            t = iterator.next();

    }

    public Object pop()
    {
        if(size == 0)
        {
            return null;
        } else
        {
            size--;
            Object ret = elems[size];
            elems[size] = null;
            return ret;
        }
    }

    public Object peek()
    {
        if(size == 0)
            return null;
        else
            return elems[size - 1];
    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public void clear()
    {
        size = 0;
    }

    public Stack clone()
    {
        Stack ret = null;
        try
        {
            ret = (Stack)super.clone();
            ret.elems = (Object[])new Object[elems.length];
            System.arraycopy(((Object) (elems)), 0, ((Object) (ret.elems)), 0, size);
            return ret;
        }
        catch(CloneNotSupportedException e)
        {
            throw new InternalError();
        }
    }

    public Object get(int i)
    {
        return elems[i];
    }

    public boolean contains(Object o)
    {
        return Util.arrayContains(elems, o, size);
    }

    public int indexOf(Object o)
    {
        for(int i = 0; i < size && elems[i] != null; i++)
            if(elems[i].equals(o))
                return i;

        return -1;
    }

    public String toString()
    {
        StringBuffer s = new StringBuffer();
        s.append("[");
        for(int i = 0; i < size && elems[i] != null; i++)
        {
            if(i > 0)
                s.append(", ");
            s.append(elems[i].toString());
        }

        s.append("]");
        return s.toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private Object elems[];
    private int size;
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/genericutil/Stack.desiredAssertionStatus();

}
