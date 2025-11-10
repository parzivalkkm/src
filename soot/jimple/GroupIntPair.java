// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GroupIntPair.java

package soot.jimple;


public class GroupIntPair
{

    public GroupIntPair(Object group, int x)
    {
        this.group = group;
        this.x = x;
    }

    public boolean equals(Object other)
    {
        if(other instanceof GroupIntPair)
        {
            GroupIntPair cast = (GroupIntPair)other;
            return cast.group.equals(group) && cast.x == x;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return group.hashCode() + 1013 * x;
    }

    public String toString()
    {
        return (new StringBuilder()).append(group).append(": ").append(x).toString();
    }

    public final Object group;
    public final int x;
}
