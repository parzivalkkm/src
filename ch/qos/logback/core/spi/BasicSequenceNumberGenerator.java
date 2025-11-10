// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicSequenceNumberGenerator.java

package ch.qos.logback.core.spi;

import java.util.concurrent.atomic.AtomicLong;

// Referenced classes of package ch.qos.logback.core.spi:
//            ContextAwareBase, SequenceNumberGenerator

public class BasicSequenceNumberGenerator extends ContextAwareBase
    implements SequenceNumberGenerator
{

    public BasicSequenceNumberGenerator()
    {
    }

    public long nextSequenceNumber()
    {
        return atomicLong.incrementAndGet();
    }

    private final AtomicLong atomicLong = new AtomicLong();
}
