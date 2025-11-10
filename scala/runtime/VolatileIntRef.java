// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileIntRef
    implements Serializable
{

    public VolatileIntRef(int i)
    {
        elem = i;
    }

    public String toString()
    {
        return Integer.toString(elem);
    }

    private static final long serialVersionUID = 0x14a7236821fa7b38L;
    public volatile int elem;
}
