// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeReferencePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.runtime.RuntimeReferencePropertyInfo;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Set;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ReferencePropertyInfoImpl, RuntimeClassInfoImpl, PropertySeed

class RuntimeReferencePropertyInfoImpl extends ReferencePropertyInfoImpl
    implements RuntimeReferencePropertyInfo
{

    public RuntimeReferencePropertyInfoImpl(RuntimeClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
        Accessor rawAcc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
        if(getAdapter() != null && !isCollection())
            rawAcc = rawAcc.adapt(getAdapter());
        acc = rawAcc;
    }

    public Set getElements()
    {
        return super.getElements();
    }

    public Set ref()
    {
        return super.ref();
    }

    public Accessor getAccessor()
    {
        return acc;
    }

    public boolean elementOnlyContent()
    {
        return !isMixed();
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
