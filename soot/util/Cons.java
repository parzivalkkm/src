// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cons.java

package soot.util;


public final class Cons
{

    public Cons(Object car, Object cdr)
    {
        this.car = car;
        this.cdr = cdr;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (car != null ? car.hashCode() : 0);
        result = 31 * result + (cdr != null ? cdr.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        Cons other = (Cons)obj;
        if(car == null)
        {
            if(other.car != null)
                return false;
        } else
        if(!car.equals(other.car))
            return false;
        if(cdr == null)
        {
            if(other.cdr != null)
                return false;
        } else
        if(!cdr.equals(other.cdr))
            return false;
        return true;
    }

    public Object car()
    {
        return car;
    }

    public Object cdr()
    {
        return cdr;
    }

    public String toString()
    {
        return (new StringBuilder()).append(car.toString()).append(",").append(cdr.toString()).toString();
    }

    private final Object car;
    private final Object cdr;
}
