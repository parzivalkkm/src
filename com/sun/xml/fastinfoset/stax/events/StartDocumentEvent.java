// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartDocumentEvent.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.StartDocument;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase, XMLConstants

public class StartDocumentEvent extends EventBase
    implements StartDocument
{

    public void reset()
    {
        _encoding = "UTF-8";
        _standalone = true;
        _version = "1.0";
        _encodingSet = false;
        _standaloneSet = false;
    }

    public StartDocumentEvent()
    {
        this(null, null);
    }

    public StartDocumentEvent(String encoding)
    {
        this(encoding, null);
    }

    public StartDocumentEvent(String encoding, String version)
    {
        _encoding = "UTF-8";
        _standalone = true;
        _version = "1.0";
        _encodingSet = false;
        _standaloneSet = false;
        if(encoding != null)
        {
            _encoding = encoding;
            _encodingSet = true;
        }
        if(version != null)
            _version = version;
        setEventType(7);
    }

    public String getSystemId()
    {
        return super.getSystemId();
    }

    public String getCharacterEncodingScheme()
    {
        return _encoding;
    }

    public boolean encodingSet()
    {
        return _encodingSet;
    }

    public boolean isStandalone()
    {
        return _standalone;
    }

    public boolean standaloneSet()
    {
        return _standaloneSet;
    }

    public String getVersion()
    {
        return _version;
    }

    public void setStandalone(boolean standalone)
    {
        _standaloneSet = true;
        _standalone = standalone;
    }

    public void setStandalone(String s)
    {
        _standaloneSet = true;
        if(s == null)
        {
            _standalone = true;
            return;
        }
        if(s.equals("yes"))
            _standalone = true;
        else
            _standalone = false;
    }

    public void setEncoding(String encoding)
    {
        _encoding = encoding;
        _encodingSet = true;
    }

    void setDeclaredEncoding(boolean value)
    {
        _encodingSet = value;
    }

    public void setVersion(String s)
    {
        _version = s;
    }

    void clear()
    {
        _encoding = "UTF-8";
        _standalone = true;
        _version = "1.0";
        _encodingSet = false;
        _standaloneSet = false;
    }

    public String toString()
    {
        String s = (new StringBuilder()).append("<?xml version=\"").append(_version).append("\"").toString();
        s = (new StringBuilder()).append(s).append(" encoding='").append(_encoding).append("'").toString();
        if(_standaloneSet)
        {
            if(_standalone)
                s = (new StringBuilder()).append(s).append(" standalone='yes'?>").toString();
            else
                s = (new StringBuilder()).append(s).append(" standalone='no'?>").toString();
        } else
        {
            s = (new StringBuilder()).append(s).append("?>").toString();
        }
        return s;
    }

    public boolean isStartDocument()
    {
        return true;
    }

    protected String _systemId;
    protected String _encoding;
    protected boolean _standalone;
    protected String _version;
    private boolean _encodingSet;
    private boolean _standaloneSet;
}
