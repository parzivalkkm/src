// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Adapter.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.nav.Navigator;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

public class Adapter
{

    public Adapter(XmlJavaTypeAdapter spec, AnnotationReader reader, Navigator nav)
    {
        this(nav.asDecl(reader.getClassValue(spec, "value")), nav);
    }

    public Adapter(Object adapterType, Navigator nav)
    {
        this.adapterType = adapterType;
        Object baseClass = nav.getBaseClass(nav.use(adapterType), nav.asDecl(javax/xml/bind/annotation/adapters/XmlAdapter));
        if(!$assertionsDisabled && baseClass == null)
            throw new AssertionError();
        if(nav.isParameterizedType(baseClass))
            defaultType = nav.getTypeArgument(baseClass, 0);
        else
            defaultType = nav.ref(java/lang/Object);
        if(nav.isParameterizedType(baseClass))
            customType = nav.getTypeArgument(baseClass, 1);
        else
            customType = nav.ref(java/lang/Object);
    }

    public final Object adapterType;
    public final Object defaultType;
    public final Object customType;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/core/Adapter.desiredAssertionStatus();

}
