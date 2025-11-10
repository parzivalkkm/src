// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlOutputAbstractImpl.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutput, NamespaceContextImpl

public abstract class XmlOutputAbstractImpl
    implements XmlOutput
{

    public XmlOutputAbstractImpl()
    {
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        this.nsUriIndex2prefixIndex = nsUriIndex2prefixIndex;
        this.nsContext = nsContext;
        this.serializer = serializer;
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        serializer = null;
    }

    public void beginStartTag(Name name)
        throws IOException, XMLStreamException
    {
        beginStartTag(nsUriIndex2prefixIndex[name.nsUriIndex], name.localName);
    }

    public abstract void beginStartTag(int i, String s)
        throws IOException, XMLStreamException;

    public void attribute(Name name, String value)
        throws IOException, XMLStreamException
    {
        short idx = name.nsUriIndex;
        if(idx == -1)
            attribute(-1, name.localName, value);
        else
            attribute(nsUriIndex2prefixIndex[idx], name.localName, value);
    }

    public abstract void attribute(int i, String s, String s1)
        throws IOException, XMLStreamException;

    public abstract void endStartTag()
        throws IOException, SAXException;

    public void endTag(Name name)
        throws IOException, SAXException, XMLStreamException
    {
        endTag(nsUriIndex2prefixIndex[name.nsUriIndex], name.localName);
    }

    public abstract void endTag(int i, String s)
        throws IOException, SAXException, XMLStreamException;

    protected int nsUriIndex2prefixIndex[];
    protected NamespaceContextImpl nsContext;
    protected XMLSerializer serializer;
}
