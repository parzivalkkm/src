// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntityReferenceEvent.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.EntityDeclaration;
import javax.xml.stream.events.EntityReference;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class EntityReferenceEvent extends EventBase
    implements EntityReference
{

    public EntityReferenceEvent()
    {
        init();
    }

    public EntityReferenceEvent(String entityName, EntityDeclaration entityDeclaration)
    {
        init();
        _entityName = entityName;
        _entityDeclaration = entityDeclaration;
    }

    public String getName()
    {
        return _entityName;
    }

    public EntityDeclaration getDeclaration()
    {
        return _entityDeclaration;
    }

    public void setName(String name)
    {
        _entityName = name;
    }

    public void setDeclaration(EntityDeclaration declaration)
    {
        _entityDeclaration = declaration;
    }

    public String toString()
    {
        String text = _entityDeclaration.getReplacementText();
        if(text == null)
            text = "";
        return (new StringBuilder()).append("&").append(getName()).append(";='").append(text).append("'").toString();
    }

    protected void init()
    {
        setEventType(9);
    }

    private EntityDeclaration _entityDeclaration;
    private String _entityName;
}
