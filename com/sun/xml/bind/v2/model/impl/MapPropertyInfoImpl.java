// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapPropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import java.util.*;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            PropertyInfoImpl, ClassInfoImpl, PropertySeed, ModelBuilder

class MapPropertyInfoImpl extends PropertyInfoImpl
    implements MapPropertyInfo
{

    public MapPropertyInfoImpl(ClassInfoImpl ci, PropertySeed seed)
    {
        super(ci, seed);
        XmlElementWrapper xe = (XmlElementWrapper)seed.readAnnotation(javax/xml/bind/annotation/XmlElementWrapper);
        xmlName = calcXmlName(xe);
        nil = xe != null && xe.nillable();
        Object raw = getRawType();
        Object bt = nav().getBaseClass(raw, nav().asDecl(java/util/Map));
        if(!$assertionsDisabled && bt == null)
            throw new AssertionError();
        if(nav().isParameterizedType(bt))
        {
            keyType = nav().getTypeArgument(bt, 0);
            valueType = nav().getTypeArgument(bt, 1);
        } else
        {
            keyType = valueType = nav().ref(java/lang/Object);
        }
    }

    public Collection ref()
    {
        return Arrays.asList(new NonElement[] {
            getKeyType(), getValueType()
        });
    }

    public final PropertyKind kind()
    {
        return PropertyKind.MAP;
    }

    public QName getXmlName()
    {
        return xmlName;
    }

    public boolean isCollectionNillable()
    {
        return nil;
    }

    public NonElement getKeyType()
    {
        if(keyTypeInfo == null)
            keyTypeInfo = getTarget(keyType);
        return keyTypeInfo;
    }

    public NonElement getValueType()
    {
        if(valueTypeInfo == null)
            valueTypeInfo = getTarget(valueType);
        return valueTypeInfo;
    }

    public NonElement getTarget(Object type)
    {
        if(!$assertionsDisabled && parent.builder == null)
            throw new AssertionError("this method must be called during the build stage");
        else
            return parent.builder.getTypeInfo(type, this);
    }

    private final QName xmlName;
    private boolean nil;
    private final Object keyType;
    private final Object valueType;
    private NonElement keyTypeInfo;
    private NonElement valueTypeInfo;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/MapPropertyInfoImpl.desiredAssertionStatus();

}
