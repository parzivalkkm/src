// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharStack.java

package gnu.trove.stack;


public interface TCharStack
{

    public abstract char getNoEntryValue();

    public abstract void push(char c);

    public abstract char pop();

    public abstract char peek();

    public abstract int size();

    public abstract void clear();

    public abstract char[] toArray();

    public abstract void toArray(char ac[]);
}
