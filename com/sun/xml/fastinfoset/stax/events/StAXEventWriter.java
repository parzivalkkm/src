// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXEventWriter.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.util.Iterator;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            Util

public class StAXEventWriter
    implements XMLEventWriter
{

    public StAXEventWriter(XMLStreamWriter streamWriter)
    {
        _streamWriter = streamWriter;
    }

    public void flush()
        throws XMLStreamException
    {
        _streamWriter.flush();
    }

    public void close()
        throws XMLStreamException
    {
        _streamWriter.close();
    }

    public void add(XMLEventReader eventReader)
        throws XMLStreamException
    {
        if(eventReader == null)
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.nullEventReader"));
        for(; eventReader.hasNext(); add(eventReader.nextEvent()));
    }

    public void add(XMLEvent event)
        throws XMLStreamException
    {
        int type = event.getEventType();
        switch(type)
        {
        case 11: // '\013'
        {
            DTD dtd = (DTD)event;
            _streamWriter.writeDTD(dtd.getDocumentTypeDeclaration());
            break;
        }

        case 7: // '\007'
        {
            StartDocument startDocument = (StartDocument)event;
            _streamWriter.writeStartDocument(startDocument.getCharacterEncodingScheme(), startDocument.getVersion());
            break;
        }

        case 1: // '\001'
        {
            StartElement startElement = event.asStartElement();
            QName qname = startElement.getName();
            _streamWriter.writeStartElement(qname.getPrefix(), qname.getLocalPart(), qname.getNamespaceURI());
            Namespace namespace;
            for(Iterator iterator = startElement.getNamespaces(); iterator.hasNext(); _streamWriter.writeNamespace(namespace.getPrefix(), namespace.getNamespaceURI()))
                namespace = (Namespace)iterator.next();

            Attribute attribute;
            QName name;
            for(Iterator attributes = startElement.getAttributes(); attributes.hasNext(); _streamWriter.writeAttribute(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), attribute.getValue()))
            {
                attribute = (Attribute)attributes.next();
                name = attribute.getName();
            }

            break;
        }

        case 13: // '\r'
        {
            Namespace namespace = (Namespace)event;
            _streamWriter.writeNamespace(namespace.getPrefix(), namespace.getNamespaceURI());
            break;
        }

        case 5: // '\005'
        {
            Comment comment = (Comment)event;
            _streamWriter.writeComment(comment.getText());
            break;
        }

        case 3: // '\003'
        {
            ProcessingInstruction processingInstruction = (ProcessingInstruction)event;
            _streamWriter.writeProcessingInstruction(processingInstruction.getTarget(), processingInstruction.getData());
            break;
        }

        case 4: // '\004'
        {
            Characters characters = event.asCharacters();
            if(characters.isCData())
                _streamWriter.writeCData(characters.getData());
            else
                _streamWriter.writeCharacters(characters.getData());
            break;
        }

        case 9: // '\t'
        {
            EntityReference entityReference = (EntityReference)event;
            _streamWriter.writeEntityRef(entityReference.getName());
            break;
        }

        case 10: // '\n'
        {
            Attribute attribute = (Attribute)event;
            QName qname = attribute.getName();
            _streamWriter.writeAttribute(qname.getPrefix(), qname.getNamespaceURI(), qname.getLocalPart(), attribute.getValue());
            break;
        }

        case 12: // '\f'
        {
            Characters characters = (Characters)event;
            if(characters.isCData())
                _streamWriter.writeCData(characters.getData());
            break;
        }

        case 2: // '\002'
        {
            _streamWriter.writeEndElement();
            break;
        }

        case 8: // '\b'
        {
            _streamWriter.writeEndDocument();
            break;
        }

        case 6: // '\006'
        default:
        {
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.eventTypeNotSupported", new Object[] {
                Util.getEventTypeString(type)
            }));
        }
        }
    }

    public String getPrefix(String uri)
        throws XMLStreamException
    {
        return _streamWriter.getPrefix(uri);
    }

    public NamespaceContext getNamespaceContext()
    {
        return _streamWriter.getNamespaceContext();
    }

    public void setDefaultNamespace(String uri)
        throws XMLStreamException
    {
        _streamWriter.setDefaultNamespace(uri);
    }

    public void setNamespaceContext(NamespaceContext namespaceContext)
        throws XMLStreamException
    {
        _streamWriter.setNamespaceContext(namespaceContext);
    }

    public void setPrefix(String prefix, String uri)
        throws XMLStreamException
    {
        _streamWriter.setPrefix(prefix, uri);
    }

    private XMLStreamWriter _streamWriter;
}
