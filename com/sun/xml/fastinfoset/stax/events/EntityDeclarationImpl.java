// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntityDeclarationImpl.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.EntityDeclaration;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class EntityDeclarationImpl extends EventBase
    implements EntityDeclaration
{

    public EntityDeclarationImpl()
    {
        init();
    }

    public EntityDeclarationImpl(String entityName, String replacement)
    {
        init();
        _entityName = entityName;
        _replacement = replacement;
    }

    public String getPublicId()
    {
        return _publicId;
    }

    public String getSystemId()
    {
        return _systemId;
    }

    public String getName()
    {
        return _entityName;
    }

    public String getNotationName()
    {
        return _notationName;
    }

    public String getReplacementText()
    {
        return _replacement;
    }

    public String getBaseURI()
    {
        return _baseURI;
    }

    public void setPublicId(String publicId)
    {
        _publicId = publicId;
    }

    public void setSystemId(String systemId)
    {
        _systemId = systemId;
    }

    public void setBaseURI(String baseURI)
    {
        _baseURI = baseURI;
    }

    public void setName(String entityName)
    {
        _entityName = entityName;
    }

    public void setReplacementText(String replacement)
    {
        _replacement = replacement;
    }

    public void setNotationName(String notationName)
    {
        _notationName = notationName;
    }

    protected void init()
    {
        setEventType(15);
    }

    private String _publicId;
    private String _systemId;
    private String _baseURI;
    private String _entityName;
    private String _replacement;
    private String _notationName;
}
