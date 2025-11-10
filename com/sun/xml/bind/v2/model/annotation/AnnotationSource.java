// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSource.java

package com.sun.xml.bind.v2.model.annotation;

import java.lang.annotation.Annotation;

public interface AnnotationSource
{

    public abstract Annotation readAnnotation(Class class1);

    public abstract boolean hasAnnotation(Class class1);
}
