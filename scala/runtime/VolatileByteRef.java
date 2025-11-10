// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileByteRef
    implements Serializable
{

    public VolatileByteRef(byte byte0)
    {
        elem = byte0;
    }

    public String toString()
    {
        return Byte.toString(elem);
    }

    private static final long serialVersionUID = 0xfe9a5bf6414b5270L;
    public volatile byte elem;
}
