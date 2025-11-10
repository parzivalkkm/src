// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parse_action.java

package java_cup;


public class parse_action
{

    public parse_action()
    {
    }

    public int kind()
    {
        return 0;
    }

    public boolean equals(parse_action other)
    {
        return other != null && other.kind() == 0;
    }

    public boolean equals(Object other)
    {
        if(other instanceof parse_action)
            return equals((parse_action)other);
        else
            return false;
    }

    public int hashCode()
    {
        return 0xcafe123;
    }

    public String toString()
    {
        return "ERROR";
    }

    public static final int ERROR = 0;
    public static final int SHIFT = 1;
    public static final int REDUCE = 2;
    public static final int NONASSOC = 3;
}
