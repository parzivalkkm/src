// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXEventFactory.java

package com.sun.xml.fastinfoset.stax.factory;

import com.sun.xml.fastinfoset.stax.events.*;
import java.util.Iterator;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.Location;
import javax.xml.stream.XMLEventFactory;
import javax.xml.stream.events.*;

public class StAXEventFactory extends XMLEventFactory
{

    public StAXEventFactory()
    {
        location = null;
    }

    public void setLocation(Location location)
    {
        this.location = location;
    }

    public Attribute createAttribute(String prefix, String namespaceURI, String localName, String value)
    {
        AttributeBase attr = new AttributeBase(prefix, namespaceURI, localName, value, null);
        if(location != null)
            attr.setLocation(location);
        return attr;
    }

    public Attribute createAttribute(String localName, String value)
    {
        AttributeBase attr = new AttributeBase(localName, value);
        if(location != null)
            attr.setLocation(location);
        return attr;
    }

    public Attribute createAttribute(QName name, String value)
    {
        AttributeBase attr = new AttributeBase(name, value);
        if(location != null)
            attr.setLocation(location);
        return attr;
    }

    public Namespace createNamespace(String namespaceURI)
    {
        NamespaceBase event = new NamespaceBase(namespaceURI);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public Namespace createNamespace(String prefix, String namespaceURI)
    {
        NamespaceBase event = new NamespaceBase(prefix, namespaceURI);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartElement createStartElement(QName name, Iterator attributes, Iterator namespaces)
    {
        return createStartElement(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), attributes, namespaces);
    }

    public StartElement createStartElement(String prefix, String namespaceUri, String localName)
    {
        StartElementEvent event = new StartElementEvent(prefix, namespaceUri, localName);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartElement createStartElement(String prefix, String namespaceUri, String localName, Iterator attributes, Iterator namespaces)
    {
        return createStartElement(prefix, namespaceUri, localName, attributes, namespaces, null);
    }

    public StartElement createStartElement(String prefix, String namespaceUri, String localName, Iterator attributes, Iterator namespaces, NamespaceContext context)
    {
        StartElementEvent elem = new StartElementEvent(prefix, namespaceUri, localName);
        elem.addAttributes(attributes);
        elem.addNamespaces(namespaces);
        elem.setNamespaceContext(context);
        if(location != null)
            elem.setLocation(location);
        return elem;
    }

    public EndElement createEndElement(QName name, Iterator namespaces)
    {
        return createEndElement(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), namespaces);
    }

    public EndElement createEndElement(String prefix, String namespaceUri, String localName)
    {
        EndElementEvent event = new EndElementEvent(prefix, namespaceUri, localName);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public EndElement createEndElement(String prefix, String namespaceUri, String localName, Iterator namespaces)
    {
        EndElementEvent event = new EndElementEvent(prefix, namespaceUri, localName);
        if(namespaces != null)
            for(; namespaces.hasNext(); event.addNamespace((Namespace)namespaces.next()));
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public Characters createCharacters(String content)
    {
        CharactersEvent charEvent = new CharactersEvent(content);
        if(location != null)
            charEvent.setLocation(location);
        return charEvent;
    }

    public Characters createCData(String content)
    {
        CharactersEvent charEvent = new CharactersEvent(content, true);
        if(location != null)
            charEvent.setLocation(location);
        return charEvent;
    }

    public Characters createSpace(String content)
    {
        CharactersEvent event = new CharactersEvent(content);
        event.setSpace(true);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public Characters createIgnorableSpace(String content)
    {
        CharactersEvent event = new CharactersEvent(content, false);
        event.setSpace(true);
        event.setIgnorable(true);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartDocument createStartDocument()
    {
        StartDocumentEvent event = new StartDocumentEvent();
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartDocument createStartDocument(String encoding)
    {
        StartDocumentEvent event = new StartDocumentEvent(encoding);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartDocument createStartDocument(String encoding, String version)
    {
        StartDocumentEvent event = new StartDocumentEvent(encoding, version);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public StartDocument createStartDocument(String encoding, String version, boolean standalone)
    {
        StartDocumentEvent event = new StartDocumentEvent(encoding, version);
        event.setStandalone(standalone);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public EndDocument createEndDocument()
    {
        EndDocumentEvent event = new EndDocumentEvent();
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public EntityReference createEntityReference(String name, EntityDeclaration entityDeclaration)
    {
        EntityReferenceEvent event = new EntityReferenceEvent(name, entityDeclaration);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    public Comment createComment(String text)
    {
        CommentEvent charEvent = new CommentEvent(text);
        if(location != null)
            charEvent.setLocation(location);
        return charEvent;
    }

    public DTD createDTD(String dtd)
    {
        DTDEvent dtdEvent = new DTDEvent(dtd);
        if(location != null)
            dtdEvent.setLocation(location);
        return dtdEvent;
    }

    public ProcessingInstruction createProcessingInstruction(String target, String data)
    {
        ProcessingInstructionEvent event = new ProcessingInstructionEvent(target, data);
        if(location != null)
            event.setLocation(location);
        return event;
    }

    Location location;
}
