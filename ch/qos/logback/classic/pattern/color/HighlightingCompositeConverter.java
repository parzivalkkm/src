// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HighlightingCompositeConverter.java

package ch.qos.logback.classic.pattern.color;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.color.ANSIConstants;
import ch.qos.logback.core.pattern.color.ForegroundCompositeConverterBase;

public class HighlightingCompositeConverter extends ForegroundCompositeConverterBase
{

    public HighlightingCompositeConverter()
    {
    }

    protected String getForegroundColorCode(ILoggingEvent event)
    {
        Level level = event.getLevel();
        switch(level.toInt())
        {
        case 40000: 
            return "1;31";

        case 30000: 
            return "31";

        case 20000: 
            return "34";
        }
        return "39";
    }

    protected volatile String getForegroundColorCode(Object obj)
    {
        return getForegroundColorCode((ILoggingEvent)obj);
    }
}
