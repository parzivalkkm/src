// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchemaTypeQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlSchemaType;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlSchemaTypeQuick extends Quick
    implements XmlSchemaType
{

    public XmlSchemaTypeQuick(Locatable upstream, XmlSchemaType core)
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
        return new XmlSchemaTypeQuick(upstream, (XmlSchemaType)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlSchemaType;
    }

    public String name()
    {
        return core.name();
    }

    public Class type()
    {
        return core.type();
    }

    public String namespace()
    {
        return core.namespace();
    }

    private final XmlSchemaType core;
}
