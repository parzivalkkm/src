// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Element.java

package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;

// Referenced classes of package com.google.common.reflect:
//            TypeToken

class Element extends AccessibleObject
    implements Member
{

    Element(AccessibleObject member)
    {
        Preconditions.checkNotNull(member);
        accessibleObject = member;
        this.member = (Member)member;
    }

    public TypeToken getOwnerType()
    {
        return TypeToken.of(getDeclaringClass());
    }

    public final boolean isAnnotationPresent(Class annotationClass)
    {
        return accessibleObject.isAnnotationPresent(annotationClass);
    }

    public final Annotation getAnnotation(Class annotationClass)
    {
        return accessibleObject.getAnnotation(annotationClass);
    }

    public final Annotation[] getAnnotations()
    {
        return accessibleObject.getAnnotations();
    }

    public final Annotation[] getDeclaredAnnotations()
    {
        return accessibleObject.getDeclaredAnnotations();
    }

    public final void setAccessible(boolean flag)
        throws SecurityException
    {
        accessibleObject.setAccessible(flag);
    }

    public final boolean isAccessible()
    {
        return accessibleObject.isAccessible();
    }

    public Class getDeclaringClass()
    {
        return member.getDeclaringClass();
    }

    public final String getName()
    {
        return member.getName();
    }

    public final int getModifiers()
    {
        return member.getModifiers();
    }

    public final boolean isSynthetic()
    {
        return member.isSynthetic();
    }

    public final boolean isPublic()
    {
        return Modifier.isPublic(getModifiers());
    }

    public final boolean isProtected()
    {
        return Modifier.isProtected(getModifiers());
    }

    public final boolean isPackagePrivate()
    {
        return !isPrivate() && !isPublic() && !isProtected();
    }

    public final boolean isPrivate()
    {
        return Modifier.isPrivate(getModifiers());
    }

    public final boolean isStatic()
    {
        return Modifier.isStatic(getModifiers());
    }

    public final boolean isFinal()
    {
        return Modifier.isFinal(getModifiers());
    }

    public final boolean isAbstract()
    {
        return Modifier.isAbstract(getModifiers());
    }

    public final boolean isNative()
    {
        return Modifier.isNative(getModifiers());
    }

    public final boolean isSynchronized()
    {
        return Modifier.isSynchronized(getModifiers());
    }

    final boolean isVolatile()
    {
        return Modifier.isVolatile(getModifiers());
    }

    final boolean isTransient()
    {
        return Modifier.isTransient(getModifiers());
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof Element)
        {
            Element that = (Element)obj;
            return getOwnerType().equals(that.getOwnerType()) && member.equals(that.member);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return member.hashCode();
    }

    public String toString()
    {
        return member.toString();
    }

    private final AccessibleObject accessibleObject;
    private final Member member;
}
