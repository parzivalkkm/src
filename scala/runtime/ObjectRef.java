// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public class ObjectRef
    implements Serializable
{

    public ObjectRef(Object obj)
    {
        elem = obj;
    }

    public String toString()
    {
        return String.valueOf(elem);
    }

    private static final long serialVersionUID = 0x825397384fbb141dL;
    public Object elem;
}
