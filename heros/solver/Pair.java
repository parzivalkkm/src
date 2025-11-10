// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pair.java

package heros.solver;


public class Pair
{

    public Pair()
    {
        hashCode = 0;
        o1 = null;
        o2 = null;
    }

    public Pair(Object o1, Object o2)
    {
        hashCode = 0;
        this.o1 = o1;
        this.o2 = o2;
    }

    public int hashCode()
    {
        if(hashCode != 0)
        {
            return hashCode;
        } else
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (o1 != null ? o1.hashCode() : 0);
            result = 31 * result + (o2 != null ? o2.hashCode() : 0);
            hashCode = result;
            return hashCode;
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        Pair other = (Pair)obj;
        if(o1 == null)
        {
            if(other.o1 != null)
                return false;
        } else
        if(!o1.equals(other.o1))
            return false;
        if(o2 == null)
        {
            if(other.o2 != null)
                return false;
        } else
        if(!o2.equals(other.o2))
            return false;
        return true;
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

    public void setO1(Object no1)
    {
        o1 = no1;
        hashCode = 0;
    }

    public void setO2(Object no2)
    {
        o2 = no2;
        hashCode = 0;
    }

    public void setPair(Object no1, Object no2)
    {
        o1 = no1;
        o2 = no2;
        hashCode = 0;
    }

    protected Object o1;
    protected Object o2;
    protected int hashCode;
}
