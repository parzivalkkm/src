// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlEnumQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlEnum;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlEnumQuick extends Quick
    implements XmlEnum
{

    public XmlEnumQuick(Locatable upstream, XmlEnum core)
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
        return new XmlEnumQuick(upstream, (XmlEnum)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlEnum;
    }

    public Class value()
    {
        return core.value();
    }

    private final XmlEnum core;
}
