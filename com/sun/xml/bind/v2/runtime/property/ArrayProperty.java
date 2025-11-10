// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.Lister;
import java.lang.reflect.Type;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, Utils

abstract class ArrayProperty extends PropertyImpl
{

    protected ArrayProperty(JAXBContextImpl context, RuntimePropertyInfo prop)
    {
        super(context, prop);
        if(!$assertionsDisabled && !prop.isCollection())
            throw new AssertionError();
        lister = Lister.create((Type)Utils.REFLECTION_NAVIGATOR.erasure(prop.getRawType()), prop.id(), prop.getAdapter());
        if(!$assertionsDisabled && lister == null)
            throw new AssertionError();
        acc = prop.getAccessor().optimize(context);
        if(!$assertionsDisabled && acc == null)
            throw new AssertionError();
        else
            return;
    }

    public void reset(Object o)
        throws AccessorException
    {
        lister.reset(o, acc);
    }

    public final String getIdValue(Object bean)
    {
        return null;
    }

    protected final Accessor acc;
    protected final Lister lister;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/property/ArrayProperty.desiredAssertionStatus();

}
