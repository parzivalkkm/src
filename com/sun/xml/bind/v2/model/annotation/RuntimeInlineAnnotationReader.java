// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeInlineAnnotationReader.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            AbstractInlineAnnotationReaderImpl, RuntimeAnnotationReader, Locatable, LocatableAnnotation, 
//            Messages

public final class RuntimeInlineAnnotationReader extends AbstractInlineAnnotationReaderImpl
    implements RuntimeAnnotationReader
{

    public RuntimeInlineAnnotationReader()
    {
    }

    public Annotation getFieldAnnotation(Class annotation, Field field, Locatable srcPos)
    {
        return LocatableAnnotation.create(field.getAnnotation(annotation), srcPos);
    }

    public boolean hasFieldAnnotation(Class annotationType, Field field)
    {
        return field.isAnnotationPresent(annotationType);
    }

    public boolean hasClassAnnotation(Class clazz, Class annotationType)
    {
        return clazz.isAnnotationPresent(annotationType);
    }

    public Annotation[] getAllFieldAnnotations(Field field, Locatable srcPos)
    {
        Annotation r[] = field.getAnnotations();
        for(int i = 0; i < r.length; i++)
            r[i] = LocatableAnnotation.create(r[i], srcPos);

        return r;
    }

    public Annotation getMethodAnnotation(Class annotation, Method method, Locatable srcPos)
    {
        return LocatableAnnotation.create(method.getAnnotation(annotation), srcPos);
    }

    public boolean hasMethodAnnotation(Class annotation, Method method)
    {
        return method.isAnnotationPresent(annotation);
    }

    public Annotation[] getAllMethodAnnotations(Method method, Locatable srcPos)
    {
        Annotation r[] = method.getAnnotations();
        for(int i = 0; i < r.length; i++)
            r[i] = LocatableAnnotation.create(r[i], srcPos);

        return r;
    }

    public Annotation getMethodParameterAnnotation(Class annotation, Method method, int paramIndex, Locatable srcPos)
    {
        Annotation pa[] = method.getParameterAnnotations()[paramIndex];
        Annotation aannotation[] = pa;
        int i = aannotation.length;
        for(int j = 0; j < i; j++)
        {
            Annotation a = aannotation[j];
            if(a.annotationType() == annotation)
                return LocatableAnnotation.create(a, srcPos);
        }

        return null;
    }

    public Annotation getClassAnnotation(Class a, Class clazz, Locatable srcPos)
    {
        return LocatableAnnotation.create(clazz.getAnnotation(a), srcPos);
    }

    public Annotation getPackageAnnotation(Class a, Class clazz, Locatable srcPos)
    {
        Package p = clazz.getPackage();
        if(p == null)
            return null;
        Map cache = (Map)packageCache.get(a);
        if(cache == null)
        {
            cache = new HashMap();
            packageCache.put(a, cache);
        }
        if(cache.containsKey(p))
        {
            return (Annotation)cache.get(p);
        } else
        {
            Annotation ann = LocatableAnnotation.create(p.getAnnotation(a), srcPos);
            cache.put(p, ann);
            return ann;
        }
    }

    public Class getClassValue(Annotation a, String name)
    {
        try
        {
            return (Class)a.annotationType().getMethod(name, new Class[0]).invoke(a, new Object[0]);
        }
        catch(IllegalAccessException e)
        {
            throw new IllegalAccessError(e.getMessage());
        }
        catch(InvocationTargetException e)
        {
            throw new InternalError(Messages.CLASS_NOT_FOUND.format(new Object[] {
                a.annotationType(), e.getMessage()
            }));
        }
        catch(NoSuchMethodException e)
        {
            throw new NoSuchMethodError(e.getMessage());
        }
    }

    public Class[] getClassArrayValue(Annotation a, String name)
    {
        try
        {
            return (Class[])a.annotationType().getMethod(name, new Class[0]).invoke(a, new Object[0]);
        }
        catch(IllegalAccessException e)
        {
            throw new IllegalAccessError(e.getMessage());
        }
        catch(InvocationTargetException e)
        {
            throw new InternalError(e.getMessage());
        }
        catch(NoSuchMethodException e)
        {
            throw new NoSuchMethodError(e.getMessage());
        }
    }

    protected String fullName(Method m)
    {
        return (new StringBuilder()).append(m.getDeclaringClass().getName()).append('#').append(m.getName()).toString();
    }

    protected volatile String fullName(Object obj)
    {
        return fullName((Method)obj);
    }

    public volatile Object[] getClassArrayValue(Annotation annotation, String s)
    {
        return getClassArrayValue(annotation, s);
    }

    public volatile Object getClassValue(Annotation annotation, String s)
    {
        return getClassValue(annotation, s);
    }

    public volatile Annotation getPackageAnnotation(Class class1, Object obj, Locatable locatable)
    {
        return getPackageAnnotation(class1, (Class)obj, locatable);
    }

    public volatile Annotation getClassAnnotation(Class class1, Object obj, Locatable locatable)
    {
        return getClassAnnotation(class1, (Class)obj, locatable);
    }

    public volatile Annotation getMethodParameterAnnotation(Class class1, Object obj, int i, Locatable locatable)
    {
        return getMethodParameterAnnotation(class1, (Method)obj, i, locatable);
    }

    public volatile boolean hasMethodAnnotation(Class class1, Object obj)
    {
        return hasMethodAnnotation(class1, (Method)obj);
    }

    public volatile Annotation getMethodAnnotation(Class class1, Object obj, Locatable locatable)
    {
        return getMethodAnnotation(class1, (Method)obj, locatable);
    }

    public volatile Annotation[] getAllMethodAnnotations(Object obj, Locatable locatable)
    {
        return getAllMethodAnnotations((Method)obj, locatable);
    }

    public volatile Annotation[] getAllFieldAnnotations(Object obj, Locatable locatable)
    {
        return getAllFieldAnnotations((Field)obj, locatable);
    }

    public volatile boolean hasClassAnnotation(Object obj, Class class1)
    {
        return hasClassAnnotation((Class)obj, class1);
    }

    public volatile boolean hasFieldAnnotation(Class class1, Object obj)
    {
        return hasFieldAnnotation(class1, (Field)obj);
    }

    public volatile Annotation getFieldAnnotation(Class class1, Object obj, Locatable locatable)
    {
        return getFieldAnnotation(class1, (Field)obj, locatable);
    }

    private final Map packageCache = new HashMap();
}
