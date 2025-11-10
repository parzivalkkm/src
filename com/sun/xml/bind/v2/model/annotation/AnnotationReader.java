// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationReader.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.model.core.ErrorHandler;
import java.lang.annotation.Annotation;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Locatable

public interface AnnotationReader
{

    public abstract void setErrorHandler(ErrorHandler errorhandler);

    public abstract Annotation getFieldAnnotation(Class class1, Object obj, Locatable locatable);

    public abstract boolean hasFieldAnnotation(Class class1, Object obj);

    public abstract boolean hasClassAnnotation(Object obj, Class class1);

    public abstract Annotation[] getAllFieldAnnotations(Object obj, Locatable locatable);

    public abstract Annotation getMethodAnnotation(Class class1, Object obj, Object obj1, Locatable locatable);

    public abstract boolean hasMethodAnnotation(Class class1, String s, Object obj, Object obj1, Locatable locatable);

    public abstract Annotation[] getAllMethodAnnotations(Object obj, Locatable locatable);

    public abstract Annotation getMethodAnnotation(Class class1, Object obj, Locatable locatable);

    public abstract boolean hasMethodAnnotation(Class class1, Object obj);

    public abstract Annotation getMethodParameterAnnotation(Class class1, Object obj, int i, Locatable locatable);

    public abstract Annotation getClassAnnotation(Class class1, Object obj, Locatable locatable);

    public abstract Annotation getPackageAnnotation(Class class1, Object obj, Locatable locatable);

    public abstract Object getClassValue(Annotation annotation, String s);

    public abstract Object[] getClassArrayValue(Annotation annotation, String s);
}
