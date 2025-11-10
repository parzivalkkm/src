// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileBooleanRef
    implements Serializable
{

    public VolatileBooleanRef(boolean flag)
    {
        elem = flag;
    }

    public String toString()
    {
        return String.valueOf(elem);
    }

    private static final long serialVersionUID = 0xb079164584cdba1aL;
    public volatile boolean elem;
}
