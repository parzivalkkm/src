// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByReferenceBoolean.java

package soot.jimple.infoflow.util;


public class ByReferenceBoolean
{

    public ByReferenceBoolean()
    {
        value = false;
    }

    public ByReferenceBoolean(boolean initialValue)
    {
        value = initialValue;
    }

    public ByReferenceBoolean and(boolean b)
    {
        value &= b;
        return this;
    }

    public ByReferenceBoolean or(boolean b)
    {
        value |= b;
        return this;
    }

    public ByReferenceBoolean xor(boolean b)
    {
        value ^= b;
        return this;
    }

    public String toString()
    {
        return String.valueOf(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (value ? 1231 : '\u04D5');
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        ByReferenceBoolean other = (ByReferenceBoolean)obj;
        return value == other.value;
    }

    public boolean value;
}
