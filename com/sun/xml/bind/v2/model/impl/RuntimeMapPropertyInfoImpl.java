// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeMapPropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.runtime.RuntimeMapPropertyInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeNonElement;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            MapPropertyInfoImpl, RuntimeClassInfoImpl, PropertySeed

class RuntimeMapPropertyInfoImpl extends MapPropertyInfoImpl
    implements RuntimeMapPropertyInfo
{

    RuntimeMapPropertyInfoImpl(RuntimeClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
        acc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
    }

    public Accessor getAccessor()
    {
        return acc;
    }

    public boolean elementOnlyContent()
    {
        return true;
    }

    public RuntimeNonElement getKeyType()
    {
        return (RuntimeNonElement)super.getKeyType();
    }

    public RuntimeNonElement getValueType()
    {
        return (RuntimeNonElement)super.getValueType();
    }

    public List ref()
    {
        return (List)super.ref();
    }

    public volatile NonElement getValueType()
    {
        return getValueType();
    }

    public volatile NonElement getKeyType()
    {
        return getKeyType();
    }

    public volatile Collection ref()
    {
        return ref();
    }

    public volatile Type getIndividualType()
    {
        return (Type)super.getIndividualType();
    }

    public volatile Type getRawType()
    {
        return (Type)super.getRawType();
    }

    private final Accessor acc;
}
