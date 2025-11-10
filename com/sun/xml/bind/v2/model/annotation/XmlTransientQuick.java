// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlTransientQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlTransient;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlTransientQuick extends Quick
    implements XmlTransient
{

    public XmlTransientQuick(Locatable upstream, XmlTransient core)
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
        return new XmlTransientQuick(upstream, (XmlTransient)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlTransient;
    }

    private final XmlTransient core;
}
