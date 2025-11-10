// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CacheStats.java

package com.google.common.cache;

import com.google.common.base.*;

public final class CacheStats
{

    public CacheStats(long hitCount, long missCount, long loadSuccessCount, long loadExceptionCount, long totalLoadTime, long evictionCount)
    {
        Preconditions.checkArgument(hitCount >= 0L);
        Preconditions.checkArgument(missCount >= 0L);
        Preconditions.checkArgument(loadSuccessCount >= 0L);
        Preconditions.checkArgument(loadExceptionCount >= 0L);
        Preconditions.checkArgument(totalLoadTime >= 0L);
        Preconditions.checkArgument(evictionCount >= 0L);
        this.hitCount = hitCount;
        this.missCount = missCount;
        this.loadSuccessCount = loadSuccessCount;
        this.loadExceptionCount = loadExceptionCount;
        this.totalLoadTime = totalLoadTime;
        this.evictionCount = evictionCount;
    }

    public long requestCount()
    {
        return hitCount + missCount;
    }

    public long hitCount()
    {
        return hitCount;
    }

    public double hitRate()
    {
        long requestCount = requestCount();
        return requestCount != 0L ? (double)hitCount / (double)requestCount : 1.0D;
    }

    public long missCount()
    {
        return missCount;
    }

    public double missRate()
    {
        long requestCount = requestCount();
        return requestCount != 0L ? (double)missCount / (double)requestCount : 0.0D;
    }

    public long loadCount()
    {
        return loadSuccessCount + loadExceptionCount;
    }

    public long loadSuccessCount()
    {
        return loadSuccessCount;
    }

    public long loadExceptionCount()
    {
        return loadExceptionCount;
    }

    public double loadExceptionRate()
    {
        long totalLoadCount = loadSuccessCount + loadExceptionCount;
        return totalLoadCount != 0L ? (double)loadExceptionCount / (double)totalLoadCount : 0.0D;
    }

    public long totalLoadTime()
    {
        return totalLoadTime;
    }

    public double averageLoadPenalty()
    {
        long totalLoadCount = loadSuccessCount + loadExceptionCount;
        return totalLoadCount != 0L ? (double)totalLoadTime / (double)totalLoadCount : 0.0D;
    }

    public long evictionCount()
    {
        return evictionCount;
    }

    public CacheStats minus(CacheStats other)
    {
        return new CacheStats(Math.max(0L, hitCount - other.hitCount), Math.max(0L, missCount - other.missCount), Math.max(0L, loadSuccessCount - other.loadSuccessCount), Math.max(0L, loadExceptionCount - other.loadExceptionCount), Math.max(0L, totalLoadTime - other.totalLoadTime), Math.max(0L, evictionCount - other.evictionCount));
    }

    public CacheStats plus(CacheStats other)
    {
        return new CacheStats(hitCount + other.hitCount, missCount + other.missCount, loadSuccessCount + other.loadSuccessCount, loadExceptionCount + other.loadExceptionCount, totalLoadTime + other.totalLoadTime, evictionCount + other.evictionCount);
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            Long.valueOf(hitCount), Long.valueOf(missCount), Long.valueOf(loadSuccessCount), Long.valueOf(loadExceptionCount), Long.valueOf(totalLoadTime), Long.valueOf(evictionCount)
        });
    }

    public boolean equals(Object object)
    {
        if(object instanceof CacheStats)
        {
            CacheStats other = (CacheStats)object;
            return hitCount == other.hitCount && missCount == other.missCount && loadSuccessCount == other.loadSuccessCount && loadExceptionCount == other.loadExceptionCount && totalLoadTime == other.totalLoadTime && evictionCount == other.evictionCount;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return MoreObjects.toStringHelper(this).add("hitCount", hitCount).add("missCount", missCount).add("loadSuccessCount", loadSuccessCount).add("loadExceptionCount", loadExceptionCount).add("totalLoadTime", totalLoadTime).add("evictionCount", evictionCount).toString();
    }

    private final long hitCount;
    private final long missCount;
    private final long loadSuccessCount;
    private final long loadExceptionCount;
    private final long totalLoadTime;
    private final long evictionCount;
}
