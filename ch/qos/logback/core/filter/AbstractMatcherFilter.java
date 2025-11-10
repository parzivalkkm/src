// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMatcherFilter.java

package ch.qos.logback.core.filter;

import ch.qos.logback.core.spi.FilterReply;

// Referenced classes of package ch.qos.logback.core.filter:
//            Filter

public abstract class AbstractMatcherFilter extends Filter
{

    public AbstractMatcherFilter()
    {
        onMatch = FilterReply.NEUTRAL;
        onMismatch = FilterReply.NEUTRAL;
    }

    public final void setOnMatch(FilterReply reply)
    {
        onMatch = reply;
    }

    public final void setOnMismatch(FilterReply reply)
    {
        onMismatch = reply;
    }

    public final FilterReply getOnMatch()
    {
        return onMatch;
    }

    public final FilterReply getOnMismatch()
    {
        return onMismatch;
    }

    protected FilterReply onMatch;
    protected FilterReply onMismatch;
}
