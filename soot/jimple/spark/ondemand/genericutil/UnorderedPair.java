// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnorderedPair.java

package soot.jimple.spark.ondemand.genericutil;


public class UnorderedPair
{

    public UnorderedPair(Object o1, Object o2)
    {
        this.o1 = o1;
        this.o2 = o2;
    }

    public boolean equals(Object obj)
    {
        if(obj != null && obj.getClass() == soot/jimple/spark/ondemand/genericutil/UnorderedPair)
        {
            UnorderedPair u = (UnorderedPair)obj;
            return u.o1.equals(o1) && u.o2.equals(o2) || u.o1.equals(o2) && u.o2.equals(o1);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return o1.hashCode() + o2.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("{").append(o1.toString()).append(", ").append(o2.toString()).append("}").toString();
    }

    public Object o1;
    public Object o2;
}
