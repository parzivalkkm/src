// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCBasedDiscriminator.java

package ch.qos.logback.classic.sift;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.sift.AbstractDiscriminator;
import ch.qos.logback.core.util.OptionHelper;
import java.util.Map;

public class MDCBasedDiscriminator extends AbstractDiscriminator
{

    public MDCBasedDiscriminator()
    {
    }

    public String getDiscriminatingValue(ILoggingEvent event)
    {
        Map mdcMap = event.getMDCPropertyMap();
        if(mdcMap == null)
            return defaultValue;
        String mdcValue = (String)mdcMap.get(key);
        if(mdcValue == null)
            return defaultValue;
        else
            return mdcValue;
    }

    public void start()
    {
        int errors = 0;
        if(OptionHelper.isNullOrEmpty(key))
        {
            errors++;
            addError("The \"Key\" property must be set");
        }
        if(OptionHelper.isNullOrEmpty(defaultValue))
        {
            errors++;
            addError("The \"DefaultValue\" property must be set");
        }
        if(errors == 0)
            started = true;
    }

    public String getKey()
    {
        return key;
    }

    public void setKey(String key)
    {
        this.key = key;
    }

    public String getDefaultValue()
    {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue)
    {
        this.defaultValue = defaultValue;
    }

    public volatile String getDiscriminatingValue(Object obj)
    {
        return getDiscriminatingValue((ILoggingEvent)obj);
    }

    private String key;
    private String defaultValue;
}
