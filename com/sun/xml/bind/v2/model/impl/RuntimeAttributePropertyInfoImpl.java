// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeAttributePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.core.PropertyInfo;
import com.sun.xml.bind.v2.model.runtime.*;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            AttributePropertyInfoImpl, RuntimeClassInfoImpl, PropertySeed

class RuntimeAttributePropertyInfoImpl extends AttributePropertyInfoImpl
    implements RuntimeAttributePropertyInfo
{

    RuntimeAttributePropertyInfoImpl(RuntimeClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
    }

    public boolean elementOnlyContent()
    {
        return true;
    }

    public RuntimeNonElement getTarget()
    {
        return (RuntimeNonElement)super.getTarget();
    }

    public List ref()
    {
        return super.ref();
    }

    public RuntimePropertyInfo getSource()
    {
        return this;
    }

    public void link()
    {
        getTransducer();
        super.link();
    }

    public volatile NonElement getTarget()
    {
        return getTarget();
    }

    public volatile Collection ref()
    {
        return ref();
    }

    public volatile PropertyInfo getSource()
    {
        return getSource();
    }

    public volatile Type getIndividualType()
    {
        return (Type)super.getIndividualType();
    }

    public volatile Type getRawType()
    {
        return (Type)super.getRawType();
    }
}
