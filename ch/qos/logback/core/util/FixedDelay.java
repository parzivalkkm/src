// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedDelay.java

package ch.qos.logback.core.util;


// Referenced classes of package ch.qos.logback.core.util:
//            DelayStrategy

public class FixedDelay
    implements DelayStrategy
{

    public FixedDelay(long initialDelay, long subsequentDelay)
    {
        nextDelay = initialDelay;
        this.subsequentDelay = subsequentDelay;
    }

    public FixedDelay(int delay)
    {
        this(delay, delay);
    }

    public long nextDelay()
    {
        long delay = nextDelay;
        nextDelay = subsequentDelay;
        return delay;
    }

    private final long subsequentDelay;
    private long nextDelay;
}
