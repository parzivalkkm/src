// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmoothRateLimiter.java

package com.google.common.util.concurrent;

import com.google.common.math.LongMath;
import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.util.concurrent:
//            RateLimiter

abstract class SmoothRateLimiter extends RateLimiter
{
    static final class SmoothBursty extends SmoothRateLimiter
    {

        void doSetRate(double permitsPerSecond, double stableIntervalMicros)
        {
            double oldMaxPermits = maxPermits;
            maxPermits = maxBurstSeconds * permitsPerSecond;
            if(oldMaxPermits == (1.0D / 0.0D))
                storedPermits = maxPermits;
            else
                storedPermits = oldMaxPermits != 0.0D ? (storedPermits * maxPermits) / oldMaxPermits : 0.0D;
        }

        long storedPermitsToWaitTime(double storedPermits, double permitsToTake)
        {
            return 0L;
        }

        double coolDownIntervalMicros()
        {
            return stableIntervalMicros;
        }

        final double maxBurstSeconds;

        SmoothBursty(RateLimiter.SleepingStopwatch stopwatch, double maxBurstSeconds)
        {
            super(stopwatch, null);
            this.maxBurstSeconds = maxBurstSeconds;
        }
    }

    static final class SmoothWarmingUp extends SmoothRateLimiter
    {

        void doSetRate(double permitsPerSecond, double stableIntervalMicros)
        {
            double oldMaxPermits = maxPermits;
            double coldIntervalMicros = stableIntervalMicros * coldFactor;
            thresholdPermits = (0.5D * (double)warmupPeriodMicros) / stableIntervalMicros;
            maxPermits = thresholdPermits + (2D * (double)warmupPeriodMicros) / (stableIntervalMicros + coldIntervalMicros);
            slope = (coldIntervalMicros - stableIntervalMicros) / (maxPermits - thresholdPermits);
            if(oldMaxPermits == (1.0D / 0.0D))
                storedPermits = 0.0D;
            else
                storedPermits = oldMaxPermits != 0.0D ? (storedPermits * maxPermits) / oldMaxPermits : maxPermits;
        }

        long storedPermitsToWaitTime(double storedPermits, double permitsToTake)
        {
            double availablePermitsAboveThreshold = storedPermits - thresholdPermits;
            long micros = 0L;
            if(availablePermitsAboveThreshold > 0.0D)
            {
                double permitsAboveThresholdToTake = Math.min(availablePermitsAboveThreshold, permitsToTake);
                double length = permitsToTime(availablePermitsAboveThreshold) + permitsToTime(availablePermitsAboveThreshold - permitsAboveThresholdToTake);
                micros = (long)((permitsAboveThresholdToTake * length) / 2D);
                permitsToTake -= permitsAboveThresholdToTake;
            }
            micros += (long)(stableIntervalMicros * permitsToTake);
            return micros;
        }

        private double permitsToTime(double permits)
        {
            return stableIntervalMicros + permits * slope;
        }

        double coolDownIntervalMicros()
        {
            return (double)warmupPeriodMicros / maxPermits;
        }

        private final long warmupPeriodMicros;
        private double slope;
        private double thresholdPermits;
        private double coldFactor;

        SmoothWarmingUp(RateLimiter.SleepingStopwatch stopwatch, long warmupPeriod, TimeUnit timeUnit, double coldFactor)
        {
            super(stopwatch, null);
            warmupPeriodMicros = timeUnit.toMicros(warmupPeriod);
            this.coldFactor = coldFactor;
        }
    }


    private SmoothRateLimiter(RateLimiter.SleepingStopwatch stopwatch)
    {
        super(stopwatch);
        nextFreeTicketMicros = 0L;
    }

    final void doSetRate(double permitsPerSecond, long nowMicros)
    {
        resync(nowMicros);
        double stableIntervalMicros = (double)TimeUnit.SECONDS.toMicros(1L) / permitsPerSecond;
        this.stableIntervalMicros = stableIntervalMicros;
        doSetRate(permitsPerSecond, stableIntervalMicros);
    }

    abstract void doSetRate(double d, double d1);

    final double doGetRate()
    {
        return (double)TimeUnit.SECONDS.toMicros(1L) / stableIntervalMicros;
    }

    final long queryEarliestAvailable(long nowMicros)
    {
        return nextFreeTicketMicros;
    }

    final long reserveEarliestAvailable(int requiredPermits, long nowMicros)
    {
        resync(nowMicros);
        long returnValue = nextFreeTicketMicros;
        double storedPermitsToSpend = Math.min(requiredPermits, storedPermits);
        double freshPermits = (double)requiredPermits - storedPermitsToSpend;
        long waitMicros = storedPermitsToWaitTime(storedPermits, storedPermitsToSpend) + (long)(freshPermits * stableIntervalMicros);
        nextFreeTicketMicros = LongMath.saturatedAdd(nextFreeTicketMicros, waitMicros);
        storedPermits -= storedPermitsToSpend;
        return returnValue;
    }

    abstract long storedPermitsToWaitTime(double d, double d1);

    abstract double coolDownIntervalMicros();

    void resync(long nowMicros)
    {
        if(nowMicros > nextFreeTicketMicros)
        {
            double newPermits = (double)(nowMicros - nextFreeTicketMicros) / coolDownIntervalMicros();
            storedPermits = Math.min(maxPermits, storedPermits + newPermits);
            nextFreeTicketMicros = nowMicros;
        }
    }


    double storedPermits;
    double maxPermits;
    double stableIntervalMicros;
    private long nextFreeTicketMicros;
}
