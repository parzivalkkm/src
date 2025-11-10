// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventBase.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.Writer;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;

public abstract class EventBase
    implements XMLEvent
{

    public EventBase()
    {
        _location = null;
    }

    public EventBase(int eventType)
    {
        _location = null;
        _eventType = eventType;
    }

    public int getEventType()
    {
        return _eventType;
    }

    protected void setEventType(int eventType)
    {
        _eventType = eventType;
    }

    public boolean isStartElement()
    {
        return _eventType == 1;
    }

    public boolean isEndElement()
    {
        return _eventType == 2;
    }

    public boolean isEntityReference()
    {
        return _eventType == 9;
    }

    public boolean isProcessingInstruction()
    {
        return _eventType == 3;
    }

    public boolean isStartDocument()
    {
        return _eventType == 7;
    }

    public boolean isEndDocument()
    {
        return _eventType == 8;
    }

    public Location getLocation()
    {
        return _location;
    }

    public void setLocation(Location loc)
    {
        _location = loc;
    }

    public String getSystemId()
    {
        if(_location == null)
            return "";
        else
            return _location.getSystemId();
    }

    public Characters asCharacters()
    {
        if(isCharacters())
            return (Characters)this;
        else
            throw new ClassCastException(CommonResourceBundle.getInstance().getString("message.charactersCast", new Object[] {
                getEventTypeString()
            }));
    }

    public EndElement asEndElement()
    {
        if(isEndElement())
            return (EndElement)this;
        else
            throw new ClassCastException(CommonResourceBundle.getInstance().getString("message.endElementCase", new Object[] {
                getEventTypeString()
            }));
    }

    public StartElement asStartElement()
    {
        if(isStartElement())
            return (StartElement)this;
        else
            throw new ClassCastException(CommonResourceBundle.getInstance().getString("message.startElementCase", new Object[] {
                getEventTypeString()
            }));
    }

    public QName getSchemaType()
    {
        return null;
    }

    public boolean isAttribute()
    {
        return _eventType == 10;
    }

    public boolean isCharacters()
    {
        return _eventType == 4;
    }

    public boolean isNamespace()
    {
        return _eventType == 13;
    }

    public void writeAsEncodedUnicode(Writer writer1)
        throws XMLStreamException
    {
    }

    private String getEventTypeString()
    {
        switch(_eventType)
        {
        case 1: // '\001'
            return "StartElementEvent";

        case 2: // '\002'
            return "EndElementEvent";

        case 3: // '\003'
            return "ProcessingInstructionEvent";

        case 4: // '\004'
            return "CharacterEvent";

        case 5: // '\005'
            return "CommentEvent";

        case 7: // '\007'
            return "StartDocumentEvent";

        case 8: // '\b'
            return "EndDocumentEvent";

        case 9: // '\t'
            return "EntityReferenceEvent";

        case 10: // '\n'
            return "AttributeBase";

        case 11: // '\013'
            return "DTDEvent";

        case 12: // '\f'
            return "CDATA";

        case 6: // '\006'
        default:
            return "UNKNOWN_EVENT_TYPE";
        }
    }

    protected int _eventType;
    protected Location _location;
}
