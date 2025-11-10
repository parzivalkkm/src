// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableStack.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Arrays;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            Util

public class ImmutableStack
{

    public static int getMaxSize()
    {
        return 0x7fffffff;
    }

    public static final ImmutableStack emptyStack()
    {
        return EMPTY;
    }

    private ImmutableStack(Object entries[])
    {
        this.entries = entries;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o != null && (o instanceof ImmutableStack))
        {
            ImmutableStack other = (ImmutableStack)o;
            return Arrays.equals(entries, other.entries);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Util.hashArray(entries);
    }

    public ImmutableStack push(Object entry)
    {
        if(!$assertionsDisabled && entry == null)
            throw new AssertionError();
        int size = entries.length + 1;
        Object tmpEntries[] = null;
        if(size <= 0x7fffffff)
        {
            tmpEntries = (Object[])new Object[size];
            System.arraycopy(((Object) (entries)), 0, ((Object) (tmpEntries)), 0, entries.length);
            tmpEntries[size - 1] = entry;
        } else
        {
            tmpEntries = (Object[])new Object[0x7fffffff];
            System.arraycopy(((Object) (entries)), 1, ((Object) (tmpEntries)), 0, entries.length - 1);
            tmpEntries[0x7ffffffe] = entry;
        }
        return new ImmutableStack(tmpEntries);
    }

    public Object peek()
    {
        if(!$assertionsDisabled && entries.length == 0)
            throw new AssertionError();
        else
            return entries[entries.length - 1];
    }

    public ImmutableStack pop()
    {
        if(!$assertionsDisabled && entries.length == 0)
        {
            throw new AssertionError();
        } else
        {
            int size = entries.length - 1;
            Object tmpEntries[] = (Object[])new Object[size];
            System.arraycopy(((Object) (entries)), 0, ((Object) (tmpEntries)), 0, size);
            return new ImmutableStack(tmpEntries);
        }
    }

    public boolean isEmpty()
    {
        return entries.length == 0;
    }

    public int size()
    {
        return entries.length;
    }

    public Object get(int i)
    {
        return entries[i];
    }

    public String toString()
    {
        String objArrayToString = Util.objArrayToString(entries);
        if(!$assertionsDisabled && entries.length > 0x7fffffff)
            throw new AssertionError(objArrayToString);
        else
            return objArrayToString;
    }

    public boolean contains(Object entry)
    {
        return Util.arrayContains(entries, entry, entries.length);
    }

    public boolean topMatches(ImmutableStack other)
    {
        if(other.size() > size())
            return false;
        int i = other.size() - 1;
        for(int j = size() - 1; i >= 0; j--)
        {
            if(!other.get(i).equals(get(j)))
                return false;
            i--;
        }

        return true;
    }

    public ImmutableStack reverse()
    {
        Object tmpEntries[] = (Object[])new Object[entries.length];
        int i = entries.length - 1;
        for(int j = 0; i >= 0; j++)
        {
            tmpEntries[j] = entries[i];
            i--;
        }

        return new ImmutableStack(tmpEntries);
    }

    public ImmutableStack popAll(ImmutableStack other)
    {
        if(!$assertionsDisabled && !topMatches(other))
        {
            throw new AssertionError();
        } else
        {
            int size = entries.length - other.entries.length;
            Object tmpEntries[] = (Object[])new Object[size];
            System.arraycopy(((Object) (entries)), 0, ((Object) (tmpEntries)), 0, size);
            return new ImmutableStack(tmpEntries);
        }
    }

    public ImmutableStack pushAll(ImmutableStack other)
    {
        int size = entries.length + other.entries.length;
        Object tmpEntries[] = null;
        if(size <= 0x7fffffff)
        {
            tmpEntries = (Object[])new Object[size];
            System.arraycopy(((Object) (entries)), 0, ((Object) (tmpEntries)), 0, entries.length);
            System.arraycopy(((Object) (other.entries)), 0, ((Object) (tmpEntries)), entries.length, other.entries.length);
        } else
        {
            tmpEntries = (Object[])new Object[0x7fffffff];
            int numFromThis = 0x7fffffff - other.entries.length;
            System.arraycopy(((Object) (entries)), entries.length - numFromThis, ((Object) (tmpEntries)), 0, numFromThis);
            System.arraycopy(((Object) (other.entries)), 0, ((Object) (tmpEntries)), numFromThis, other.entries.length);
        }
        return new ImmutableStack(tmpEntries);
    }

    private static final ImmutableStack EMPTY = new ImmutableStack(new Object[0]);
    private static final int MAX_SIZE = 0x7fffffff;
    private final Object entries[];
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/genericutil/ImmutableStack.desiredAssertionStatus();

}
