// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineOfCallerConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.CoreConstants;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public class LineOfCallerConverter extends ClassicConverter
{

    public LineOfCallerConverter()
    {
    }

    public String convert(ILoggingEvent le)
    {
        StackTraceElement cda[] = le.getCallerData();
        if(cda != null && cda.length > 0)
            return Integer.toString(cda[0].getLineNumber());
        else
            return "?";
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }
}
