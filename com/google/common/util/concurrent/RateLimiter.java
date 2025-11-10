// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RateLimiter.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.util.concurrent:
//            SmoothRateLimiter, Uninterruptibles

public abstract class RateLimiter
{
    static abstract class SleepingStopwatch
    {

        protected abstract long readMicros();

        protected abstract void sleepMicrosUninterruptibly(long l);

        public static SleepingStopwatch createFromSystemTimer()
        {
            return new SleepingStopwatch() {

                protected long readMicros()
                {
                    return stopwatch.elapsed(TimeUnit.MICROSECONDS);
                }

                protected void sleepMicrosUninterruptibly(long micros)
                {
                    if(micros > 0L)
                        Uninterruptibles.sleepUninterruptibly(micros, TimeUnit.MICROSECONDS);
                }

                final Stopwatch stopwatch = Stopwatch.createStarted();

            }
;
        }

        protected SleepingStopwatch()
        {
        }
    }


    public static RateLimiter create(double permitsPerSecond)
    {
        return create(permitsPerSecond, SleepingStopwatch.createFromSystemTimer());
    }

    static RateLimiter create(double permitsPerSecond, SleepingStopwatch stopwatch)
    {
        RateLimiter rateLimiter = new SmoothRateLimiter.SmoothBursty(stopwatch, 1.0D);
        rateLimiter.setRate(permitsPerSecond);
        return rateLimiter;
    }

    public static RateLimiter create(double permitsPerSecond, long warmupPeriod, TimeUnit unit)
    {
        Preconditions.checkArgument(warmupPeriod >= 0L, "warmupPeriod must not be negative: %s", warmupPeriod);
        return create(permitsPerSecond, warmupPeriod, unit, 3D, SleepingStopwatch.createFromSystemTimer());
    }

    static RateLimiter create(double permitsPerSecond, long warmupPeriod, TimeUnit unit, double coldFactor, SleepingStopwatch stopwatch)
    {
        RateLimiter rateLimiter = new SmoothRateLimiter.SmoothWarmingUp(stopwatch, warmupPeriod, unit, coldFactor);
        rateLimiter.setRate(permitsPerSecond);
        return rateLimiter;
    }

    private Object mutex()
    {
        Object mutex = mutexDoNotUseDirectly;
        if(mutex == null)
            synchronized(this)
            {
                mutex = mutexDoNotUseDirectly;
                if(mutex == null)
                    mutexDoNotUseDirectly = mutex = new Object();
            }
        return mutex;
    }

    RateLimiter(SleepingStopwatch stopwatch)
    {
        this.stopwatch = (SleepingStopwatch)Preconditions.checkNotNull(stopwatch);
    }

    public final void setRate(double permitsPerSecond)
    {
        Preconditions.checkArgument(permitsPerSecond > 0.0D && !Double.isNaN(permitsPerSecond), "rate must be positive");
        synchronized(mutex())
        {
            doSetRate(permitsPerSecond, stopwatch.readMicros());
        }
    }

    abstract void doSetRate(double d, long l);

    public final double getRate()
    {
        Object obj = mutex();
        JVM INSTR monitorenter ;
        return doGetRate();
        Exception exception;
        exception;
        throw exception;
    }

    abstract double doGetRate();

    public double acquire()
    {
        return acquire(1);
    }

    public double acquire(int permits)
    {
        long microsToWait = reserve(permits);
        stopwatch.sleepMicrosUninterruptibly(microsToWait);
        return (1.0D * (double)microsToWait) / (double)TimeUnit.SECONDS.toMicros(1L);
    }

    final long reserve(int permits)
    {
        checkPermits(permits);
        Object obj = mutex();
        JVM INSTR monitorenter ;
        return reserveAndGetWaitLength(permits, stopwatch.readMicros());
        Exception exception;
        exception;
        throw exception;
    }

    public boolean tryAcquire(long timeout, TimeUnit unit)
    {
        return tryAcquire(1, timeout, unit);
    }

    public boolean tryAcquire(int permits)
    {
        return tryAcquire(permits, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire()
    {
        return tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire(int permits, long timeout, TimeUnit unit)
    {
        long timeoutMicros;
        timeoutMicros = Math.max(unit.toMicros(timeout), 0L);
        checkPermits(permits);
        Object obj = mutex();
        JVM INSTR monitorenter ;
        long nowMicros;
        nowMicros = stopwatch.readMicros();
        if(!canAcquire(nowMicros, timeoutMicros))
            return false;
        long microsToWait = reserveAndGetWaitLength(permits, nowMicros);
        obj;
        JVM INSTR monitorexit ;
          goto _L1
        Exception exception;
        exception;
        throw exception;
_L1:
        stopwatch.sleepMicrosUninterruptibly(microsToWait);
        return true;
    }

    private boolean canAcquire(long nowMicros, long timeoutMicros)
    {
        return queryEarliestAvailable(nowMicros) - timeoutMicros <= nowMicros;
    }

    final long reserveAndGetWaitLength(int permits, long nowMicros)
    {
        long momentAvailable = reserveEarliestAvailable(permits, nowMicros);
        return Math.max(momentAvailable - nowMicros, 0L);
    }

    abstract long queryEarliestAvailable(long l);

    abstract long reserveEarliestAvailable(int i, long l);

    public String toString()
    {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", new Object[] {
            Double.valueOf(getRate())
        });
    }

    private static void checkPermits(int permits)
    {
        Preconditions.checkArgument(permits > 0, "Requested permits (%s) must be positive", permits);
    }

    private final SleepingStopwatch stopwatch;
    private volatile Object mutexDoNotUseDirectly;
}
