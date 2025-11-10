// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutorServiceUtil.java

package ch.qos.logback.core.util;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.*;

public class ExecutorServiceUtil
{

    public ExecutorServiceUtil()
    {
    }

    public static ScheduledExecutorService newScheduledExecutorService()
    {
        return new ScheduledThreadPoolExecutor(2, THREAD_FACTORY);
    }

    /**
     * @deprecated Method newExecutorService is deprecated
     */

    public static ExecutorService newExecutorService()
    {
        return newThreadPoolExecutor();
    }

    public static ThreadPoolExecutor newThreadPoolExecutor()
    {
        return new ThreadPoolExecutor(0, 32, 0L, TimeUnit.MILLISECONDS, new SynchronousQueue(), THREAD_FACTORY);
    }

    public static void shutdown(ExecutorService executorService)
    {
        if(executorService != null)
            executorService.shutdownNow();
    }

    private static final ThreadFactory THREAD_FACTORY = new  Object()     /* anonymous class not found */
    class _anm1 {}

;

}
