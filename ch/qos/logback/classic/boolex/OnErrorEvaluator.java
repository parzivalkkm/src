// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnErrorEvaluator.java

package ch.qos.logback.classic.boolex;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.boolex.EvaluationException;
import ch.qos.logback.core.boolex.EventEvaluatorBase;

public class OnErrorEvaluator extends EventEvaluatorBase
{

    public OnErrorEvaluator()
    {
    }

    public boolean evaluate(ILoggingEvent event)
        throws NullPointerException, EvaluationException
    {
        return event.getLevel().levelInt >= 40000;
    }

    public volatile boolean evaluate(Object obj)
        throws NullPointerException, EvaluationException
    {
        return evaluate((ILoggingEvent)obj);
    }
}
