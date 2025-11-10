// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecoveryCoordinator.java

package ch.qos.logback.core.recovery;


public class RecoveryCoordinator
{

    public RecoveryCoordinator()
    {
        backOffCoefficient = 20L;
        currentTime = UNSET;
        next = getCurrentTime() + getBackoffCoefficient();
    }

    public RecoveryCoordinator(long currentTime)
    {
        backOffCoefficient = 20L;
        this.currentTime = UNSET;
        this.currentTime = currentTime;
        next = getCurrentTime() + getBackoffCoefficient();
    }

    public boolean isTooSoon()
    {
        long now = getCurrentTime();
        if(now > next)
        {
            next = now + getBackoffCoefficient();
            return false;
        } else
        {
            return true;
        }
    }

    void setCurrentTime(long forcedTime)
    {
        currentTime = forcedTime;
    }

    private long getCurrentTime()
    {
        if(currentTime != UNSET)
            return currentTime;
        else
            return System.currentTimeMillis();
    }

    private long getBackoffCoefficient()
    {
        long currentCoeff = backOffCoefficient;
        if(backOffCoefficient < BACKOFF_COEFFICIENT_MAX)
            backOffCoefficient *= 4L;
        return currentCoeff;
    }

    public static final long BACKOFF_COEFFICIENT_MIN = 20L;
    public static final long BACKOFF_MULTIPLIER = 4L;
    static long BACKOFF_COEFFICIENT_MAX = 0x50000L;
    private long backOffCoefficient;
    private static long UNSET = -1L;
    private long currentTime;
    private long next;

}
