// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TXWResult.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.transform.Result;

public class TXWResult
    implements Result
{

    public TXWResult(TypedXmlWriter writer)
    {
        this.writer = writer;
    }

    public TypedXmlWriter getWriter()
    {
        return writer;
    }

    public void setWriter(TypedXmlWriter writer)
    {
        this.writer = writer;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public void setSystemId(String systemId)
    {
        this.systemId = systemId;
    }

    private String systemId;
    private TypedXmlWriter writer;
}
