// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TXWSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.txw2.output:
//            XmlSerializer

public final class TXWSerializer
    implements XmlSerializer
{

    public TXWSerializer(TypedXmlWriter txw)
    {
        this.txw = txw;
    }

    public void startDocument()
    {
        throw new UnsupportedOperationException();
    }

    public void endDocument()
    {
        throw new UnsupportedOperationException();
    }

    public void beginStartTag(String uri, String localName, String prefix)
    {
        throw new UnsupportedOperationException();
    }

    public void writeAttribute(String uri, String localName, String prefix, StringBuilder value)
    {
        throw new UnsupportedOperationException();
    }

    public void writeXmlns(String prefix, String uri)
    {
        throw new UnsupportedOperationException();
    }

    public void endStartTag(String uri, String localName, String prefix)
    {
        throw new UnsupportedOperationException();
    }

    public void endTag()
    {
        throw new UnsupportedOperationException();
    }

    public void text(StringBuilder text)
    {
        throw new UnsupportedOperationException();
    }

    public void cdata(StringBuilder text)
    {
        throw new UnsupportedOperationException();
    }

    public void comment(StringBuilder comment)
    {
        throw new UnsupportedOperationException();
    }

    public void flush()
    {
        throw new UnsupportedOperationException();
    }

    public final TypedXmlWriter txw;
}
