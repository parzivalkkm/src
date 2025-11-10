// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


public final class Handle
{

    /**
     * @deprecated Method Handle is deprecated
     */

    public Handle(int i, String s, String s1, String s2)
    {
        this(i, s, s1, s2, i == 9);
    }

    public Handle(int i, String s, String s1, String s2, boolean flag)
    {
        a = i;
        b = s;
        c = s1;
        d = s2;
        e = flag;
    }

    public int getTag()
    {
        return a;
    }

    public String getOwner()
    {
        return b;
    }

    public String getName()
    {
        return c;
    }

    public String getDesc()
    {
        return d;
    }

    public boolean isInterface()
    {
        return e;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Handle))
        {
            return false;
        } else
        {
            Handle handle = (Handle)obj;
            return a == handle.a && e == handle.e && b.equals(handle.b) && c.equals(handle.c) && d.equals(handle.d);
        }
    }

    public int hashCode()
    {
        return a + (e ? 64 : 0) + b.hashCode() * c.hashCode() * d.hashCode();
    }

    public String toString()
    {
        return b + '.' + c + d + " (" + a + (e ? " itf" : "") + ')';
    }

    final int a;
    final String b;
    final String c;
    final String d;
    final boolean e;
}
