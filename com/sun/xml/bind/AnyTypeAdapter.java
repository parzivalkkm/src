// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnyTypeAdapter.java

package com.sun.xml.bind;

import javax.xml.bind.annotation.adapters.XmlAdapter;

public final class AnyTypeAdapter extends XmlAdapter
{

    public AnyTypeAdapter()
    {
    }

    public Object unmarshal(Object v)
    {
        return v;
    }

    public Object marshal(Object v)
    {
        return v;
    }
}
