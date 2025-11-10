// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ERPropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            PropertyInfoImpl, ClassInfoImpl, PropertySeed, Messages, 
//            ModelBuilder

abstract class ERPropertyInfoImpl extends PropertyInfoImpl
{

    public ERPropertyInfoImpl(ClassInfoImpl classInfo, PropertySeed propertySeed)
    {
        super(classInfo, propertySeed);
        XmlElementWrapper e = (XmlElementWrapper)seed.readAnnotation(javax/xml/bind/annotation/XmlElementWrapper);
        boolean nil = false;
        boolean required = false;
        if(!isCollection())
        {
            xmlName = null;
            if(e != null)
                classInfo.builder.reportError(new IllegalAnnotationException(Messages.XML_ELEMENT_WRAPPER_ON_NON_COLLECTION.format(new Object[] {
                    (new StringBuilder()).append(nav().getClassName(parent.getClazz())).append('.').append(seed.getName()).toString()
                }), e));
        } else
        if(e != null)
        {
            xmlName = calcXmlName(e);
            nil = e.nillable();
            required = e.required();
        } else
        {
            xmlName = null;
        }
        wrapperNillable = nil;
        wrapperRequired = required;
    }

    public final QName getXmlName()
    {
        return xmlName;
    }

    public final boolean isCollectionNillable()
    {
        return wrapperNillable;
    }

    public final boolean isCollectionRequired()
    {
        return wrapperRequired;
    }

    private final QName xmlName;
    private final boolean wrapperNillable;
    private final boolean wrapperRequired;
}
