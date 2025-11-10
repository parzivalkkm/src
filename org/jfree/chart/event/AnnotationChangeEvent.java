// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationChangeEvent.java

package org.jfree.chart.event;

import org.jfree.chart.annotations.Annotation;
import org.jfree.chart.util.ParamChecks;

// Referenced classes of package org.jfree.chart.event:
//            ChartChangeEvent

public class AnnotationChangeEvent extends ChartChangeEvent
{

    public AnnotationChangeEvent(Object source, Annotation annotation)
    {
        super(source);
        ParamChecks.nullNotPermitted(annotation, "annotation");
        this.annotation = annotation;
    }

    public Annotation getAnnotation()
    {
        return annotation;
    }

    private Annotation annotation;
}
