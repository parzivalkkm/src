// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Status.java

package ch.qos.logback.core.status;

import java.util.Iterator;

public interface Status
{

    public abstract int getLevel();

    public abstract int getEffectiveLevel();

    public abstract Object getOrigin();

    public abstract String getMessage();

    public abstract Throwable getThrowable();

    /**
     * @deprecated Method getDate is deprecated
     */

    public Long getDate()
    {
        return Long.valueOf(getTimestamp());
    }

    public abstract long getTimestamp();

    public abstract boolean hasChildren();

    public abstract void add(Status status);

    public abstract boolean remove(Status status);

    public abstract Iterator iterator();

    public static final int INFO = 0;
    public static final int WARN = 1;
    public static final int ERROR = 2;
}
