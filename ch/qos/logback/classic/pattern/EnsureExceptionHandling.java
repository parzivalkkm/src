// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnsureExceptionHandling.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.pattern.*;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ExtendedThrowableProxyConverter, ThrowableProxyConverter, ThrowableHandlingConverter

public class EnsureExceptionHandling
    implements PostCompileProcessor
{

    public EnsureExceptionHandling()
    {
    }

    public void process(Context context, Converter head)
    {
        if(head == null)
            throw new IllegalArgumentException("cannot process empty chain");
        if(!chainHandlesThrowable(head))
        {
            Converter tail = ConverterUtil.findTail(head);
            Converter exConverter = null;
            LoggerContext loggerContext = (LoggerContext)context;
            if(loggerContext.isPackagingDataEnabled())
                exConverter = new ExtendedThrowableProxyConverter();
            else
                exConverter = new ThrowableProxyConverter();
            tail.setNext(exConverter);
        }
    }

    public boolean chainHandlesThrowable(Converter head)
    {
        for(Converter c = head; c != null; c = c.getNext())
        {
            if(c instanceof ThrowableHandlingConverter)
                return true;
            if((c instanceof CompositeConverter) && compositeHandlesThrowable((CompositeConverter)c))
                return true;
        }

        return false;
    }

    public boolean compositeHandlesThrowable(CompositeConverter compositeConverter)
    {
        Converter childConverter = compositeConverter.getChildConverter();
        for(Converter c = childConverter; c != null; c = c.getNext())
        {
            if(c instanceof ThrowableHandlingConverter)
                return true;
            if(!(c instanceof CompositeConverter))
                continue;
            boolean r = compositeHandlesThrowable((CompositeConverter)c);
            if(r)
                return true;
        }

        return false;
    }
}
