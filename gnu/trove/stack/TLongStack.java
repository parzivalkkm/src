// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongStack.java

package gnu.trove.stack;


public interface TLongStack
{

    public abstract long getNoEntryValue();

    public abstract void push(long l);

    public abstract long pop();

    public abstract long peek();

    public abstract int size();

    public abstract void clear();

    public abstract long[] toArray();

    public abstract void toArray(long al[]);
}
