// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntStack.java

package gnu.trove.stack;


public interface TIntStack
{

    public abstract int getNoEntryValue();

    public abstract void push(int i);

    public abstract int pop();

    public abstract int peek();

    public abstract int size();

    public abstract void clear();

    public abstract int[] toArray();

    public abstract void toArray(int ai[]);
}
