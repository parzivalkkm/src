// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class VolatileFloatRef
    implements Serializable
{

    public VolatileFloatRef(float f)
    {
        elem = f;
    }

    public String toString()
    {
        return Float.toString(elem);
    }

    private static final long serialVersionUID = 0xaf97a4fcb18c77ebL;
    public volatile float elem;
}
