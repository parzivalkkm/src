// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeElementInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.Transducer;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.*;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ElementInfoImpl, RuntimeModelBuilder, RegistryInfoImpl, Utils

final class RuntimeElementInfoImpl extends ElementInfoImpl
    implements RuntimeElementInfo
{
    class RuntimePropertyImpl extends ElementInfoImpl.PropertyImpl
        implements RuntimeElementPropertyInfo, RuntimeTypeRef
    {

        public Accessor getAccessor()
        {
            if(adapterType == null)
                return Accessor.JAXB_ELEMENT_VALUE;
            else
                return Accessor.JAXB_ELEMENT_VALUE.adapt((Class)getAdapter().defaultType, adapterType);
        }

        public Type getRawType()
        {
            return java/util/Collection;
        }

        public Type getIndividualType()
        {
            return (Type)getContentType().getType();
        }

        public boolean elementOnlyContent()
        {
            return false;
        }

        public List getTypes()
        {
            return Collections.singletonList(this);
        }

        public List ref()
        {
            return super.ref();
        }

        public RuntimeNonElement getTarget()
        {
            return (RuntimeNonElement)super.getTarget();
        }

        public RuntimePropertyInfo getSource()
        {
            return this;
        }

        public Transducer getTransducer()
        {
            return RuntimeModelBuilder.createTransducer(this);
        }

        public volatile PropertyInfo getSource()
        {
            return getSource();
        }

        public volatile NonElement getTarget()
        {
            return getTarget();
        }

        public volatile Collection ref()
        {
            return ref();
        }

        final RuntimeElementInfoImpl this$0;

        RuntimePropertyImpl()
        {
            this.this$0 = RuntimeElementInfoImpl.this;
            super(RuntimeElementInfoImpl.this);
        }
    }


    public RuntimeElementInfoImpl(RuntimeModelBuilder modelBuilder, RegistryInfoImpl registry, Method method)
        throws IllegalAnnotationException
    {
        super(modelBuilder, registry, method);
        Adapter a = getProperty().getAdapter();
        if(a != null)
            adapterType = (Class)a.adapterType;
        else
            adapterType = null;
    }

    protected ElementInfoImpl.PropertyImpl createPropertyImpl()
    {
        return new RuntimePropertyImpl();
    }

    public RuntimeElementPropertyInfo getProperty()
    {
        return (RuntimeElementPropertyInfo)super.getProperty();
    }

    public Class getType()
    {
        return (Class)Utils.REFLECTION_NAVIGATOR.erasure(super.getType());
    }

    public RuntimeClassInfo getScope()
    {
        return (RuntimeClassInfo)super.getScope();
    }

    public RuntimeNonElement getContentType()
    {
        return (RuntimeNonElement)super.getContentType();
    }

    public volatile ClassInfo getScope()
    {
        return getScope();
    }

    public volatile Object getType()
    {
        return getType();
    }

    public volatile NonElement getContentType()
    {
        return getContentType();
    }

    public volatile ElementPropertyInfo getProperty()
    {
        return getProperty();
    }

    private final Class adapterType;

}
