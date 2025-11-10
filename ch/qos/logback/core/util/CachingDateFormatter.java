// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachingDateFormatter.java

package ch.qos.logback.core.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

public class CachingDateFormatter
{
    static class CacheTuple
    {

        final long lastTimestamp;
        final String cachedStr;

        public CacheTuple(long lastTimestamp, String cachedStr)
        {
            this.lastTimestamp = lastTimestamp;
            this.cachedStr = cachedStr;
        }
    }


    public CachingDateFormatter(String pattern)
    {
        this(pattern, null);
    }

    public CachingDateFormatter(String pattern, ZoneId aZoneId)
    {
        this(pattern, aZoneId, null);
    }

    public CachingDateFormatter(String pattern, ZoneId aZoneId, Locale aLocale)
    {
        if(aZoneId == null)
            zoneId = ZoneId.systemDefault();
        else
            zoneId = aZoneId;
        Locale locale = aLocale == null ? Locale.getDefault() : aLocale;
        dtf = DateTimeFormatter.ofPattern(pattern).withZone(zoneId).withLocale(locale);
        CacheTuple cacheTuple = new CacheTuple(-1L, null);
        atomicReference = new AtomicReference(cacheTuple);
    }

    public final String format(long now)
    {
        CacheTuple localCacheTuple = (CacheTuple)atomicReference.get();
        CacheTuple oldCacheTuple = localCacheTuple;
        if(now != localCacheTuple.lastTimestamp)
        {
            Instant instant = Instant.ofEpochMilli(now);
            String result = dtf.format(instant);
            localCacheTuple = new CacheTuple(now, result);
            atomicReference.compareAndSet(oldCacheTuple, localCacheTuple);
        }
        return localCacheTuple.cachedStr;
    }

    final DateTimeFormatter dtf;
    final ZoneId zoneId;
    final AtomicReference atomicReference;
}
