// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   nonassoc_action.java

package java_cup;


// Referenced classes of package java_cup:
//            parse_action, internal_error

public class nonassoc_action extends parse_action
{

    public nonassoc_action()
        throws internal_error
    {
    }

    public int kind()
    {
        return 3;
    }

    public boolean equals(parse_action other)
    {
        return other != null && other.kind() == 3;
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
        return 0xcafe321;
    }

    public String toString()
    {
        return "NONASSOC";
    }
}
