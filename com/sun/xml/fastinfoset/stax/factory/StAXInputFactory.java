// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXInputFactory.java

package com.sun.xml.fastinfoset.stax.factory;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.stax.StAXDocumentParser;
import com.sun.xml.fastinfoset.stax.StAXManager;
import com.sun.xml.fastinfoset.stax.events.StAXEventReader;
import com.sun.xml.fastinfoset.stax.events.StAXFilteredEvent;
import com.sun.xml.fastinfoset.stax.util.StAXFilteredParser;
import com.sun.xml.fastinfoset.tools.XML_SAX_FI;
import java.io.*;
import javax.xml.stream.*;
import javax.xml.stream.util.XMLEventAllocator;
import javax.xml.transform.Source;

public class StAXInputFactory extends XMLInputFactory
{

    public StAXInputFactory()
    {
        _manager = new StAXManager(1);
    }

    public static XMLInputFactory newInstance()
    {
        return XMLInputFactory.newInstance();
    }

    public XMLStreamReader createXMLStreamReader(Reader xmlfile)
        throws XMLStreamException
    {
        return getXMLStreamReader(xmlfile);
    }

    public XMLStreamReader createXMLStreamReader(InputStream s)
        throws XMLStreamException
    {
        return new StAXDocumentParser(s, _manager);
    }

    public XMLStreamReader createXMLStreamReader(String systemId, Reader xmlfile)
        throws XMLStreamException
    {
        return getXMLStreamReader(xmlfile);
    }

    public XMLStreamReader createXMLStreamReader(Source source)
        throws XMLStreamException
    {
        return null;
    }

    public XMLStreamReader createXMLStreamReader(String systemId, InputStream inputstream)
        throws XMLStreamException
    {
        return createXMLStreamReader(inputstream);
    }

    public XMLStreamReader createXMLStreamReader(InputStream inputstream, String encoding)
        throws XMLStreamException
    {
        return createXMLStreamReader(inputstream);
    }

    XMLStreamReader getXMLStreamReader(String systemId, InputStream inputstream, String encoding)
        throws XMLStreamException
    {
        return createXMLStreamReader(inputstream);
    }

    XMLStreamReader getXMLStreamReader(Reader xmlfile)
        throws XMLStreamException
    {
        ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedStream = new BufferedOutputStream(byteStream);
        StAXDocumentParser sr = null;
        try
        {
            XML_SAX_FI convertor = new XML_SAX_FI();
            convertor.convert(xmlfile, bufferedStream);
            ByteArrayInputStream byteInputStream = new ByteArrayInputStream(byteStream.toByteArray());
            InputStream document = new BufferedInputStream(byteInputStream);
            sr = new StAXDocumentParser();
            sr.setInputStream(document);
            sr.setManager(_manager);
            return sr;
        }
        catch(Exception e)
        {
            return null;
        }
    }

    public XMLEventReader createXMLEventReader(InputStream inputstream)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(inputstream));
    }

    public XMLEventReader createXMLEventReader(Reader reader)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(reader));
    }

    public XMLEventReader createXMLEventReader(Source source)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(source));
    }

    public XMLEventReader createXMLEventReader(String systemId, InputStream inputstream)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(systemId, inputstream));
    }

    public XMLEventReader createXMLEventReader(InputStream stream, String encoding)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(stream, encoding));
    }

    public XMLEventReader createXMLEventReader(String systemId, Reader reader)
        throws XMLStreamException
    {
        return new StAXEventReader(createXMLStreamReader(systemId, reader));
    }

    public XMLEventReader createXMLEventReader(XMLStreamReader streamReader)
        throws XMLStreamException
    {
        return new StAXEventReader(streamReader);
    }

    public XMLEventAllocator getEventAllocator()
    {
        return (XMLEventAllocator)getProperty("javax.xml.stream.allocator");
    }

    public XMLReporter getXMLReporter()
    {
        return (XMLReporter)_manager.getProperty("javax.xml.stream.reporter");
    }

    public XMLResolver getXMLResolver()
    {
        Object object = _manager.getProperty("javax.xml.stream.resolver");
        return (XMLResolver)object;
    }

    public void setXMLReporter(XMLReporter xmlreporter)
    {
        _manager.setProperty("javax.xml.stream.reporter", xmlreporter);
    }

    public void setXMLResolver(XMLResolver xmlresolver)
    {
        _manager.setProperty("javax.xml.stream.resolver", xmlresolver);
    }

    public XMLEventReader createFilteredReader(XMLEventReader reader, EventFilter filter)
        throws XMLStreamException
    {
        return new StAXFilteredEvent(reader, filter);
    }

    public XMLStreamReader createFilteredReader(XMLStreamReader reader, StreamFilter filter)
        throws XMLStreamException
    {
        if(reader != null && filter != null)
            return new StAXFilteredParser(reader, filter);
        else
            return null;
    }

    public Object getProperty(String name)
        throws IllegalArgumentException
    {
        if(name == null)
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.nullPropertyName"));
        if(_manager.containsProperty(name))
            return _manager.getProperty(name);
        else
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.propertyNotSupported", new Object[] {
                name
            }));
    }

    public boolean isPropertySupported(String name)
    {
        if(name == null)
            return false;
        else
            return _manager.containsProperty(name);
    }

    public void setEventAllocator(XMLEventAllocator allocator)
    {
        _manager.setProperty("javax.xml.stream.allocator", allocator);
    }

    public void setProperty(String name, Object value)
        throws IllegalArgumentException
    {
        _manager.setProperty(name, value);
    }

    private StAXManager _manager;
}
