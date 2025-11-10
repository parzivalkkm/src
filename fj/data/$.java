// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   $.java

package fj.data;

import fj.P1;

public final class $ extends P1
{

    private $(Object b)
    {
        this.b = b;
    }

    /**
     * @deprecated Method _ is deprecated
     */

    public static $ _(Object b)
    {
        return constant(b);
    }

    public static $ __(Object b)
    {
        return constant(b);
    }

    public static $ constant(Object b)
    {
        return new $(b);
    }

    public Object _1()
    {
        return b;
    }

    private final Object b;
}
