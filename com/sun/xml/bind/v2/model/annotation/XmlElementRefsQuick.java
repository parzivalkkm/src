// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementRefsQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlElementRefs;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlElementRefsQuick extends Quick
    implements XmlElementRefs
{

    public XmlElementRefsQuick(Locatable upstream, XmlElementRefs core)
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
        return new XmlElementRefsQuick(upstream, (XmlElementRefs)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlElementRefs;
    }

    public XmlElementRef[] value()
    {
        return core.value();
    }

    private final XmlElementRefs core;
}
