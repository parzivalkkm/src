// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DTDEvent.java

package com.sun.xml.fastinfoset.stax.events;

import java.util.List;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.DTD;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class DTDEvent extends EventBase
    implements DTD
{

    public DTDEvent()
    {
        setEventType(11);
    }

    public DTDEvent(String dtd)
    {
        setEventType(11);
        _dtd = dtd;
    }

    public String getDocumentTypeDeclaration()
    {
        return _dtd;
    }

    public void setDTD(String dtd)
    {
        _dtd = dtd;
    }

    public List getEntities()
    {
        return _entities;
    }

    public List getNotations()
    {
        return _notations;
    }

    public Object getProcessedDTD()
    {
        return null;
    }

    public void setEntities(List entites)
    {
        _entities = entites;
    }

    public void setNotations(List notations)
    {
        _notations = notations;
    }

    public String toString()
    {
        return _dtd;
    }

    private String _dtd;
    private List _notations;
    private List _entities;
}
