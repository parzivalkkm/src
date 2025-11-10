// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXOutputFactory.java

package com.sun.xml.fastinfoset.stax.factory;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.stax.StAXDocumentSerializer;
import com.sun.xml.fastinfoset.stax.StAXManager;
import com.sun.xml.fastinfoset.stax.events.StAXEventWriter;
import java.io.*;
import javax.xml.stream.*;
import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;

public class StAXOutputFactory extends XMLOutputFactory
{

    public StAXOutputFactory()
    {
        _manager = null;
        _manager = new StAXManager(2);
    }

    public XMLEventWriter createXMLEventWriter(Result result)
        throws XMLStreamException
    {
        return new StAXEventWriter(createXMLStreamWriter(result));
    }

    public XMLEventWriter createXMLEventWriter(Writer writer)
        throws XMLStreamException
    {
        return new StAXEventWriter(createXMLStreamWriter(writer));
    }

    public XMLEventWriter createXMLEventWriter(OutputStream outputStream)
        throws XMLStreamException
    {
        return new StAXEventWriter(createXMLStreamWriter(outputStream));
    }

    public XMLEventWriter createXMLEventWriter(OutputStream outputStream, String encoding)
        throws XMLStreamException
    {
        return new StAXEventWriter(createXMLStreamWriter(outputStream, encoding));
    }

    public XMLStreamWriter createXMLStreamWriter(Result result)
        throws XMLStreamException
    {
        StreamResult streamResult;
        FileWriter writer;
        boolean isError;
        if(!(result instanceof StreamResult))
            break MISSING_BLOCK_LABEL_148;
        streamResult = (StreamResult)result;
        if(streamResult.getWriter() != null)
            return createXMLStreamWriter(streamResult.getWriter());
        if(streamResult.getOutputStream() != null)
            return createXMLStreamWriter(streamResult.getOutputStream());
        if(streamResult.getSystemId() == null)
            break MISSING_BLOCK_LABEL_240;
        writer = null;
        isError = true;
        XMLStreamWriter xmlstreamwriter1;
        try
        {
            writer = new FileWriter(new File(streamResult.getSystemId()));
            XMLStreamWriter streamWriter = createXMLStreamWriter(((Writer) (writer)));
            isError = false;
            xmlstreamwriter1 = streamWriter;
        }
        catch(IOException ie)
        {
            throw new XMLStreamException(ie);
        }
        if(isError && writer != null)
            try
            {
                writer.close();
            }
            catch(IOException ioexception1) { }
        return xmlstreamwriter1;
        Exception exception;
        exception;
        if(isError && writer != null)
            try
            {
                writer.close();
            }
            catch(IOException ioexception2) { }
        throw exception;
        FileWriter writer;
        boolean isError;
        writer = null;
        isError = true;
        XMLStreamWriter xmlstreamwriter;
        try
        {
            writer = new FileWriter(new File(result.getSystemId()));
            XMLStreamWriter streamWriter = createXMLStreamWriter(((Writer) (writer)));
            isError = false;
            xmlstreamwriter = streamWriter;
        }
        catch(IOException ie)
        {
            throw new XMLStreamException(ie);
        }
        if(isError && writer != null)
            try
            {
                writer.close();
            }
            catch(IOException ioexception) { }
        return xmlstreamwriter;
        Exception exception1;
        exception1;
        if(isError && writer != null)
            try
            {
                writer.close();
            }
            catch(IOException ioexception3) { }
        throw exception1;
        throw new UnsupportedOperationException();
    }

    public XMLStreamWriter createXMLStreamWriter(Writer writer)
        throws XMLStreamException
    {
        throw new UnsupportedOperationException();
    }

    public XMLStreamWriter createXMLStreamWriter(OutputStream outputStream)
        throws XMLStreamException
    {
        return new StAXDocumentSerializer(outputStream, new StAXManager(_manager));
    }

    public XMLStreamWriter createXMLStreamWriter(OutputStream outputStream, String encoding)
        throws XMLStreamException
    {
        StAXDocumentSerializer serializer = new StAXDocumentSerializer(outputStream, new StAXManager(_manager));
        serializer.setEncoding(encoding);
        return serializer;
    }

    public Object getProperty(String name)
        throws IllegalArgumentException
    {
        if(name == null)
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.propertyNotSupported", new Object[] {
                null
            }));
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

    public void setProperty(String name, Object value)
        throws IllegalArgumentException
    {
        _manager.setProperty(name, value);
    }

    private StAXManager _manager;
}
