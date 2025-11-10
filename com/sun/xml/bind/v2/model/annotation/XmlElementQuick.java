// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlElement;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlElementQuick extends Quick
    implements XmlElement
{

    public XmlElementQuick(Locatable upstream, XmlElement core)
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
        return new XmlElementQuick(upstream, (XmlElement)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlElement;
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

    public String defaultValue()
    {
        return core.defaultValue();
    }

    public boolean required()
    {
        return core.required();
    }

    public boolean nillable()
    {
        return core.nillable();
    }

    private final XmlElement core;
}
