// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAX2StAXWriter.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.QualifiedName;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class SAX2StAXWriter extends DefaultHandler
    implements LexicalHandler
{

    public SAX2StAXWriter(XMLStreamWriter writer)
    {
        _namespaces = new ArrayList();
        _writer = writer;
    }

    public XMLStreamWriter getWriter()
    {
        return _writer;
    }

    public void startDocument()
        throws SAXException
    {
        try
        {
            _writer.writeStartDocument();
        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void endDocument()
        throws SAXException
    {
        try
        {
            _writer.writeEndDocument();
            _writer.flush();
        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            _writer.writeCharacters(ch, start, length);
        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        try
        {
            int k = qName.indexOf(':');
            String prefix = k <= 0 ? "" : qName.substring(0, k);
            _writer.writeStartElement(prefix, localName, namespaceURI);
            int length = _namespaces.size();
            for(int i = 0; i < length; i++)
            {
                QualifiedName nsh = (QualifiedName)_namespaces.get(i);
                _writer.writeNamespace(nsh.prefix, nsh.namespaceName);
            }

            _namespaces.clear();
            length = atts.getLength();
            for(int i = 0; i < length; i++)
                _writer.writeAttribute(atts.getURI(i), atts.getLocalName(i), atts.getValue(i));

        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void endElement(String namespaceURI, String localName, String qName)
        throws SAXException
    {
        try
        {
            _writer.writeEndElement();
        }
        catch(XMLStreamException e)
        {
            logger.log(Level.FINE, "Exception on endElement", e);
            throw new SAXException(e);
        }
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        _namespaces.add(new QualifiedName(prefix, uri));
    }

    public void endPrefixMapping(String s)
        throws SAXException
    {
    }

    public void ignorableWhitespace(char ch[], int start, int length)
        throws SAXException
    {
        characters(ch, start, length);
    }

    public void processingInstruction(String target, String data)
        throws SAXException
    {
        try
        {
            _writer.writeProcessingInstruction(target, data);
        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void setDocumentLocator(Locator locator1)
    {
    }

    public void skippedEntity(String s)
        throws SAXException
    {
    }

    public void comment(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            _writer.writeComment(new String(ch, start, length));
        }
        catch(XMLStreamException e)
        {
            throw new SAXException(e);
        }
    }

    public void endCDATA()
        throws SAXException
    {
    }

    public void endDTD()
        throws SAXException
    {
    }

    public void endEntity(String s)
        throws SAXException
    {
    }

    public void startCDATA()
        throws SAXException
    {
    }

    public void startDTD(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void startEntity(String s)
        throws SAXException
    {
    }

    private static final Logger logger = Logger.getLogger(com/sun/xml/fastinfoset/tools/SAX2StAXWriter.getName());
    XMLStreamWriter _writer;
    ArrayList _namespaces;

}
