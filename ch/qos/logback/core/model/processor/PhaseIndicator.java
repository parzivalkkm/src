// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhaseIndicator.java

package ch.qos.logback.core.model.processor;

import java.lang.annotation.Annotation;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            ProcessingPhase

public interface PhaseIndicator
    extends Annotation
{

    public abstract ProcessingPhase phase();
}
