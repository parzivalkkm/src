// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RawAccessor.java

package com.sun.xml.bind.api;


// Referenced classes of package com.sun.xml.bind.api:
//            AccessorException

public abstract class RawAccessor
{

    public RawAccessor()
    {
    }

    public abstract Object get(Object obj)
        throws AccessorException;

    public abstract void set(Object obj, Object obj1)
        throws AccessorException;
}
