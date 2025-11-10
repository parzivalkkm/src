// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultInvocationGate.java

package ch.qos.logback.core.util;


// Referenced classes of package ch.qos.logback.core.util:
//            InvocationGate

public class DefaultInvocationGate
    implements InvocationGate
{

    public DefaultInvocationGate()
    {
        this(100L, 800L, System.currentTimeMillis());
    }

    public DefaultInvocationGate(long minDelayThreshold, long maxDelayThreshold, long currentTime)
    {
        mask = 15L;
        invocationCounter = 0L;
        this.minDelayThreshold = minDelayThreshold;
        this.maxDelayThreshold = maxDelayThreshold;
        lowerLimitForMaskMatch = currentTime + minDelayThreshold;
        upperLimitForNoMaskMatch = currentTime + maxDelayThreshold;
    }

    public final boolean isTooSoon(long currentTime)
    {
        boolean maskMatch = (invocationCounter++ & mask) == mask;
        if(maskMatch)
        {
            if(currentTime < lowerLimitForMaskMatch)
                increaseMask();
            updateLimits(currentTime);
        } else
        if(currentTime > upperLimitForNoMaskMatch)
        {
            decreaseMask();
            updateLimits(currentTime);
            return false;
        }
        return !maskMatch;
    }

    private void updateLimits(long currentTime)
    {
        lowerLimitForMaskMatch = currentTime + minDelayThreshold;
        upperLimitForNoMaskMatch = currentTime + maxDelayThreshold;
    }

    long getMask()
    {
        return mask;
    }

    private void increaseMask()
    {
        if(mask >= 65535L)
        {
            return;
        } else
        {
            mask = mask << 1 | 1L;
            return;
        }
    }

    private void decreaseMask()
    {
        mask = mask >>> 2;
    }

    public long getInvocationCounter()
    {
        return invocationCounter;
    }

    static final int MASK_DECREASE_RIGHT_SHIFT_COUNT = 2;
    private static final int MAX_MASK = 65535;
    static final int DEFAULT_MASK = 15;
    private volatile long mask;
    private long invocationCounter;
    private static final long MASK_INCREASE_THRESHOLD = 100L;
    private static final long MASK_DECREASE_THRESHOLD = 800L;
    private long minDelayThreshold;
    private long maxDelayThreshold;
    long lowerLimitForMaskMatch;
    long upperLimitForNoMaskMatch;
}
