// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeTypeRefImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.core.PropertyInfo;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.Transducer;
import java.lang.reflect.Type;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeRefImpl, RuntimeModelBuilder, RuntimeElementPropertyInfoImpl

final class RuntimeTypeRefImpl extends TypeRefImpl
    implements RuntimeTypeRef
{

    public RuntimeTypeRefImpl(RuntimeElementPropertyInfoImpl elementPropertyInfo, QName elementName, Type type, boolean isNillable, String defaultValue)
    {
        super(elementPropertyInfo, elementName, type, isNillable, defaultValue);
    }

    public RuntimeNonElement getTarget()
    {
        return (RuntimeNonElement)super.getTarget();
    }

    public Transducer getTransducer()
    {
        return RuntimeModelBuilder.createTransducer(this);
    }

    public RuntimePropertyInfo getSource()
    {
        return (RuntimePropertyInfo)owner;
    }

    public volatile PropertyInfo getSource()
    {
        return getSource();
    }

    public volatile NonElement getTarget()
    {
        return getTarget();
    }
}
