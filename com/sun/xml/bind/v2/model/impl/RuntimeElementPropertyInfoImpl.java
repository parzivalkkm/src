// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeElementPropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.runtime.RuntimeElementPropertyInfo;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ElementPropertyInfoImpl, RuntimeTypeRefImpl, RuntimeClassInfoImpl, PropertySeed, 
//            TypeRefImpl

class RuntimeElementPropertyInfoImpl extends ElementPropertyInfoImpl
    implements RuntimeElementPropertyInfo
{

    RuntimeElementPropertyInfoImpl(RuntimeClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
        Accessor rawAcc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
        if(getAdapter() != null && !isCollection())
            rawAcc = rawAcc.adapt(getAdapter());
        acc = rawAcc;
    }

    public Accessor getAccessor()
    {
        return acc;
    }

    public boolean elementOnlyContent()
    {
        return true;
    }

    public List ref()
    {
        return super.ref();
    }

    protected RuntimeTypeRefImpl createTypeRef(QName name, Type type, boolean isNillable, String defaultValue)
    {
        return new RuntimeTypeRefImpl(this, name, type, isNillable, defaultValue);
    }

    public List getTypes()
    {
        return super.getTypes();
    }

    protected volatile TypeRefImpl createTypeRef(QName qname, Object obj, boolean flag, String s)
    {
        return createTypeRef(qname, (Type)obj, flag, s);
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
