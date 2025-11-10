// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlValueQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlValue;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlValueQuick extends Quick
    implements XmlValue
{

    public XmlValueQuick(Locatable upstream, XmlValue core)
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
        return new XmlValueQuick(upstream, (XmlValue)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlValue;
    }

    private final XmlValue core;
}
