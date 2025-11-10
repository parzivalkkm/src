// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceNumberGenerator.java

package ch.qos.logback.core.spi;


// Referenced classes of package ch.qos.logback.core.spi:
//            ContextAware

public interface SequenceNumberGenerator
    extends ContextAware
{

    public abstract long nextSequenceNumber();
}
