// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlRootElementQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlRootElement;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlRootElementQuick extends Quick
    implements XmlRootElement
{

    public XmlRootElementQuick(Locatable upstream, XmlRootElement core)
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
        return new XmlRootElementQuick(upstream, (XmlRootElement)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlRootElement;
    }

    public String name()
    {
        return core.name();
    }

    public String namespace()
    {
        return core.namespace();
    }

    private final XmlRootElement core;
}
