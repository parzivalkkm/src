// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCFilter.java

package ch.qos.logback.classic.turbo;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.core.spi.FilterReply;
import org.slf4j.MDC;
import org.slf4j.Marker;

// Referenced classes of package ch.qos.logback.classic.turbo:
//            MatchingFilter

public class MDCFilter extends MatchingFilter
{

    public MDCFilter()
    {
    }

    public void start()
    {
        int errorCount = 0;
        if(value == null)
        {
            addError("'value' parameter is mandatory. Cannot start.");
            errorCount++;
        }
        if(MDCKey == null)
        {
            addError("'MDCKey' parameter is mandatory. Cannot start.");
            errorCount++;
        }
        if(errorCount == 0)
            start = true;
    }

    public FilterReply decide(Marker marker, Logger logger, Level level, String format, Object params[], Throwable t)
    {
        if(!isStarted())
            return FilterReply.NEUTRAL;
        String value = MDC.get(MDCKey);
        if(this.value.equals(value))
            return onMatch;
        else
            return onMismatch;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    public void setMDCKey(String MDCKey)
    {
        this.MDCKey = MDCKey;
    }

    String MDCKey;
    String value;
}
