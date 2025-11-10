// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleStack.java

package gnu.trove.stack;


public interface TDoubleStack
{

    public abstract double getNoEntryValue();

    public abstract void push(double d);

    public abstract double pop();

    public abstract double peek();

    public abstract int size();

    public abstract void clear();

    public abstract double[] toArray();

    public abstract void toArray(double ad[]);
}
