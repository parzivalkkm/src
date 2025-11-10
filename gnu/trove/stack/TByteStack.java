// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteStack.java

package gnu.trove.stack;


public interface TByteStack
{

    public abstract byte getNoEntryValue();

    public abstract void push(byte byte0);

    public abstract byte pop();

    public abstract byte peek();

    public abstract int size();

    public abstract void clear();

    public abstract byte[] toArray();

    public abstract void toArray(byte abyte0[]);
}
