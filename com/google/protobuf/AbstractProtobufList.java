// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractProtobufList.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            Internal

abstract class AbstractProtobufList extends AbstractList
    implements Internal.ProtobufList
{

    AbstractProtobufList()
    {
        isMutable = true;
    }

    public boolean equals(Object o)
    {
        if(o == this)
            return true;
        if(!(o instanceof List))
            return false;
        if(!(o instanceof RandomAccess))
            return super.equals(o);
        List other = (List)o;
        int size = size();
        if(size != other.size())
            return false;
        for(int i = 0; i < size; i++)
            if(!get(i).equals(other.get(i)))
                return false;

        return true;
    }

    public int hashCode()
    {
        int size = size();
        int hashCode = 1;
        for(int i = 0; i < size; i++)
            hashCode = 31 * hashCode + get(i).hashCode();

        return hashCode;
    }

    public boolean add(Object e)
    {
        ensureIsMutable();
        return super.add(e);
    }

    public void add(int index, Object element)
    {
        ensureIsMutable();
        super.add(index, element);
    }

    public boolean addAll(Collection c)
    {
        ensureIsMutable();
        return super.addAll(c);
    }

    public boolean addAll(int index, Collection c)
    {
        ensureIsMutable();
        return super.addAll(index, c);
    }

    public void clear()
    {
        ensureIsMutable();
        super.clear();
    }

    public boolean isModifiable()
    {
        return isMutable;
    }

    public final void makeImmutable()
    {
        isMutable = false;
    }

    public Object remove(int index)
    {
        ensureIsMutable();
        return super.remove(index);
    }

    public boolean remove(Object o)
    {
        ensureIsMutable();
        int index = indexOf(o);
        if(index == -1)
        {
            return false;
        } else
        {
            remove(index);
            return true;
        }
    }

    public boolean removeAll(Collection c)
    {
        ensureIsMutable();
        return super.removeAll(c);
    }

    public boolean retainAll(Collection c)
    {
        ensureIsMutable();
        return super.retainAll(c);
    }

    public Object set(int index, Object element)
    {
        ensureIsMutable();
        return super.set(index, element);
    }

    protected void ensureIsMutable()
    {
        if(!isMutable)
            throw new UnsupportedOperationException();
        else
            return;
    }

    protected static final int DEFAULT_CAPACITY = 10;
    private boolean isMutable;
}
