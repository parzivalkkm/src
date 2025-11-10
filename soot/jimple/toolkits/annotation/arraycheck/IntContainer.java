// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntContainer.java

package soot.jimple.toolkits.annotation.arraycheck;


class IntContainer
{

    public IntContainer(int v)
    {
        value = v;
    }

    public static IntContainer v(int v)
    {
        if(v >= -50 && v <= 49)
            return pool[v + 50];
        else
            return new IntContainer(v);
    }

    public IntContainer dup()
    {
        return new IntContainer(value);
    }

    public int hashCode()
    {
        return value;
    }

    public boolean equals(Object other)
    {
        if(other instanceof IntContainer)
            return ((IntContainer)other).value == value;
        else
            return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(value).toString();
    }

    static IntContainer pool[];
    int value;

    static 
    {
        pool = new IntContainer[100];
        for(int i = 0; i < 100; i++)
            pool[i] = new IntContainer(i - 50);

    }
}
