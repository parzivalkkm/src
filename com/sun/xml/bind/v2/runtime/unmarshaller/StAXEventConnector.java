// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXEventConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import java.util.Iterator;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            StAXConnector, XmlVisitor, TagName

final class StAXEventConnector extends StAXConnector
{

    public StAXEventConnector(XMLEventReader staxCore, XmlVisitor visitor)
    {
        super(visitor);
        staxEventReader = staxCore;
    }

    public void bridge()
        throws XMLStreamException
    {
        try
        {
            int depth = 0;
            event = staxEventReader.peek();
            if(!event.isStartDocument() && !event.isStartElement())
                throw new IllegalStateException();
            do
                event = staxEventReader.nextEvent();
            while(!event.isStartElement());
            handleStartDocument(event.asStartElement().getNamespaceContext());
label0:
            do
            {
                switch(event.getEventType())
                {
                case 3: // '\003'
                case 5: // '\005'
                case 7: // '\007'
                case 8: // '\b'
                case 9: // '\t'
                case 10: // '\n'
                case 11: // '\013'
                default:
                    break;

                case 1: // '\001'
                    handleStartElement(event.asStartElement());
                    depth++;
                    break;

                case 2: // '\002'
                    depth--;
                    handleEndElement(event.asEndElement());
                    if(depth != 0)
                        break;
                    break label0;

                case 4: // '\004'
                case 6: // '\006'
                case 12: // '\f'
                    handleCharacters(event.asCharacters());
                    break;
                }
                event = staxEventReader.nextEvent();
            } while(true);
            handleEndDocument();
            event = null;
        }
        catch(SAXException e)
        {
            throw new XMLStreamException(e);
        }
    }

    protected Location getCurrentLocation()
    {
        return event.getLocation();
    }

    protected String getCurrentQName()
    {
        QName qName;
        if(event.isEndElement())
            qName = event.asEndElement().getName();
        else
            qName = event.asStartElement().getName();
        return getQName(qName.getPrefix(), qName.getLocalPart());
    }

    private void handleCharacters(Characters event)
        throws SAXException, XMLStreamException
    {
        if(!predictor.expectText())
            return;
        seenText = true;
        XMLEvent next;
        do
        {
            next = staxEventReader.peek();
            if(!isIgnorable(next))
                break;
            staxEventReader.nextEvent();
        } while(true);
        if(isTag(next))
        {
            visitor.text(event.getData());
            return;
        }
        buffer.append(event.getData());
        do
        {
            next = staxEventReader.peek();
            if(isIgnorable(next))
            {
                staxEventReader.nextEvent();
            } else
            {
                if(isTag(next))
                {
                    visitor.text(buffer);
                    buffer.setLength(0);
                    return;
                }
                buffer.append(next.asCharacters().getData());
                staxEventReader.nextEvent();
            }
        } while(true);
    }

    private boolean isTag(XMLEvent event)
    {
        int eventType = event.getEventType();
        return eventType == 1 || eventType == 2;
    }

    private boolean isIgnorable(XMLEvent event)
    {
        int eventType = event.getEventType();
        return eventType == 5 || eventType == 3;
    }

    private void handleEndElement(EndElement event)
        throws SAXException
    {
        if(!seenText && predictor.expectText())
            visitor.text("");
        QName qName = event.getName();
        tagName.uri = fixNull(qName.getNamespaceURI());
        tagName.local = qName.getLocalPart();
        visitor.endElement(tagName);
        String prefix;
        for(Iterator i = event.getNamespaces(); i.hasNext(); visitor.endPrefixMapping(prefix))
            prefix = fixNull(((Namespace)i.next()).getPrefix());

        seenText = false;
    }

    private void handleStartElement(StartElement event)
        throws SAXException
    {
        Namespace ns;
        for(Iterator i = event.getNamespaces(); i.hasNext(); visitor.startPrefixMapping(fixNull(ns.getPrefix()), fixNull(ns.getNamespaceURI())))
            ns = (Namespace)i.next();

        QName qName = event.getName();
        tagName.uri = fixNull(qName.getNamespaceURI());
        String localName = qName.getLocalPart();
        tagName.uri = fixNull(qName.getNamespaceURI());
        tagName.local = localName;
        tagName.atts = getAttributes(event);
        visitor.startElement(tagName);
        seenText = false;
    }

    private Attributes getAttributes(StartElement event)
    {
        attrs.clear();
        String uri;
        String localName;
        String qName;
        String type;
        String value;
        for(Iterator i = event.getAttributes(); i.hasNext(); attrs.addAttribute(uri, localName, qName, type, value))
        {
            Attribute staxAttr = (Attribute)i.next();
            QName name = staxAttr.getName();
            uri = fixNull(name.getNamespaceURI());
            localName = name.getLocalPart();
            String prefix = name.getPrefix();
            if(prefix == null || prefix.length() == 0)
                qName = localName;
            else
                qName = (new StringBuilder()).append(prefix).append(':').append(localName).toString();
            type = staxAttr.getDTDType();
            value = staxAttr.getValue();
        }

        return attrs;
    }

    private final XMLEventReader staxEventReader;
    private XMLEvent event;
    private final AttributesImpl attrs = new AttributesImpl();
    private final StringBuilder buffer = new StringBuilder();
    private boolean seenText;
}
