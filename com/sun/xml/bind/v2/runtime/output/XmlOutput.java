// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            NamespaceContextImpl, Pcdata

public interface XmlOutput
{

    public abstract void startDocument(XMLSerializer xmlserializer, boolean flag, int ai[], NamespaceContextImpl namespacecontextimpl)
        throws IOException, SAXException, XMLStreamException;

    public abstract void endDocument(boolean flag)
        throws IOException, SAXException, XMLStreamException;

    public abstract void beginStartTag(Name name)
        throws IOException, XMLStreamException;

    public abstract void beginStartTag(int i, String s)
        throws IOException, XMLStreamException;

    public abstract void attribute(Name name, String s)
        throws IOException, XMLStreamException;

    public abstract void attribute(int i, String s, String s1)
        throws IOException, XMLStreamException;

    public abstract void endStartTag()
        throws IOException, SAXException;

    public abstract void endTag(Name name)
        throws IOException, SAXException, XMLStreamException;

    public abstract void endTag(int i, String s)
        throws IOException, SAXException, XMLStreamException;

    public abstract void text(String s, boolean flag)
        throws IOException, SAXException, XMLStreamException;

    public abstract void text(Pcdata pcdata, boolean flag)
        throws IOException, SAXException, XMLStreamException;
}
