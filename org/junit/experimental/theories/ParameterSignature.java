// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterSignature.java

package org.junit.experimental.theories;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;

public class ParameterSignature
{

    private static Map buildConvertableTypesMap()
    {
        Map map = new HashMap();
        putSymmetrically(map, Boolean.TYPE, java/lang/Boolean);
        putSymmetrically(map, Byte.TYPE, java/lang/Byte);
        putSymmetrically(map, Short.TYPE, java/lang/Short);
        putSymmetrically(map, Character.TYPE, java/lang/Character);
        putSymmetrically(map, Integer.TYPE, java/lang/Integer);
        putSymmetrically(map, Long.TYPE, java/lang/Long);
        putSymmetrically(map, Float.TYPE, java/lang/Float);
        putSymmetrically(map, Double.TYPE, java/lang/Double);
        return Collections.unmodifiableMap(map);
    }

    private static void putSymmetrically(Map map, Object a, Object b)
    {
        map.put(a, b);
        map.put(b, a);
    }

    public static ArrayList signatures(Method method)
    {
        return signatures(method.getParameterTypes(), method.getParameterAnnotations());
    }

    public static List signatures(Constructor constructor)
    {
        return signatures(constructor.getParameterTypes(), constructor.getParameterAnnotations());
    }

    private static ArrayList signatures(Class parameterTypes[], Annotation parameterAnnotations[][])
    {
        ArrayList sigs = new ArrayList();
        for(int i = 0; i < parameterTypes.length; i++)
            sigs.add(new ParameterSignature(parameterTypes[i], parameterAnnotations[i]));

        return sigs;
    }

    private ParameterSignature(Class type, Annotation annotations[])
    {
        this.type = type;
        this.annotations = annotations;
    }

    public boolean canAcceptValue(Object candidate)
    {
        return candidate != null ? canAcceptType(candidate.getClass()) : !type.isPrimitive();
    }

    public boolean canAcceptType(Class candidate)
    {
        return type.isAssignableFrom(candidate) || isAssignableViaTypeConversion(type, candidate);
    }

    public boolean canPotentiallyAcceptType(Class candidate)
    {
        return candidate.isAssignableFrom(type) || isAssignableViaTypeConversion(candidate, type) || canAcceptType(candidate);
    }

    private boolean isAssignableViaTypeConversion(Class targetType, Class candidate)
    {
        if(CONVERTABLE_TYPES_MAP.containsKey(candidate))
        {
            Class wrapperClass = (Class)CONVERTABLE_TYPES_MAP.get(candidate);
            return targetType.isAssignableFrom(wrapperClass);
        } else
        {
            return false;
        }
    }

    public Class getType()
    {
        return type;
    }

    public List getAnnotations()
    {
        return Arrays.asList(annotations);
    }

    public boolean hasAnnotation(Class type)
    {
        return getAnnotation(type) != null;
    }

    public Annotation findDeepAnnotation(Class annotationType)
    {
        Annotation annotations2[] = annotations;
        return findDeepAnnotation(annotations2, annotationType, 3);
    }

    private Annotation findDeepAnnotation(Annotation annotations[], Class annotationType, int depth)
    {
        if(depth == 0)
            return null;
        Annotation arr$[] = annotations;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Annotation each = arr$[i$];
            if(annotationType.isInstance(each))
                return (Annotation)annotationType.cast(each);
            Annotation candidate = findDeepAnnotation(each.annotationType().getAnnotations(), annotationType, depth - 1);
            if(candidate != null)
                return (Annotation)annotationType.cast(candidate);
        }

        return null;
    }

    public Annotation getAnnotation(Class annotationType)
    {
        for(Iterator i$ = getAnnotations().iterator(); i$.hasNext();)
        {
            Annotation each = (Annotation)i$.next();
            if(annotationType.isInstance(each))
                return (Annotation)annotationType.cast(each);
        }

        return null;
    }

    private static final Map CONVERTABLE_TYPES_MAP = buildConvertableTypesMap();
    private final Class type;
    private final Annotation annotations[];

}
