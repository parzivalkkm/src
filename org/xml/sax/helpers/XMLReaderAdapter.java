// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.IOException;
import java.util.Locale;
import org.xml.sax.*;

// Referenced classes of package org.xml.sax.helpers:
//            XMLReaderFactory

public class XMLReaderAdapter
    implements Parser, ContentHandler
{
    final class AttributesAdapter
        implements AttributeList
    {

        void setAttributes(Attributes attributes1)
        {
            attributes = attributes1;
        }

        public int getLength()
        {
            return attributes.getLength();
        }

        public String getName(int i)
        {
            return attributes.getQName(i);
        }

        public String getType(int i)
        {
            return attributes.getType(i);
        }

        public String getValue(int i)
        {
            return attributes.getValue(i);
        }

        public String getType(String s)
        {
            return attributes.getType(s);
        }

        public String getValue(String s)
        {
            return attributes.getValue(s);
        }

        private Attributes attributes;

        AttributesAdapter()
        {
        }
    }


    public XMLReaderAdapter()
        throws SAXException
    {
        setup(XMLReaderFactory.createXMLReader());
    }

    public XMLReaderAdapter(XMLReader xmlreader)
    {
        setup(xmlreader);
    }

    private void setup(XMLReader xmlreader)
    {
        if(xmlreader == null)
        {
            throw new NullPointerException("XMLReader must not be null");
        } else
        {
            xmlReader = xmlreader;
            qAtts = new AttributesAdapter();
            return;
        }
    }

    public void setLocale(Locale locale)
        throws SAXException
    {
        throw new SAXNotSupportedException("setLocale not supported");
    }

    public void setEntityResolver(EntityResolver entityresolver)
    {
        xmlReader.setEntityResolver(entityresolver);
    }

    public void setDTDHandler(DTDHandler dtdhandler)
    {
        xmlReader.setDTDHandler(dtdhandler);
    }

    public void setDocumentHandler(DocumentHandler documenthandler)
    {
        documentHandler = documenthandler;
    }

    public void setErrorHandler(ErrorHandler errorhandler)
    {
        xmlReader.setErrorHandler(errorhandler);
    }

    public void parse(String s)
        throws IOException, SAXException
    {
        parse(new InputSource(s));
    }

    public void parse(InputSource inputsource)
        throws IOException, SAXException
    {
        setupXMLReader();
        xmlReader.parse(inputsource);
    }

    private void setupXMLReader()
        throws SAXException
    {
        xmlReader.setFeature("http://xml.org/sax/features/namespace-prefixes", true);
        try
        {
            xmlReader.setFeature("http://xml.org/sax/features/namespaces", false);
        }
        catch(SAXException saxexception) { }
        xmlReader.setContentHandler(this);
    }

    public void setDocumentLocator(Locator locator)
    {
        if(documentHandler != null)
            documentHandler.setDocumentLocator(locator);
    }

    public void startDocument()
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.startDocument();
    }

    public void endDocument()
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.endDocument();
    }

    public void startPrefixMapping(String s, String s1)
    {
    }

    public void endPrefixMapping(String s)
    {
    }

    public void startElement(String s, String s1, String s2, Attributes attributes)
        throws SAXException
    {
        if(documentHandler != null)
        {
            qAtts.setAttributes(attributes);
            documentHandler.startElement(s2, qAtts);
        }
    }

    public void endElement(String s, String s1, String s2)
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.endElement(s2);
    }

    public void characters(char ac[], int i, int j)
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.characters(ac, i, j);
    }

    public void ignorableWhitespace(char ac[], int i, int j)
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.ignorableWhitespace(ac, i, j);
    }

    public void processingInstruction(String s, String s1)
        throws SAXException
    {
        if(documentHandler != null)
            documentHandler.processingInstruction(s, s1);
    }

    public void skippedEntity(String s)
        throws SAXException
    {
    }

    XMLReader xmlReader;
    DocumentHandler documentHandler;
    AttributesAdapter qAtts;
}
