// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNDIBasedContextDiscriminator.java

package ch.qos.logback.classic.sift;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.selector.ContextSelector;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.util.ContextSelectorStaticBinder;
import ch.qos.logback.core.sift.AbstractDiscriminator;

public class JNDIBasedContextDiscriminator extends AbstractDiscriminator
{

    public JNDIBasedContextDiscriminator()
    {
    }

    public String getDiscriminatingValue(ILoggingEvent event)
    {
        ContextSelector selector = ContextSelectorStaticBinder.getSingleton().getContextSelector();
        if(selector == null)
            return defaultValue;
        LoggerContext lc = selector.getLoggerContext();
        if(lc == null)
            return defaultValue;
        else
            return lc.getName();
    }

    public String getKey()
    {
        return "contextName";
    }

    public void setKey(String key)
    {
        throw new UnsupportedOperationException("Key cannot be set. Using fixed key contextName");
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

    private static final String KEY = "contextName";
    private String defaultValue;
}
