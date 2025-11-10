// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmarshallerChain.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.runtime.JAXBContextImpl;

public final class UnmarshallerChain
{

    public UnmarshallerChain(JAXBContextImpl context)
    {
        offset = 0;
        this.context = context;
    }

    public int allocateOffset()
    {
        return offset++;
    }

    public int getScopeSize()
    {
        return offset;
    }

    private int offset;
    public final JAXBContextImpl context;
}
