// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stopwatch.java

package com.google.common.base;

import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.base:
//            Ticker, Preconditions, Platform

public final class Stopwatch
{

    public static Stopwatch createUnstarted()
    {
        return new Stopwatch();
    }

    public static Stopwatch createUnstarted(Ticker ticker)
    {
        return new Stopwatch(ticker);
    }

    public static Stopwatch createStarted()
    {
        return (new Stopwatch()).start();
    }

    public static Stopwatch createStarted(Ticker ticker)
    {
        return (new Stopwatch(ticker)).start();
    }

    Stopwatch()
    {
        ticker = Ticker.systemTicker();
    }

    Stopwatch(Ticker ticker)
    {
        this.ticker = (Ticker)Preconditions.checkNotNull(ticker, "ticker");
    }

    public boolean isRunning()
    {
        return isRunning;
    }

    public Stopwatch start()
    {
        Preconditions.checkState(!isRunning, "This stopwatch is already running.");
        isRunning = true;
        startTick = ticker.read();
        return this;
    }

    public Stopwatch stop()
    {
        long tick = ticker.read();
        Preconditions.checkState(isRunning, "This stopwatch is already stopped.");
        isRunning = false;
        elapsedNanos += tick - startTick;
        return this;
    }

    public Stopwatch reset()
    {
        elapsedNanos = 0L;
        isRunning = false;
        return this;
    }

    private long elapsedNanos()
    {
        return isRunning ? (ticker.read() - startTick) + elapsedNanos : elapsedNanos;
    }

    public long elapsed(TimeUnit desiredUnit)
    {
        return desiredUnit.convert(elapsedNanos(), TimeUnit.NANOSECONDS);
    }

    public String toString()
    {
        long nanos = elapsedNanos();
        TimeUnit unit = chooseUnit(nanos);
        double value = (double)nanos / (double)TimeUnit.NANOSECONDS.convert(1L, unit);
        return (new StringBuilder()).append(Platform.formatCompact4Digits(value)).append(" ").append(abbreviate(unit)).toString();
    }

    private static TimeUnit chooseUnit(long nanos)
    {
        if(TimeUnit.DAYS.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.DAYS;
        if(TimeUnit.HOURS.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.HOURS;
        if(TimeUnit.MINUTES.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.MINUTES;
        if(TimeUnit.SECONDS.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.SECONDS;
        if(TimeUnit.MILLISECONDS.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.MILLISECONDS;
        if(TimeUnit.MICROSECONDS.convert(nanos, TimeUnit.NANOSECONDS) > 0L)
            return TimeUnit.MICROSECONDS;
        else
            return TimeUnit.NANOSECONDS;
    }

    private static String abbreviate(TimeUnit unit)
    {
        static class _cls1
        {

            static final int $SwitchMap$java$util$concurrent$TimeUnit[];

            static 
            {
                $SwitchMap$java$util$concurrent$TimeUnit = new int[TimeUnit.values().length];
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.NANOSECONDS.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.MICROSECONDS.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.MILLISECONDS.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.SECONDS.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.MINUTES.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.HOURS.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.DAYS.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
            }
        }

        switch(_cls1..SwitchMap.java.util.concurrent.TimeUnit[unit.ordinal()])
        {
        case 1: // '\001'
            return "ns";

        case 2: // '\002'
            return "\u03BCs";

        case 3: // '\003'
            return "ms";

        case 4: // '\004'
            return "s";

        case 5: // '\005'
            return "min";

        case 6: // '\006'
            return "h";

        case 7: // '\007'
            return "d";
        }
        throw new AssertionError();
    }

    private final Ticker ticker;
    private boolean isRunning;
    private long elapsedNanos;
    private long startTick;
}
