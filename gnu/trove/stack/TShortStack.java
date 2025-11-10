// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortStack.java

package gnu.trove.stack;


public interface TShortStack
{

    public abstract short getNoEntryValue();

    public abstract void push(short word0);

    public abstract short pop();

    public abstract short peek();

    public abstract int size();

    public abstract void clear();

    public abstract short[] toArray();

    public abstract void toArray(short aword0[]);
}
