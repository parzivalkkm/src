// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timeline.java

package org.jfree.chart.axis;

import java.util.Date;

public interface Timeline
{

    public abstract long toTimelineValue(long l);

    public abstract long toTimelineValue(Date date);

    public abstract long toMillisecond(long l);

    public abstract boolean containsDomainValue(long l);

    public abstract boolean containsDomainValue(Date date);

    public abstract boolean containsDomainRange(long l, long l1);

    public abstract boolean containsDomainRange(Date date, Date date1);
}
