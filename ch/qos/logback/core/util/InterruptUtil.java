// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterruptUtil.java

package ch.qos.logback.core.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAwareBase;

public class InterruptUtil extends ContextAwareBase
{

    public InterruptUtil(Context context)
    {
        setContext(context);
    }

    public void maskInterruptFlag()
    {
        if(previouslyInterrupted)
            Thread.interrupted();
    }

    public void unmaskInterruptFlag()
    {
        if(previouslyInterrupted)
            try
            {
                Thread.currentThread().interrupt();
            }
            catch(SecurityException se)
            {
                addError("Failed to interrupt current thread", se);
            }
    }

    final boolean previouslyInterrupted = Thread.currentThread().isInterrupted();
}
