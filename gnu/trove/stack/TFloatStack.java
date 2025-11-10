// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatStack.java

package gnu.trove.stack;


public interface TFloatStack
{

    public abstract float getNoEntryValue();

    public abstract void push(float f);

    public abstract float pop();

    public abstract float peek();

    public abstract int size();

    public abstract void clear();

    public abstract float[] toArray();

    public abstract void toArray(float af[]);
}
