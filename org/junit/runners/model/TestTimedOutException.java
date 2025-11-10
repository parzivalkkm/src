// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestTimedOutException.java

package org.junit.runners.model;

import java.util.concurrent.TimeUnit;

public class TestTimedOutException extends Exception
{

    public TestTimedOutException(long timeout, TimeUnit timeUnit)
    {
        super(String.format("test timed out after %d %s", new Object[] {
            Long.valueOf(timeout), timeUnit.name().toLowerCase()
        }));
        this.timeUnit = timeUnit;
        this.timeout = timeout;
    }

    public long getTimeout()
    {
        return timeout;
    }

    public TimeUnit getTimeUnit()
    {
        return timeUnit;
    }

    private static final long serialVersionUID = 0x71755621d4fb93L;
    private final TimeUnit timeUnit;
    private final long timeout;
}
