// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterningXmlVisitor.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import javax.xml.namespace.NamespaceContext;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            XmlVisitor, TagName, LocatorEx, UnmarshallingContext

public final class InterningXmlVisitor
    implements XmlVisitor
{
    private static class AttributesImpl
        implements Attributes
    {

        void setAttributes(Attributes att)
        {
            core = att;
        }

        public int getIndex(String qName)
        {
            return core.getIndex(qName);
        }

        public int getIndex(String uri, String localName)
        {
            return core.getIndex(uri, localName);
        }

        public int getLength()
        {
            return core.getLength();
        }

        public String getLocalName(int index)
        {
            return InterningXmlVisitor.intern(core.getLocalName(index));
        }

        public String getQName(int index)
        {
            return InterningXmlVisitor.intern(core.getQName(index));
        }

        public String getType(int index)
        {
            return InterningXmlVisitor.intern(core.getType(index));
        }

        public String getType(String qName)
        {
            return InterningXmlVisitor.intern(core.getType(qName));
        }

        public String getType(String uri, String localName)
        {
            return InterningXmlVisitor.intern(core.getType(uri, localName));
        }

        public String getURI(int index)
        {
            return InterningXmlVisitor.intern(core.getURI(index));
        }

        public String getValue(int index)
        {
            return core.getValue(index);
        }

        public String getValue(String qName)
        {
            return core.getValue(qName);
        }

        public String getValue(String uri, String localName)
        {
            return core.getValue(uri, localName);
        }

        private Attributes core;

        private AttributesImpl()
        {
        }

    }


    public InterningXmlVisitor(XmlVisitor next)
    {
        this.next = next;
    }

    public void startDocument(LocatorEx locator, NamespaceContext nsContext)
        throws SAXException
    {
        next.startDocument(locator, nsContext);
    }

    public void endDocument()
        throws SAXException
    {
        next.endDocument();
    }

    public void startElement(TagName tagName)
        throws SAXException
    {
        attributes.setAttributes(tagName.atts);
        tagName.atts = attributes;
        tagName.uri = intern(tagName.uri);
        tagName.local = intern(tagName.local);
        next.startElement(tagName);
    }

    public void endElement(TagName tagName)
        throws SAXException
    {
        tagName.uri = intern(tagName.uri);
        tagName.local = intern(tagName.local);
        next.endElement(tagName);
    }

    public void startPrefixMapping(String prefix, String nsUri)
        throws SAXException
    {
        next.startPrefixMapping(intern(prefix), intern(nsUri));
    }

    public void endPrefixMapping(String prefix)
        throws SAXException
    {
        next.endPrefixMapping(intern(prefix));
    }

    public void text(CharSequence pcdata)
        throws SAXException
    {
        next.text(pcdata);
    }

    public UnmarshallingContext getContext()
    {
        return next.getContext();
    }

    public XmlVisitor.TextPredictor getPredictor()
    {
        return next.getPredictor();
    }

    private static String intern(String s)
    {
        if(s == null)
            return null;
        else
            return s.intern();
    }

    private final XmlVisitor next;
    private final AttributesImpl attributes = new AttributesImpl();

}
