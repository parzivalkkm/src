// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForkXmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutputAbstractImpl, XmlOutput, NamespaceContextImpl, Pcdata

public final class ForkXmlOutput extends XmlOutputAbstractImpl
{

    public ForkXmlOutput(XmlOutput lhs, XmlOutput rhs)
    {
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        rhs.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.endDocument(fragment);
        rhs.endDocument(fragment);
    }

    public void beginStartTag(Name name)
        throws IOException, XMLStreamException
    {
        lhs.beginStartTag(name);
        rhs.beginStartTag(name);
    }

    public void attribute(Name name, String value)
        throws IOException, XMLStreamException
    {
        lhs.attribute(name, value);
        rhs.attribute(name, value);
    }

    public void endTag(Name name)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.endTag(name);
        rhs.endTag(name);
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException, XMLStreamException
    {
        lhs.beginStartTag(prefix, localName);
        rhs.beginStartTag(prefix, localName);
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException, XMLStreamException
    {
        lhs.attribute(prefix, localName, value);
        rhs.attribute(prefix, localName, value);
    }

    public void endStartTag()
        throws IOException, SAXException
    {
        lhs.endStartTag();
        rhs.endStartTag();
    }

    public void endTag(int prefix, String localName)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.endTag(prefix, localName);
        rhs.endTag(prefix, localName);
    }

    public void text(String value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.text(value, needsSeparatingWhitespace);
        rhs.text(value, needsSeparatingWhitespace);
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws IOException, SAXException, XMLStreamException
    {
        lhs.text(value, needsSeparatingWhitespace);
        rhs.text(value, needsSeparatingWhitespace);
    }

    private final XmlOutput lhs;
    private final XmlOutput rhs;
}
