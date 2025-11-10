// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEventWriterOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import javax.xml.stream.*;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.Characters;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutputAbstractImpl, NamespaceContextImpl, Pcdata

public class XMLEventWriterOutput extends XmlOutputAbstractImpl
{

    public XMLEventWriterOutput(XMLEventWriter out)
    {
        this.out = out;
        sp = ef.createCharacters(" ");
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        super.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        if(!fragment)
            out.add(ef.createStartDocument());
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        if(!fragment)
        {
            out.add(ef.createEndDocument());
            out.flush();
        }
        super.endDocument(fragment);
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException, XMLStreamException
    {
        out.add(ef.createStartElement(nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix), localName));
        NamespaceContextImpl.Element nse = nsContext.getCurrent();
        if(nse.count() > 0)
        {
            for(int i = nse.count() - 1; i >= 0; i--)
            {
                String uri = nse.getNsUri(i);
                if(uri.length() != 0 || nse.getBase() != 1)
                    out.add(ef.createNamespace(nse.getPrefix(i), uri));
            }

        }
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException, XMLStreamException
    {
        Attribute att;
        if(prefix == -1)
            att = ef.createAttribute(localName, value);
        else
            att = ef.createAttribute(nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix), localName, value);
        out.add(att);
    }

    public void endStartTag()
        throws IOException, SAXException
    {
    }

    public void endTag(int prefix, String localName)
        throws IOException, SAXException, XMLStreamException
    {
        out.add(ef.createEndElement(nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix), localName));
    }

    public void text(String value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        if(needsSeparatingWhitespace)
            out.add(sp);
        out.add(ef.createCharacters(value));
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        text(value.toString(), needsSeparatingWhitespace);
    }

    private final XMLEventWriter out;
    private final XMLEventFactory ef = XMLEventFactory.newInstance();
    private final Characters sp;
}
