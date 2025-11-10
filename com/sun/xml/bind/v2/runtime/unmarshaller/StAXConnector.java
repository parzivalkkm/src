// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import javax.xml.bind.ValidationEventLocator;
import javax.xml.bind.helpers.ValidationEventLocatorImpl;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            XmlVisitor, UnmarshallingContext, TagName, LocatorEx

abstract class StAXConnector
{
    private final class TagNameImpl extends TagName
    {

        public String getQname()
        {
            return getCurrentQName();
        }

        final StAXConnector this$0;

        private TagNameImpl()
        {
            this$0 = StAXConnector.this;
            super();
        }

    }


    public abstract void bridge()
        throws XMLStreamException;

    protected StAXConnector(XmlVisitor visitor)
    {
        this.visitor = visitor;
        context = visitor.getContext();
        predictor = visitor.getPredictor();
    }

    protected abstract Location getCurrentLocation();

    protected abstract String getCurrentQName();

    protected final void handleStartDocument(NamespaceContext nsc)
        throws SAXException
    {
        visitor.startDocument(new LocatorEx() {

            public ValidationEventLocator getLocation()
            {
                return new ValidationEventLocatorImpl(this);
            }

            public int getColumnNumber()
            {
                return getCurrentLocation().getColumnNumber();
            }

            public int getLineNumber()
            {
                return getCurrentLocation().getLineNumber();
            }

            public String getPublicId()
            {
                return getCurrentLocation().getPublicId();
            }

            public String getSystemId()
            {
                return getCurrentLocation().getSystemId();
            }

            final StAXConnector this$0;

            
            {
                this.this$0 = StAXConnector.this;
                super();
            }
        }
, nsc);
    }

    protected final void handleEndDocument()
        throws SAXException
    {
        visitor.endDocument();
    }

    protected static String fixNull(String s)
    {
        if(s == null)
            return "";
        else
            return s;
    }

    protected final String getQName(String prefix, String localName)
    {
        if(prefix == null || prefix.length() == 0)
            return localName;
        else
            return (new StringBuilder()).append(prefix).append(':').append(localName).toString();
    }

    protected final XmlVisitor visitor;
    protected final UnmarshallingContext context;
    protected final XmlVisitor.TextPredictor predictor;
    protected final TagName tagName = new TagNameImpl();
}
