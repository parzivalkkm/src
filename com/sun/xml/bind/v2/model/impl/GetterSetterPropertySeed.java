// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GetterSetterPropertySeed.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;
import java.beans.Introspector;
import java.lang.annotation.Annotation;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            PropertySeed, ClassInfoImpl

class GetterSetterPropertySeed
    implements PropertySeed
{

    GetterSetterPropertySeed(ClassInfoImpl parent, Object getter, Object setter)
    {
        this.parent = parent;
        this.getter = getter;
        this.setter = setter;
        if(getter == null && setter == null)
            throw new IllegalArgumentException();
        else
            return;
    }

    public Object getRawType()
    {
        if(getter != null)
            return parent.nav().getReturnType(getter);
        else
            return parent.nav().getMethodParameters(setter)[0];
    }

    public Annotation readAnnotation(Class annotation)
    {
        return parent.reader().getMethodAnnotation(annotation, getter, setter, this);
    }

    public boolean hasAnnotation(Class annotationType)
    {
        return parent.reader().hasMethodAnnotation(annotationType, getName(), getter, setter, this);
    }

    public String getName()
    {
        if(getter != null)
            return getName(getter);
        else
            return getName(setter);
    }

    private String getName(Object m)
    {
        String seed = parent.nav().getMethodName(m);
        String lseed = seed.toLowerCase();
        if(lseed.startsWith("get") || lseed.startsWith("set"))
            return camelize(seed.substring(3));
        if(lseed.startsWith("is"))
            return camelize(seed.substring(2));
        else
            return seed;
    }

    private static String camelize(String s)
    {
        return Introspector.decapitalize(s);
    }

    public Locatable getUpstream()
    {
        return parent;
    }

    public Location getLocation()
    {
        if(getter != null)
            return parent.nav().getMethodLocation(getter);
        else
            return parent.nav().getMethodLocation(setter);
    }

    protected final Object getter;
    protected final Object setter;
    private ClassInfoImpl parent;
}
