// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleInvocationGate.java

package ch.qos.logback.core.util;

import java.util.concurrent.atomic.AtomicLong;

// Referenced classes of package ch.qos.logback.core.util:
//            InvocationGate

public class SimpleInvocationGate
    implements InvocationGate
{

    public SimpleInvocationGate()
    {
        this(10000);
    }

    public SimpleInvocationGate(int anIncrement)
    {
        atomicNext = new AtomicLong(0L);
        increment = anIncrement;
    }

    public boolean isTooSoon(long currentTime)
    {
        if(currentTime == -1L)
            return false;
        long localNext = atomicNext.get();
        if(currentTime >= localNext)
        {
            long next2 = currentTime + increment;
            boolean success = atomicNext.compareAndSet(localNext, next2);
            return !success;
        } else
        {
            return true;
        }
    }

    AtomicLong atomicNext;
    final long increment;
    public static final int DEFAULT_INCREMENT = 10000;
}
