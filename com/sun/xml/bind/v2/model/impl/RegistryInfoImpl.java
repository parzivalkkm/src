// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegistryInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.ContextFactory;
import com.sun.xml.bind.v2.model.annotation.*;
import com.sun.xml.bind.v2.model.core.RegistryInfo;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.Location;
import java.util.*;
import javax.xml.bind.annotation.XmlElementDecl;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ModelBuilder, ElementInfoImpl, Messages, TypeInfoSetImpl

final class RegistryInfoImpl
    implements Locatable, RegistryInfo
{

    RegistryInfoImpl(ModelBuilder builder, Locatable upstream, Object registryClass)
    {
        nav = builder.nav;
        this.registryClass = registryClass;
        this.upstream = upstream;
        builder.registries.put(getPackageName(), this);
        if(nav.getDeclaredField(registryClass, "_useJAXBProperties") != null)
        {
            builder.reportError(new IllegalAnnotationException(Messages.MISSING_JAXB_PROPERTIES.format(new Object[] {
                getPackageName()
            }), this));
            return;
        }
        Iterator iterator = nav.getDeclaredMethods(registryClass).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object m = iterator.next();
            XmlElementDecl em = (XmlElementDecl)builder.reader.getMethodAnnotation(javax/xml/bind/annotation/XmlElementDecl, m, this);
            if(em == null)
            {
                if(nav.getMethodName(m).startsWith("create"))
                    references.add(builder.getTypeInfo(nav.getReturnType(m), new MethodLocatable(this, m, nav)));
                continue;
            }
            ElementInfoImpl ei;
            try
            {
                ei = builder.createElementInfo(this, m);
            }
            catch(IllegalAnnotationException e)
            {
                builder.reportError(e);
                continue;
            }
            builder.typeInfoSet.add(ei, builder);
            references.add(ei);
        } while(true);
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    public Location getLocation()
    {
        return nav.getClassLocation(registryClass);
    }

    public Set getReferences()
    {
        return references;
    }

    public String getPackageName()
    {
        return nav.getPackageName(registryClass);
    }

    public Object getClazz()
    {
        return registryClass;
    }

    final Object registryClass;
    private final Locatable upstream;
    private final Navigator nav;
    private final Set references = new LinkedHashSet();
}
