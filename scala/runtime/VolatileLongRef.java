// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileLongRef
    implements Serializable
{

    public VolatileLongRef(long l)
    {
        elem = l;
    }

    public String toString()
    {
        return Long.toString(elem);
    }

    private static final long serialVersionUID = 0xce7c614d4fc15385L;
    public volatile long elem;
}
