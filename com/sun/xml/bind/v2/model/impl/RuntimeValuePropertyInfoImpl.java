// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeValuePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.core.PropertyInfo;
import com.sun.xml.bind.v2.model.runtime.*;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ValuePropertyInfoImpl, RuntimeClassInfoImpl, PropertySeed

final class RuntimeValuePropertyInfoImpl extends ValuePropertyInfoImpl
    implements RuntimeValuePropertyInfo
{

    RuntimeValuePropertyInfoImpl(RuntimeClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
    }

    public boolean elementOnlyContent()
    {
        return false;
    }

    public RuntimePropertyInfo getSource()
    {
        return (RuntimePropertyInfo)super.getSource();
    }

    public RuntimeNonElement getTarget()
    {
        return (RuntimeNonElement)super.getTarget();
    }

    public List ref()
    {
        return super.ref();
    }

    public void link()
    {
        getTransducer();
        super.link();
    }

    public volatile Collection ref()
    {
        return ref();
    }

    public volatile PropertyInfo getSource()
    {
        return getSource();
    }

    public volatile NonElement getTarget()
    {
        return getTarget();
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
