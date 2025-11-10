// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parameter.java

package com.google.common.reflect;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.Iterator;

// Referenced classes of package com.google.common.reflect:
//            Invokable, TypeToken

public final class Parameter
    implements AnnotatedElement
{

    Parameter(Invokable declaration, int position, TypeToken type, Annotation annotations[])
    {
        this.declaration = declaration;
        this.position = position;
        this.type = type;
        this.annotations = ImmutableList.copyOf(annotations);
    }

    public TypeToken getType()
    {
        return type;
    }

    public Invokable getDeclaringInvokable()
    {
        return declaration;
    }

    public boolean isAnnotationPresent(Class annotationType)
    {
        return getAnnotation(annotationType) != null;
    }

    public Annotation getAnnotation(Class annotationType)
    {
        Preconditions.checkNotNull(annotationType);
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = annotations.iterator(); unmodifiableiterator.hasNext();)
        {
            Annotation annotation = (Annotation)unmodifiableiterator.next();
            if(annotationType.isInstance(annotation))
                return (Annotation)annotationType.cast(annotation);
        }

        return null;
    }

    public Annotation[] getAnnotations()
    {
        return getDeclaredAnnotations();
    }

    public Annotation[] getAnnotationsByType(Class annotationType)
    {
        return getDeclaredAnnotationsByType(annotationType);
    }

    public Annotation[] getDeclaredAnnotations()
    {
        return (Annotation[])annotations.toArray(new Annotation[annotations.size()]);
    }

    public Annotation getDeclaredAnnotation(Class annotationType)
    {
        Preconditions.checkNotNull(annotationType);
        return (Annotation)FluentIterable.from(annotations).filter(annotationType).first().orNull();
    }

    public Annotation[] getDeclaredAnnotationsByType(Class annotationType)
    {
        return (Annotation[])FluentIterable.from(annotations).filter(annotationType).toArray(annotationType);
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof Parameter)
        {
            Parameter that = (Parameter)obj;
            return position == that.position && declaration.equals(that.declaration);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return position;
    }

    public String toString()
    {
        return (new StringBuilder()).append(type).append(" arg").append(position).toString();
    }

    private final Invokable declaration;
    private final int position;
    private final TypeToken type;
    private final ImmutableList annotations;
}
