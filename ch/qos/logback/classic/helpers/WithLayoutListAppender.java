// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WithLayoutListAppender.java

package ch.qos.logback.classic.helpers;

import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import java.util.ArrayList;
import java.util.List;

public class WithLayoutListAppender extends AppenderBase
{

    public WithLayoutListAppender()
    {
        list = new ArrayList();
    }

    public void start()
    {
        if(pattern == null)
        {
            addError("null pattern disallowed");
            return;
        }
        patternLayout = new PatternLayout();
        patternLayout.setContext(context);
        patternLayout.setPattern(pattern);
        patternLayout.start();
        if(patternLayout.isStarted())
            super.start();
    }

    protected void append(ILoggingEvent e)
    {
        String result = patternLayout.doLayout(e);
        list.add(result);
    }

    public String getPattern()
    {
        return pattern;
    }

    public void setPattern(String pattern)
    {
        this.pattern = pattern;
    }

    protected volatile void append(Object obj)
    {
        append((ILoggingEvent)obj);
    }

    public List list;
    String pattern;
    PatternLayout patternLayout;
}
