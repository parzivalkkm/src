// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedElapsedTime.java

package org.apache.commons.math3.genetics;

import java.util.concurrent.TimeUnit;
import org.apache.commons.math3.exception.NumberIsTooSmallException;

// Referenced classes of package org.apache.commons.math3.genetics:
//            StoppingCondition, Population

public class FixedElapsedTime
    implements StoppingCondition
{

    public FixedElapsedTime(long maxTime)
        throws NumberIsTooSmallException
    {
        this(maxTime, TimeUnit.SECONDS);
    }

    public FixedElapsedTime(long maxTime, TimeUnit unit)
        throws NumberIsTooSmallException
    {
        endTime = -1L;
        if(maxTime < 0L)
        {
            throw new NumberIsTooSmallException(Long.valueOf(maxTime), Integer.valueOf(0), true);
        } else
        {
            maxTimePeriod = unit.toNanos(maxTime);
            return;
        }
    }

    public boolean isSatisfied(Population population)
    {
        if(endTime < 0L)
            endTime = System.nanoTime() + maxTimePeriod;
        return System.nanoTime() >= endTime;
    }

    private final long maxTimePeriod;
    private long endTime;
}
