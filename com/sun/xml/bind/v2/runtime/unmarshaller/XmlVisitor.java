// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlVisitor.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import javax.xml.namespace.NamespaceContext;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            LocatorEx, TagName, UnmarshallingContext

public interface XmlVisitor
{
    public static interface TextPredictor
    {

        public abstract boolean expectText();
    }


    public abstract void startDocument(LocatorEx locatorex, NamespaceContext namespacecontext)
        throws SAXException;

    public abstract void endDocument()
        throws SAXException;

    public abstract void startElement(TagName tagname)
        throws SAXException;

    public abstract void endElement(TagName tagname)
        throws SAXException;

    public abstract void startPrefixMapping(String s, String s1)
        throws SAXException;

    public abstract void endPrefixMapping(String s)
        throws SAXException;

    public abstract void text(CharSequence charsequence)
        throws SAXException;

    public abstract UnmarshallingContext getContext();

    public abstract TextPredictor getPredictor();
}
