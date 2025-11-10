// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAttributeQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlAttribute;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlAttributeQuick extends Quick
    implements XmlAttribute
{

    public XmlAttributeQuick(Locatable upstream, XmlAttribute core)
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
        return new XmlAttributeQuick(upstream, (XmlAttribute)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlAttribute;
    }

    public String name()
    {
        return core.name();
    }

    public String namespace()
    {
        return core.namespace();
    }

    public boolean required()
    {
        return core.required();
    }

    private final XmlAttribute core;
}
