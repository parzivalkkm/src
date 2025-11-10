// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocatableAnnotation.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.runtime.Location;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Quick, Locatable, SecureLoader, Init

public class LocatableAnnotation
    implements InvocationHandler, Locatable, Location
{

    public static Annotation create(Annotation annotation, Locatable parentSourcePos)
    {
        if(annotation == null)
            return null;
        Class type = annotation.annotationType();
        if(quicks.containsKey(type))
            return ((Quick)quicks.get(type)).newInstance(parentSourcePos, annotation);
        ClassLoader cl = SecureLoader.getClassClassLoader(com/sun/xml/bind/v2/model/annotation/LocatableAnnotation);
        try
        {
            Class loadableT = Class.forName(type.getName(), false, cl);
            if(loadableT != type)
                return annotation;
        }
        catch(ClassNotFoundException e)
        {
            return annotation;
        }
        catch(IllegalArgumentException e)
        {
            return annotation;
        }
        return (Annotation)Proxy.newProxyInstance(cl, new Class[] {
            type, com/sun/xml/bind/v2/model/annotation/Locatable
        }, new LocatableAnnotation(annotation, parentSourcePos));
    }

    LocatableAnnotation(Annotation core, Locatable upstream)
    {
        this.core = core;
        this.upstream = upstream;
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    public Location getLocation()
    {
        return this;
    }

    public Object invoke(Object proxy, Method method, Object args[])
        throws Throwable
    {
        try
        {
            if(method.getDeclaringClass() == com/sun/xml/bind/v2/model/annotation/Locatable)
                return method.invoke(this, args);
        }
        catch(InvocationTargetException e)
        {
            if(e.getTargetException() != null)
                throw e.getTargetException();
            else
                throw e;
        }
        if(Modifier.isStatic(method.getModifiers()))
            throw new IllegalArgumentException();
        else
            return method.invoke(core, args);
    }

    public String toString()
    {
        return core.toString();
    }

    private final Annotation core;
    private final Locatable upstream;
    private static final Map quicks;

    static 
    {
        quicks = new HashMap();
        Quick aquick[] = Init.getAll();
        int i = aquick.length;
        for(int j = 0; j < i; j++)
        {
            Quick q = aquick[j];
            quicks.put(q.annotationType(), q);
        }

    }
}
