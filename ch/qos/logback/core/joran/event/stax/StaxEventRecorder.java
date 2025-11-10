// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaxEventRecorder.java

package ch.qos.logback.core.joran.event.stax;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.joran.spi.ElementPath;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;

// Referenced classes of package ch.qos.logback.core.joran.event.stax:
//            StartEvent, BodyEvent, EndEvent, StaxEvent

public class StaxEventRecorder extends ContextAwareBase
{

    public StaxEventRecorder(Context context)
    {
        eventList = new ArrayList();
        globalElementPath = new ElementPath();
        setContext(context);
    }

    public void recordEvents(InputStream inputStream)
        throws JoranException
    {
        try
        {
            XMLEventReader xmlEventReader = XMLInputFactory.newInstance().createXMLEventReader(inputStream);
            read(xmlEventReader);
        }
        catch(XMLStreamException e)
        {
            throw new JoranException("Problem parsing XML document. See previously reported errors.", e);
        }
    }

    public List getEventList()
    {
        return eventList;
    }

    private void read(XMLEventReader xmlEventReader)
        throws XMLStreamException
    {
        do
        {
            if(!xmlEventReader.hasNext())
                break;
            XMLEvent xmlEvent = xmlEventReader.nextEvent();
            switch(xmlEvent.getEventType())
            {
            case 1: // '\001'
                addStartElement(xmlEvent);
                break;

            case 4: // '\004'
                addCharacters(xmlEvent);
                break;

            case 2: // '\002'
                addEndEvent(xmlEvent);
                break;
            }
        } while(true);
    }

    private void addStartElement(XMLEvent xmlEvent)
    {
        StartElement se = xmlEvent.asStartElement();
        String tagName = se.getName().getLocalPart();
        globalElementPath.push(tagName);
        ElementPath current = globalElementPath.duplicate();
        StartEvent startEvent = new StartEvent(current, tagName, se.getAttributes(), se.getLocation());
        eventList.add(startEvent);
    }

    private void addCharacters(XMLEvent xmlEvent)
    {
        Characters characters = xmlEvent.asCharacters();
        StaxEvent lastEvent = getLastEvent();
        if(lastEvent instanceof BodyEvent)
        {
            BodyEvent be = (BodyEvent)lastEvent;
            be.append(characters.getData());
        } else
        if(!characters.isWhiteSpace())
        {
            BodyEvent bodyEvent = new BodyEvent(characters.getData(), xmlEvent.getLocation());
            eventList.add(bodyEvent);
        }
    }

    private void addEndEvent(XMLEvent xmlEvent)
    {
        EndElement ee = xmlEvent.asEndElement();
        String tagName = ee.getName().getLocalPart();
        EndEvent endEvent = new EndEvent(tagName, ee.getLocation());
        eventList.add(endEvent);
        globalElementPath.pop();
    }

    StaxEvent getLastEvent()
    {
        if(eventList.isEmpty())
            return null;
        int size = eventList.size();
        if(size == 0)
            return null;
        else
            return (StaxEvent)eventList.get(size - 1);
    }

    List eventList;
    ElementPath globalElementPath;
}
