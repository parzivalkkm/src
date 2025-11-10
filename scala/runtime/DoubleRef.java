// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class DoubleRef
    implements Serializable
{

    public DoubleRef(double d)
    {
        elem = d;
    }

    public String toString()
    {
        return Double.toString(elem);
    }

    private static final long serialVersionUID = 0x733f29bc7a1addeeL;
    public double elem;
}
