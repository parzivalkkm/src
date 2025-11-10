// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberedString.java

package soot.util;


// Referenced classes of package soot.util:
//            Numberable

public final class NumberedString
    implements Numberable
{

    public NumberedString(String s)
    {
        this.s = s;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public final int getNumber()
    {
        return number;
    }

    public final String toString()
    {
        return getString();
    }

    public final String getString()
    {
        if(number == 0)
            throw new RuntimeException("oops");
        else
            return s;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + number;
        result = 31 * result + (s != null ? s.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        NumberedString other = (NumberedString)obj;
        if(number != other.number)
            return false;
        if(s == null)
            return other.s == null;
        else
            return s.equals(other.s);
    }

    private final String s;
    private volatile int number;
}
