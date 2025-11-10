// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceNumberConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Context;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public class SequenceNumberConverter extends ClassicConverter
{

    public SequenceNumberConverter()
    {
    }

    public void start()
    {
        if(getContext() == null)
            return;
        if(getContext().getSequenceNumberGenerator() == null)
            addWarn("It looks like no <sequenceNumberGenerator> was defined in Logback configuration.");
        super.start();
    }

    public String convert(ILoggingEvent event)
    {
        return Long.toString(event.getSequenceNumber());
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }
}
