// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Annotation.java

package org.jfree.chart.annotations;

import org.jfree.chart.event.AnnotationChangeListener;

public interface Annotation
{

    public abstract void addChangeListener(AnnotationChangeListener annotationchangelistener);

    public abstract void removeChangeListener(AnnotationChangeListener annotationchangelistener);
}
