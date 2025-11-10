// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileCharRef
    implements Serializable
{

    public VolatileCharRef(char c)
    {
        elem = c;
    }

    public String toString()
    {
        return Character.toString(elem);
    }

    private static final long serialVersionUID = 0x5ab8da59c7d77546L;
    public volatile char elem;
}
