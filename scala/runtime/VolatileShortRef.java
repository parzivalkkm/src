// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileShortRef
    implements Serializable
{

    public VolatileShortRef(short word0)
    {
        elem = word0;
    }

    public String toString()
    {
        return Short.toString(elem);
    }

    private static final long serialVersionUID = 0x3a8aea010d8c8bb9L;
    public volatile short elem;
}
