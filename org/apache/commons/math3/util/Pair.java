// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pair.java

package org.apache.commons.math3.util;


public class Pair
{

    public Pair(Object k, Object v)
    {
        key = k;
        value = v;
    }

    public Pair(Pair entry)
    {
        this(entry.getKey(), entry.getValue());
    }

    public Object getKey()
    {
        return key;
    }

    public Object getValue()
    {
        return value;
    }

    public Object getFirst()
    {
        return key;
    }

    public Object getSecond()
    {
        return value;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof Pair))
        {
            return false;
        } else
        {
            Pair oP = (Pair)o;
            return (key != null ? key.equals(oP.key) : oP.key == null) && (value != null ? value.equals(oP.value) : oP.value == null);
        }
    }

    public int hashCode()
    {
        int result = key != null ? key.hashCode() : 0;
        int h = value != null ? value.hashCode() : 0;
        result = 37 * result + h ^ h >>> 16;
        return result;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(getKey()).append(", ").append(getValue()).append("]").toString();
    }

    public static Pair create(Object k, Object v)
    {
        return new Pair(k, v);
    }

    private final Object key;
    private final Object value;
}
