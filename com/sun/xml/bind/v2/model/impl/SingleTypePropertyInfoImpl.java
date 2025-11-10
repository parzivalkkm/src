// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleTypePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.runtime.RuntimeNonElementRef;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.Transducer;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.util.*;
import javax.xml.bind.annotation.XmlList;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            PropertyInfoImpl, ClassInfoImpl, PropertySeed, RuntimeClassInfoImpl, 
//            ModelBuilder, Messages, RuntimeModelBuilder, RuntimeBuiltinLeafInfoImpl

abstract class SingleTypePropertyInfoImpl extends PropertyInfoImpl
{

    public SingleTypePropertyInfoImpl(ClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
        if(this instanceof RuntimePropertyInfo)
        {
            Accessor rawAcc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
            if(getAdapter() != null && !isCollection())
                rawAcc = rawAcc.adapt(((RuntimePropertyInfo)this).getAdapter());
            acc = rawAcc;
        } else
        {
            acc = null;
        }
    }

    public List ref()
    {
        return Collections.singletonList(getTarget());
    }

    public NonElement getTarget()
    {
        if(type == null)
        {
            if(!$assertionsDisabled && parent.builder == null)
                throw new AssertionError("this method must be called during the build stage");
            type = parent.builder.getTypeInfo(getIndividualType(), this);
        }
        return type;
    }

    public PropertyInfo getSource()
    {
        return this;
    }

    public void link()
    {
        super.link();
        if(!NonElement.ANYTYPE_NAME.equals(type.getTypeName()) && !type.isSimpleType() && id() != ID.IDREF)
            parent.builder.reportError(new IllegalAnnotationException(Messages.SIMPLE_TYPE_IS_REQUIRED.format(new Object[0]), seed));
        if(!isCollection() && seed.hasAnnotation(javax/xml/bind/annotation/XmlList))
            parent.builder.reportError(new IllegalAnnotationException(Messages.XMLLIST_ON_SINGLE_PROPERTY.format(new Object[0]), this));
    }

    public Accessor getAccessor()
    {
        return acc;
    }

    public Transducer getTransducer()
    {
        if(xducer == null)
        {
            xducer = RuntimeModelBuilder.createTransducer((RuntimeNonElementRef)this);
            if(xducer == null)
                xducer = RuntimeBuiltinLeafInfoImpl.STRING;
        }
        return xducer;
    }

    public volatile Collection ref()
    {
        return ref();
    }

    private NonElement type;
    private final Accessor acc;
    private Transducer xducer;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/SingleTypePropertyInfoImpl.desiredAssertionStatus();

}
