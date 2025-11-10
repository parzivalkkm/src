// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementRefQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlElementRef;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlElementRefQuick extends Quick
    implements XmlElementRef
{

    public XmlElementRefQuick(Locatable upstream, XmlElementRef core)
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
        return new XmlElementRefQuick(upstream, (XmlElementRef)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlElementRef;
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

    public boolean required()
    {
        return core.required();
    }

    private final XmlElementRef core;
}
