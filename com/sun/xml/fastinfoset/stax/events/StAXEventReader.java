// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXEventReader.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.stax.StAXDocumentParser;
import java.util.NoSuchElementException;
import javax.xml.stream.*;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.util.XMLEventAllocator;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            StAXEventAllocatorBase

public class StAXEventReader
    implements XMLEventReader
{

    public StAXEventReader(XMLStreamReader reader)
        throws XMLStreamException
    {
        events = new XMLEvent[3];
        size = 3;
        currentIndex = 0;
        hasEvent = false;
        _streamReader = reader;
        _eventAllocator = (XMLEventAllocator)reader.getProperty("javax.xml.stream.allocator");
        if(_eventAllocator == null)
            _eventAllocator = new StAXEventAllocatorBase();
        if(_streamReader.hasNext())
        {
            _streamReader.next();
            _currentEvent = _eventAllocator.allocate(_streamReader);
            events[0] = _currentEvent;
            hasEvent = true;
        } else
        {
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.noElement"));
        }
    }

    public boolean hasNext()
    {
        return hasEvent;
    }

    public XMLEvent nextEvent()
        throws XMLStreamException
    {
        XMLEvent event = null;
        XMLEvent nextEvent = null;
        if(hasEvent)
        {
            event = events[currentIndex];
            events[currentIndex] = null;
            if(_streamReader.hasNext())
            {
                _streamReader.next();
                nextEvent = _eventAllocator.allocate(_streamReader);
                if(++currentIndex == size)
                    currentIndex = 0;
                events[currentIndex] = nextEvent;
                hasEvent = true;
            } else
            {
                _currentEvent = null;
                hasEvent = false;
            }
            return event;
        } else
        {
            throw new NoSuchElementException();
        }
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void close()
        throws XMLStreamException
    {
        _streamReader.close();
    }

    public String getElementText()
        throws XMLStreamException
    {
        if(!hasEvent)
            throw new NoSuchElementException();
        if(!_currentEvent.isStartElement())
        {
            StAXDocumentParser parser = (StAXDocumentParser)_streamReader;
            return parser.getElementText(true);
        } else
        {
            return _streamReader.getElementText();
        }
    }

    public Object getProperty(String name)
        throws IllegalArgumentException
    {
        return _streamReader.getProperty(name);
    }

    public XMLEvent nextTag()
        throws XMLStreamException
    {
        if(!hasEvent)
        {
            throw new NoSuchElementException();
        } else
        {
            StAXDocumentParser parser = (StAXDocumentParser)_streamReader;
            parser.nextTag(true);
            return _eventAllocator.allocate(_streamReader);
        }
    }

    public Object next()
    {
        try
        {
            return nextEvent();
        }
        catch(XMLStreamException streamException)
        {
            return null;
        }
    }

    public XMLEvent peek()
        throws XMLStreamException
    {
        if(!hasEvent)
        {
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.noElement"));
        } else
        {
            _currentEvent = events[currentIndex];
            return _currentEvent;
        }
    }

    public void setAllocator(XMLEventAllocator allocator)
    {
        if(allocator == null)
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.nullXMLEventAllocator"));
        } else
        {
            _eventAllocator = allocator;
            return;
        }
    }

    protected XMLStreamReader _streamReader;
    protected XMLEventAllocator _eventAllocator;
    private XMLEvent _currentEvent;
    private XMLEvent events[];
    private int size;
    private int currentIndex;
    private boolean hasEvent;
}
