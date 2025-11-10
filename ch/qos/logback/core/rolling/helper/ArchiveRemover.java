// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArchiveRemover.java

package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.spi.ContextAware;
import java.time.Instant;
import java.util.concurrent.Future;

public interface ArchiveRemover
    extends ContextAware
{

    public abstract void clean(Instant instant);

    public abstract void setMaxHistory(int i);

    public abstract void setTotalSizeCap(long l);

    public abstract Future cleanAsynchronously(Instant instant);
}
