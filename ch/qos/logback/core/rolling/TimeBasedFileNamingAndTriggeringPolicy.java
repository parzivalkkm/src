// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeBasedFileNamingAndTriggeringPolicy.java

package ch.qos.logback.core.rolling;

import ch.qos.logback.core.rolling.helper.ArchiveRemover;
import ch.qos.logback.core.spi.ContextAware;

// Referenced classes of package ch.qos.logback.core.rolling:
//            TriggeringPolicy, TimeBasedRollingPolicy

public interface TimeBasedFileNamingAndTriggeringPolicy
    extends TriggeringPolicy, ContextAware
{

    public abstract void setTimeBasedRollingPolicy(TimeBasedRollingPolicy timebasedrollingpolicy);

    public abstract String getElapsedPeriodsFileName();

    public abstract String getCurrentPeriodsFileNameWithoutCompressionSuffix();

    public abstract ArchiveRemover getArchiveRemover();

    public abstract long getCurrentTime();

    public abstract void setCurrentTime(long l);
}
