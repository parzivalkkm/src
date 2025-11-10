// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollisionCheckStack.java

package com.sun.xml.bind.v2.util;

import java.util.AbstractList;
import java.util.Arrays;

public final class CollisionCheckStack extends AbstractList
{

    public CollisionCheckStack()
    {
        size = 0;
        latestPushResult = false;
        useIdentity = true;
        data = new Object[16];
        next = new int[16];
    }

    public void setUseIdentity(boolean useIdentity)
    {
        this.useIdentity = useIdentity;
    }

    public boolean getUseIdentity()
    {
        return useIdentity;
    }

    public boolean getLatestPushResult()
    {
        return latestPushResult;
    }

    public boolean push(Object o)
    {
        if(data.length == size)
            expandCapacity();
        data[size] = o;
        int hash = hash(o);
        boolean r = findDuplicate(o, hash);
        next[size] = initialHash[hash];
        initialHash[hash] = size + 1;
        size++;
        latestPushResult = r;
        return latestPushResult;
    }

    public void pushNocheck(Object o)
    {
        if(data.length == size)
            expandCapacity();
        data[size] = o;
        next[size] = -1;
        size++;
    }

    public boolean findDuplicate(Object o)
    {
        int hash = hash(o);
        return findDuplicate(o, hash);
    }

    public Object get(int index)
    {
        return data[index];
    }

    public int size()
    {
        return size;
    }

    private int hash(Object o)
    {
        return ((useIdentity ? System.identityHashCode(o) : o.hashCode()) & 0x7fffffff) % initialHash.length;
    }

    public Object pop()
    {
        size--;
        Object o = data[size];
        data[size] = null;
        int n = next[size];
        if(n >= 0)
        {
            int hash = hash(o);
            if(!$assertionsDisabled && initialHash[hash] != size + 1)
                throw new AssertionError();
            initialHash[hash] = n;
        }
        return o;
    }

    public Object peek()
    {
        return data[size - 1];
    }

    private boolean findDuplicate(Object o, int hash)
    {
        for(int p = initialHash[hash]; p != 0; p = next[p])
        {
            p--;
            Object existing = data[p];
            if(useIdentity)
            {
                if(existing == o)
                    return true;
                continue;
            }
            if(o.equals(existing))
                return true;
        }

        return false;
    }

    private void expandCapacity()
    {
        int oldSize = data.length;
        int newSize = oldSize * 2;
        Object d[] = new Object[newSize];
        int n[] = new int[newSize];
        System.arraycopy(((Object) (data)), 0, ((Object) (d)), 0, oldSize);
        System.arraycopy(next, 0, n, 0, oldSize);
        data = d;
        next = n;
    }

    public void reset()
    {
        if(size > 0)
        {
            size = 0;
            Arrays.fill(initialHash, 0);
        }
    }

    public String getCycleString()
    {
        StringBuilder sb = new StringBuilder();
        int i = size() - 1;
        Object obj = get(i);
        sb.append(obj);
        Object x;
        do
        {
            sb.append(" -> ");
            x = get(--i);
            sb.append(x);
        } while(obj != x);
        return sb.toString();
    }

    private Object data[];
    private int next[];
    private int size;
    private boolean latestPushResult;
    private boolean useIdentity;
    private final int initialHash[] = new int[17];
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/util/CollisionCheckStack.desiredAssertionStatus();

}
