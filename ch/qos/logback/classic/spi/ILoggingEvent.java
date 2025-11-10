// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ILoggingEvent.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.spi.DeferredProcessingAware;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.slf4j.Marker;

// Referenced classes of package ch.qos.logback.classic.spi:
//            LoggerContextVO, IThrowableProxy

public interface ILoggingEvent
    extends DeferredProcessingAware
{

    public abstract String getThreadName();

    public abstract Level getLevel();

    public abstract String getMessage();

    public abstract Object[] getArgumentArray();

    public abstract String getFormattedMessage();

    public abstract String getLoggerName();

    public abstract LoggerContextVO getLoggerContextVO();

    public abstract IThrowableProxy getThrowableProxy();

    public abstract StackTraceElement[] getCallerData();

    public abstract boolean hasCallerData();

    /**
     * @deprecated Method getMarker is deprecated
     */

    public Marker getMarker()
    {
        List markers = getMarkerList();
        if(markers == null || markers.isEmpty())
            return null;
        else
            return (Marker)markers.get(0);
    }

    public abstract List getMarkerList();

    public abstract Map getMDCPropertyMap();

    /**
     * @deprecated Method getMdc is deprecated
     */

    public abstract Map getMdc();

    public abstract long getTimeStamp();

    public abstract int getNanoseconds();

    public Instant getInstant()
    {
        return Instant.ofEpochMilli(getTimeStamp());
    }

    public abstract long getSequenceNumber();

    public abstract List getKeyValuePairs();

    public abstract void prepareForDeferredProcessing();
}
