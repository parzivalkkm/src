// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pair.java

package jas;


public class Pair
{

    public Pair()
    {
        o1 = null;
        o2 = null;
    }

    public Pair(Object o1, Object o2)
    {
        this.o1 = o1;
        this.o2 = o2;
    }

    public int hashCode()
    {
        return o1.hashCode() + o2.hashCode();
    }

    public boolean equals(Object other)
    {
        if(other instanceof Pair)
        {
            Pair p = (Pair)other;
            return o1.equals(p.o1) && o2.equals(p.o2);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(o1).append(",").append(o2).append(">").toString();
    }

    public Object getO1()
    {
        return o1;
    }

    public Object getO2()
    {
        return o2;
    }

    protected Object o1;
    protected Object o2;
}
