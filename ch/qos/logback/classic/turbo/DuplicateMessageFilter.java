// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DuplicateMessageFilter.java

package ch.qos.logback.classic.turbo;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.core.spi.FilterReply;
import org.slf4j.Marker;

// Referenced classes of package ch.qos.logback.classic.turbo:
//            TurboFilter, LRUMessageCache

public class DuplicateMessageFilter extends TurboFilter
{

    public DuplicateMessageFilter()
    {
        allowedRepetitions = 5;
        cacheSize = 100;
    }

    public void start()
    {
        msgCache = new LRUMessageCache(cacheSize);
        super.start();
    }

    public void stop()
    {
        msgCache.clear();
        msgCache = null;
        super.stop();
    }

    public FilterReply decide(Marker marker, Logger logger, Level level, String format, Object params[], Throwable t)
    {
        int count = msgCache.getMessageCountAndThenIncrement(format);
        if(count <= allowedRepetitions)
            return FilterReply.NEUTRAL;
        else
            return FilterReply.DENY;
    }

    public int getAllowedRepetitions()
    {
        return allowedRepetitions;
    }

    public void setAllowedRepetitions(int allowedRepetitions)
    {
        this.allowedRepetitions = allowedRepetitions;
    }

    public int getCacheSize()
    {
        return cacheSize;
    }

    public void setCacheSize(int cacheSize)
    {
        this.cacheSize = cacheSize;
    }

    public static final int DEFAULT_CACHE_SIZE = 100;
    public static final int DEFAULT_ALLOWED_REPETITIONS = 5;
    public int allowedRepetitions;
    public int cacheSize;
    private LRUMessageCache msgCache;
}
