// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiftProcessor.java

package ch.qos.logback.core.sift;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.processor.DefaultProcessor;
import ch.qos.logback.core.model.processor.ModelInterpretationContext;

public class SiftProcessor extends DefaultProcessor
{

    public SiftProcessor(Context context, ModelInterpretationContext mic)
    {
        super(mic.getContext(), mic);
    }

    ModelInterpretationContext getModelInterpretationContext()
    {
        return mic;
    }
}
