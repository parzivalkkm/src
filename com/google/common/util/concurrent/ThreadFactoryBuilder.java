// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadFactoryBuilder.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class ThreadFactoryBuilder
{

    public ThreadFactoryBuilder()
    {
        nameFormat = null;
        daemon = null;
        priority = null;
        uncaughtExceptionHandler = null;
        backingThreadFactory = null;
    }

    public ThreadFactoryBuilder setNameFormat(String nameFormat)
    {
        String unused = format(nameFormat, new Object[] {
            Integer.valueOf(0)
        });
        this.nameFormat = nameFormat;
        return this;
    }

    public ThreadFactoryBuilder setDaemon(boolean daemon)
    {
        this.daemon = Boolean.valueOf(daemon);
        return this;
    }

    public ThreadFactoryBuilder setPriority(int priority)
    {
        Preconditions.checkArgument(priority >= 1, "Thread priority (%s) must be >= %s", priority, 1);
        Preconditions.checkArgument(priority <= 10, "Thread priority (%s) must be <= %s", priority, 10);
        this.priority = Integer.valueOf(priority);
        return this;
    }

    public ThreadFactoryBuilder setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler)
    {
        this.uncaughtExceptionHandler = (Thread.UncaughtExceptionHandler)Preconditions.checkNotNull(uncaughtExceptionHandler);
        return this;
    }

    public ThreadFactoryBuilder setThreadFactory(ThreadFactory backingThreadFactory)
    {
        this.backingThreadFactory = (ThreadFactory)Preconditions.checkNotNull(backingThreadFactory);
        return this;
    }

    public ThreadFactory build()
    {
        return doBuild(this);
    }

    private static ThreadFactory doBuild(ThreadFactoryBuilder builder)
    {
        String nameFormat = builder.nameFormat;
        Boolean daemon = builder.daemon;
        Integer priority = builder.priority;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = builder.uncaughtExceptionHandler;
        ThreadFactory backingThreadFactory = builder.backingThreadFactory == null ? Executors.defaultThreadFactory() : builder.backingThreadFactory;
        AtomicLong count = nameFormat == null ? null : new AtomicLong(0L);
        return new ThreadFactory(backingThreadFactory, nameFormat, count, daemon, priority, uncaughtExceptionHandler) {

            public Thread newThread(Runnable runnable)
            {
                Thread thread = backingThreadFactory.newThread(runnable);
                if(nameFormat != null)
                    thread.setName(ThreadFactoryBuilder.format(nameFormat, new Object[] {
                        Long.valueOf(count.getAndIncrement())
                    }));
                if(daemon != null)
                    thread.setDaemon(daemon.booleanValue());
                if(priority != null)
                    thread.setPriority(priority.intValue());
                if(uncaughtExceptionHandler != null)
                    thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                return thread;
            }

            final ThreadFactory val$backingThreadFactory;
            final String val$nameFormat;
            final AtomicLong val$count;
            final Boolean val$daemon;
            final Integer val$priority;
            final Thread.UncaughtExceptionHandler val$uncaughtExceptionHandler;

            
            {
                backingThreadFactory = threadfactory;
                nameFormat = s;
                count = atomiclong;
                daemon = boolean1;
                priority = integer;
                uncaughtExceptionHandler = uncaughtexceptionhandler;
                super();
            }
        }
;
    }

    private static transient String format(String format, Object args[])
    {
        return String.format(Locale.ROOT, format, args);
    }

    private String nameFormat;
    private Boolean daemon;
    private Integer priority;
    private Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
    private ThreadFactory backingThreadFactory;

}
