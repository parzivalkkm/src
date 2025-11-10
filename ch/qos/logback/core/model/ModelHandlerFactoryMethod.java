// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelHandlerFactoryMethod.java

package ch.qos.logback.core.model;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.processor.ModelHandlerBase;
import ch.qos.logback.core.model.processor.ModelInterpretationContext;

public interface ModelHandlerFactoryMethod
{

    public abstract ModelHandlerBase make(Context context, ModelInterpretationContext modelinterpretationcontext);
}
