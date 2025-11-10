// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXEventAllocatorBase.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import javax.xml.stream.*;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.util.XMLEventAllocator;
import javax.xml.stream.util.XMLEventConsumer;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            StartElementEvent, EndElementEvent, StartDocumentEvent, EndDocumentEvent, 
//            EntityDeclarationImpl, AttributeBase

public class StAXEventAllocatorBase
    implements XMLEventAllocator
{

    public StAXEventAllocatorBase()
    {
        if(System.getProperty("javax.xml.stream.XMLEventFactory") == null)
            System.setProperty("javax.xml.stream.XMLEventFactory", "com.sun.xml.fastinfoset.stax.factory.StAXEventFactory");
        factory = XMLEventFactory.newInstance();
    }

    public XMLEventAllocator newInstance()
    {
        return new StAXEventAllocatorBase();
    }

    public XMLEvent allocate(XMLStreamReader streamReader)
        throws XMLStreamException
    {
        if(streamReader == null)
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.nullReader"));
        else
            return getXMLEvent(streamReader);
    }

    public void allocate(XMLStreamReader streamReader, XMLEventConsumer consumer)
        throws XMLStreamException
    {
        consumer.add(getXMLEvent(streamReader));
    }

    XMLEvent getXMLEvent(XMLStreamReader reader)
    {
        XMLEvent event = null;
        int eventType = reader.getEventType();
        factory.setLocation(reader.getLocation());
        switch(eventType)
        {
        default:
            break;

        case 1: // '\001'
            StartElementEvent startElement = (StartElementEvent)factory.createStartElement(reader.getPrefix(), reader.getNamespaceURI(), reader.getLocalName());
            addAttributes(startElement, reader);
            addNamespaces(startElement, reader);
            event = startElement;
            break;

        case 2: // '\002'
            EndElementEvent endElement = (EndElementEvent)factory.createEndElement(reader.getPrefix(), reader.getNamespaceURI(), reader.getLocalName());
            addNamespaces(endElement, reader);
            event = endElement;
            break;

        case 3: // '\003'
            event = factory.createProcessingInstruction(reader.getPITarget(), reader.getPIData());
            break;

        case 4: // '\004'
            if(reader.isWhiteSpace())
                event = factory.createSpace(reader.getText());
            else
                event = factory.createCharacters(reader.getText());
            break;

        case 5: // '\005'
            event = factory.createComment(reader.getText());
            break;

        case 7: // '\007'
            StartDocumentEvent docEvent = (StartDocumentEvent)factory.createStartDocument(reader.getVersion(), reader.getEncoding(), reader.isStandalone());
            if(reader.getCharacterEncodingScheme() != null)
                docEvent.setDeclaredEncoding(true);
            else
                docEvent.setDeclaredEncoding(false);
            event = docEvent;
            break;

        case 8: // '\b'
            EndDocumentEvent endDocumentEvent = new EndDocumentEvent();
            event = endDocumentEvent;
            break;

        case 9: // '\t'
            event = factory.createEntityReference(reader.getLocalName(), new EntityDeclarationImpl(reader.getLocalName(), reader.getText()));
            break;

        case 10: // '\n'
            event = null;
            break;

        case 11: // '\013'
            event = factory.createDTD(reader.getText());
            break;

        case 12: // '\f'
            event = factory.createCData(reader.getText());
            break;

        case 6: // '\006'
            event = factory.createSpace(reader.getText());
            break;
        }
        return event;
    }

    protected void addAttributes(StartElementEvent event, XMLStreamReader streamReader)
    {
        AttributeBase attr = null;
        for(int i = 0; i < streamReader.getAttributeCount(); i++)
        {
            attr = (AttributeBase)factory.createAttribute(streamReader.getAttributeName(i), streamReader.getAttributeValue(i));
            attr.setAttributeType(streamReader.getAttributeType(i));
            attr.setSpecified(streamReader.isAttributeSpecified(i));
            event.addAttribute(attr);
        }

    }

    protected void addNamespaces(StartElementEvent event, XMLStreamReader streamReader)
    {
        Namespace namespace = null;
        for(int i = 0; i < streamReader.getNamespaceCount(); i++)
        {
            namespace = factory.createNamespace(streamReader.getNamespacePrefix(i), streamReader.getNamespaceURI(i));
            event.addNamespace(namespace);
        }

    }

    protected void addNamespaces(EndElementEvent event, XMLStreamReader streamReader)
    {
        Namespace namespace = null;
        for(int i = 0; i < streamReader.getNamespaceCount(); i++)
        {
            namespace = factory.createNamespace(streamReader.getNamespacePrefix(i), streamReader.getNamespaceURI(i));
            event.addNamespace(namespace);
        }

    }

    XMLEventFactory factory;
}
