// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutablePair.java

package soot.jimple.spark.ondemand.genericutil;


public class MutablePair
{

    public MutablePair(Object o1, Object o2)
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
        if(other instanceof MutablePair)
        {
            MutablePair p = (MutablePair)other;
            return o1.equals(p.o1) && o2.equals(p.o2);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("Pair ").append(o1).append(",").append(o2).toString();
    }

    public Object getO1()
    {
        return o1;
    }

    public Object getO2()
    {
        return o2;
    }

    public void setO1(Object o1)
    {
        this.o1 = o1;
    }

    public void setO2(Object o2)
    {
        this.o2 = o2;
    }

    private Object o1;
    private Object o2;
}
