// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stopwatch.java

package org.junit.rules;

import java.util.concurrent.TimeUnit;
import org.junit.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule, TestWatcher

public abstract class Stopwatch
    implements TestRule
{
    static class Clock
    {

        public long nanoTime()
        {
            return System.nanoTime();
        }

        Clock()
        {
        }
    }

    private class InternalWatcher extends TestWatcher
    {

        protected void starting(Description description)
        {
            Stopwatch.this.starting();
        }

        protected void finished(Description description)
        {
            Stopwatch.this.finished(getNanos(), description);
        }

        protected void succeeded(Description description)
        {
            stopping();
            Stopwatch.this.succeeded(getNanos(), description);
        }

        protected void failed(Throwable e, Description description)
        {
            stopping();
            Stopwatch.this.failed(getNanos(), e, description);
        }

        protected void skipped(AssumptionViolatedException e, Description description)
        {
            stopping();
            Stopwatch.this.skipped(getNanos(), e, description);
        }

        final Stopwatch this$0;

        private InternalWatcher()
        {
            this$0 = Stopwatch.this;
            super();
        }

    }


    public Stopwatch()
    {
        this(new Clock());
    }

    Stopwatch(Clock clock)
    {
        this.clock = clock;
    }

    public long runtime(TimeUnit unit)
    {
        return unit.convert(getNanos(), TimeUnit.NANOSECONDS);
    }

    protected void succeeded(long l, Description description1)
    {
    }

    protected void failed(long l, Throwable throwable, Description description1)
    {
    }

    protected void skipped(long l, AssumptionViolatedException assumptionviolatedexception, Description description1)
    {
    }

    protected void finished(long l, Description description1)
    {
    }

    private long getNanos()
    {
        if(startNanos == 0L)
            throw new IllegalStateException("Test has not started");
        long currentEndNanos = endNanos;
        if(currentEndNanos == 0L)
            currentEndNanos = clock.nanoTime();
        return currentEndNanos - startNanos;
    }

    private void starting()
    {
        startNanos = clock.nanoTime();
        endNanos = 0L;
    }

    private void stopping()
    {
        endNanos = clock.nanoTime();
    }

    public final Statement apply(Statement base, Description description)
    {
        return (new InternalWatcher()).apply(base, description);
    }

    private final Clock clock;
    private volatile long startNanos;
    private volatile long endNanos;



}
