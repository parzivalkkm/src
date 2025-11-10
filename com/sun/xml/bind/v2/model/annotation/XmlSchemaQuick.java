// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchemaQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.*;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlSchemaQuick extends Quick
    implements XmlSchema
{

    public XmlSchemaQuick(Locatable upstream, XmlSchema core)
    {
        super(upstream);
        this.core = core;
    }

    protected Annotation getAnnotation()
    {
        return core;
    }

    protected Quick newInstance(Locatable upstream, Annotation core)
    {
        return new XmlSchemaQuick(upstream, (XmlSchema)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlSchema;
    }

    public String location()
    {
        return core.location();
    }

    public String namespace()
    {
        return core.namespace();
    }

    public XmlNs[] xmlns()
    {
        return core.xmlns();
    }

    public XmlNsForm elementFormDefault()
    {
        return core.elementFormDefault();
    }

    public XmlNsForm attributeFormDefault()
    {
        return core.attributeFormDefault();
    }

    private final XmlSchema core;
}
