// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwaRefAdapterMarker.java

package com.sun.xml.bind.v2.runtime;

import javax.activation.DataHandler;
import javax.xml.bind.annotation.adapters.XmlAdapter;

public class SwaRefAdapterMarker extends XmlAdapter
{

    public SwaRefAdapterMarker()
    {
    }

    public DataHandler unmarshal(String v)
        throws Exception
    {
        throw new IllegalStateException("Not implemented");
    }

    public String marshal(DataHandler v)
        throws Exception
    {
        throw new IllegalStateException("Not implemented");
    }

    public volatile Object marshal(Object obj)
        throws Exception
    {
        return marshal((DataHandler)obj);
    }

    public volatile Object unmarshal(Object obj)
        throws Exception
    {
        return unmarshal((String)obj);
    }
}
