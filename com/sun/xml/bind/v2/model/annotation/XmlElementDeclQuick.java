// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementDeclQuick.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import javax.xml.bind.annotation.XmlElementDecl;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable

final class XmlElementDeclQuick extends Quick
    implements XmlElementDecl
{

    public XmlElementDeclQuick(Locatable upstream, XmlElementDecl core)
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
        return new XmlElementDeclQuick(upstream, (XmlElementDecl)core);
    }

    public Class annotationType()
    {
        return javax/xml/bind/annotation/XmlElementDecl;
    }

    public String name()
    {
        return core.name();
    }

    public Class scope()
    {
        return core.scope();
    }

    public String namespace()
    {
        return core.namespace();
    }

    public String defaultValue()
    {
        return core.defaultValue();
    }

    public String substitutionHeadNamespace()
    {
        return core.substitutionHeadNamespace();
    }

    public String substitutionHeadName()
    {
        return core.substitutionHeadName();
    }

    private final XmlElementDecl core;
}
