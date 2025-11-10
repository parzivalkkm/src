// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaxSerializer.java

package com.sun.xml.txw2.output;

import com.sun.xml.txw2.TxwException;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package com.sun.xml.txw2.output:
//            IndentingXMLStreamWriter, XmlSerializer

public class StaxSerializer
    implements XmlSerializer
{

    public StaxSerializer(XMLStreamWriter writer)
    {
        this(writer, true);
    }

    public StaxSerializer(XMLStreamWriter writer, boolean indenting)
    {
        if(indenting)
            writer = new IndentingXMLStreamWriter(writer);
        out = writer;
    }

    public void startDocument()
    {
        try
        {
            out.writeStartDocument();
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void beginStartTag(String uri, String localName, String prefix)
    {
        try
        {
            out.writeStartElement(prefix, localName, uri);
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void writeAttribute(String uri, String localName, String prefix, StringBuilder value)
    {
        try
        {
            out.writeAttribute(prefix, uri, localName, value.toString());
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void writeXmlns(String prefix, String uri)
    {
        try
        {
            if(prefix.length() == 0)
                out.setDefaultNamespace(uri);
            else
                out.setPrefix(prefix, uri);
            out.writeNamespace(prefix, uri);
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void endStartTag(String s, String s1, String s2)
    {
    }

    public void endTag()
    {
        try
        {
            out.writeEndElement();
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void text(StringBuilder text)
    {
        try
        {
            out.writeCharacters(text.toString());
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void cdata(StringBuilder text)
    {
        try
        {
            out.writeCData(text.toString());
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void comment(StringBuilder comment)
    {
        try
        {
            out.writeComment(comment.toString());
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void endDocument()
    {
        try
        {
            out.writeEndDocument();
            out.flush();
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    public void flush()
    {
        try
        {
            out.flush();
        }
        catch(XMLStreamException e)
        {
            throw new TxwException(e);
        }
    }

    private final XMLStreamWriter out;
}
