// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlTypeQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlType;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlTypeQuick extends Quick
    implements XmlType
{

    public XmlTypeQuick(Locatable upstream, XmlType core)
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
        return new XmlTypeQuick(upstream, (XmlType)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlType;
    }

    public String name()
    {
        return core.name();
    }

    public String namespace()
    {
        return core.namespace();
    }

    public String[] propOrder()
    {
        return core.propOrder();
    }

    public Class factoryClass()
    {
        return core.factoryClass();
    }

    public String factoryMethod()
    {
        return core.factoryMethod();
    }

    private final XmlType core;
}
