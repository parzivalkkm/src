// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeTypeInfoSetImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.core.ElementInfo;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.runtime.*;
import java.lang.reflect.Type;
import java.util.Map;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoSetImpl, RuntimeElementInfoImpl, Utils, RuntimeBuiltinLeafInfoImpl, 
//            RuntimeAnyTypeImpl, ElementInfoImpl

final class RuntimeTypeInfoSetImpl extends TypeInfoSetImpl
    implements RuntimeTypeInfoSet
{

    public RuntimeTypeInfoSetImpl(AnnotationReader reader)
    {
        super(Utils.REFLECTION_NAVIGATOR, reader, RuntimeBuiltinLeafInfoImpl.LEAVES);
    }

    protected RuntimeNonElement createAnyType()
    {
        return RuntimeAnyTypeImpl.theInstance;
    }

    public RuntimeNonElement getTypeInfo(Type type)
    {
        return (RuntimeNonElement)super.getTypeInfo(type);
    }

    public RuntimeNonElement getAnyTypeInfo()
    {
        return (RuntimeNonElement)super.getAnyTypeInfo();
    }

    public RuntimeNonElement getClassInfo(Class clazz)
    {
        return (RuntimeNonElement)super.getClassInfo(clazz);
    }

    public Map beans()
    {
        return super.beans();
    }

    public Map builtins()
    {
        return super.builtins();
    }

    public Map enums()
    {
        return super.enums();
    }

    public Map arrays()
    {
        return super.arrays();
    }

    public RuntimeElementInfoImpl getElementInfo(Class scope, QName name)
    {
        return (RuntimeElementInfoImpl)super.getElementInfo(scope, name);
    }

    public Map getElementMappings(Class scope)
    {
        return super.getElementMappings(scope);
    }

    public Iterable getAllElements()
    {
        return super.getAllElements();
    }

    public volatile Map getElementMappings(Object obj)
    {
        return getElementMappings((Class)obj);
    }

    public volatile ElementInfoImpl getElementInfo(Object obj, QName qname)
    {
        return getElementInfo((Class)obj, qname);
    }

    public volatile NonElement getClassInfo(Object obj)
    {
        return getClassInfo((Class)obj);
    }

    public volatile NonElement getAnyTypeInfo()
    {
        return getAnyTypeInfo();
    }

    public volatile NonElement getTypeInfo(Object obj)
    {
        return getTypeInfo((Type)obj);
    }

    protected volatile NonElement createAnyType()
    {
        return createAnyType();
    }

    public volatile ElementInfo getElementInfo(Object obj, QName qname)
    {
        return getElementInfo((Class)obj, qname);
    }

    public volatile RuntimeElementInfo getElementInfo(Class class1, QName qname)
    {
        return getElementInfo(class1, qname);
    }
}
