// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.api.impl.NameConverter;
import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.TypeInfo;
import com.sun.xml.bind.v2.model.nav.Navigator;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ModelBuilder, TypeInfoSetImpl

abstract class TypeInfoImpl
    implements TypeInfo, Locatable
{

    protected TypeInfoImpl(ModelBuilder builder, Locatable upstream)
    {
        this.builder = builder;
        owner = builder.typeInfoSet;
        this.upstream = upstream;
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    void link()
    {
        builder = null;
    }

    protected final Navigator nav()
    {
        return owner.nav;
    }

    protected final AnnotationReader reader()
    {
        return owner.reader;
    }

    protected final QName parseElementName(Object clazz)
    {
        XmlRootElement e = (XmlRootElement)reader().getClassAnnotation(javax/xml/bind/annotation/XmlRootElement, clazz, this);
        if(e == null)
            return null;
        String local = e.name();
        if(local.equals("##default"))
            local = NameConverter.standard.toVariableName(nav().getClassShortName(clazz));
        String nsUri = e.namespace();
        if(nsUri.equals("##default"))
        {
            XmlSchema xs = (XmlSchema)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, clazz, this);
            if(xs != null)
                nsUri = xs.namespace();
            else
                nsUri = builder.defaultNsUri;
        }
        return new QName(nsUri.intern(), local.intern());
    }

    protected final QName parseTypeName(Object clazz)
    {
        return parseTypeName(clazz, (XmlType)reader().getClassAnnotation(javax/xml/bind/annotation/XmlType, clazz, this));
    }

    protected final QName parseTypeName(Object clazz, XmlType t)
    {
        String nsUri = "##default";
        String local = "##default";
        if(t != null)
        {
            nsUri = t.namespace();
            local = t.name();
        }
        if(local.length() == 0)
            return null;
        if(local.equals("##default"))
            local = NameConverter.standard.toVariableName(nav().getClassShortName(clazz));
        if(nsUri.equals("##default"))
        {
            XmlSchema xs = (XmlSchema)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, clazz, this);
            if(xs != null)
                nsUri = xs.namespace();
            else
                nsUri = builder.defaultNsUri;
        }
        return new QName(nsUri.intern(), local.intern());
    }

    private final Locatable upstream;
    protected final TypeInfoSetImpl owner;
    protected ModelBuilder builder;
}
