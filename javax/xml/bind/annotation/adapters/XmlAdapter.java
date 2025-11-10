// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAdapter.java

package javax.xml.bind.annotation.adapters;


public abstract class XmlAdapter
{

    protected XmlAdapter()
    {
    }

    public abstract Object unmarshal(Object obj)
        throws Exception;

    public abstract Object marshal(Object obj)
        throws Exception;
}
