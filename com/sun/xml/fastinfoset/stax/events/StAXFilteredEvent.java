// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXFilteredEvent.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import javax.xml.stream.*;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.XMLEvent;

public class StAXFilteredEvent
    implements XMLEventReader
{

    public StAXFilteredEvent()
    {
    }

    public StAXFilteredEvent(XMLEventReader reader, EventFilter filter)
        throws XMLStreamException
    {
        eventReader = reader;
        _filter = filter;
    }

    public void setEventReader(XMLEventReader reader)
    {
        eventReader = reader;
    }

    public void setFilter(EventFilter filter)
    {
        _filter = filter;
    }

    public Object next()
    {
        try
        {
            return nextEvent();
        }
        catch(XMLStreamException e)
        {
            return null;
        }
    }

    public XMLEvent nextEvent()
        throws XMLStreamException
    {
        if(hasNext())
            return eventReader.nextEvent();
        else
            return null;
    }

    public String getElementText()
        throws XMLStreamException
    {
        StringBuffer buffer = new StringBuffer();
        XMLEvent e = nextEvent();
        if(!e.isStartElement())
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.mustBeOnSTART_ELEMENT"));
        while(hasNext()) 
        {
            e = nextEvent();
            if(e.isStartElement())
                throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.getElementTextExpectTextOnly"));
            if(e.isCharacters())
                buffer.append(((Characters)e).getData());
            if(e.isEndElement())
                return buffer.toString();
        }
        throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.END_ELEMENTnotFound"));
    }

    public XMLEvent nextTag()
        throws XMLStreamException
    {
        while(hasNext()) 
        {
            XMLEvent e = nextEvent();
            if(e.isStartElement() || e.isEndElement())
                return e;
        }
        throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.startOrEndNotFound"));
    }

    public boolean hasNext()
    {
_L1:
        try
        {
            if(!eventReader.hasNext())
                break MISSING_BLOCK_LABEL_48;
            if(_filter.accept(eventReader.peek()))
                return true;
        }
        catch(XMLStreamException e)
        {
            return false;
        }
        eventReader.nextEvent();
          goto _L1
        return false;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public XMLEvent peek()
        throws XMLStreamException
    {
        if(hasNext())
            return eventReader.peek();
        else
            return null;
    }

    public void close()
        throws XMLStreamException
    {
        eventReader.close();
    }

    public Object getProperty(String name)
    {
        return eventReader.getProperty(name);
    }

    private XMLEventReader eventReader;
    private EventFilter _filter;
}
