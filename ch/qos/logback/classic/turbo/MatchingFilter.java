// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatchingFilter.java

package ch.qos.logback.classic.turbo;

import ch.qos.logback.core.spi.FilterReply;

// Referenced classes of package ch.qos.logback.classic.turbo:
//            TurboFilter

public abstract class MatchingFilter extends TurboFilter
{

    public MatchingFilter()
    {
        onMatch = FilterReply.NEUTRAL;
        onMismatch = FilterReply.NEUTRAL;
    }

    public final void setOnMatch(String action)
    {
        if("NEUTRAL".equals(action))
            onMatch = FilterReply.NEUTRAL;
        else
        if("ACCEPT".equals(action))
            onMatch = FilterReply.ACCEPT;
        else
        if("DENY".equals(action))
            onMatch = FilterReply.DENY;
    }

    public final void setOnMismatch(String action)
    {
        if("NEUTRAL".equals(action))
            onMismatch = FilterReply.NEUTRAL;
        else
        if("ACCEPT".equals(action))
            onMismatch = FilterReply.ACCEPT;
        else
        if("DENY".equals(action))
            onMismatch = FilterReply.DENY;
    }

    protected FilterReply onMatch;
    protected FilterReply onMismatch;
}
