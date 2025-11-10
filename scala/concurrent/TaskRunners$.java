// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskRunners.scala

package scala.concurrent;

import java.util.concurrent.*;

// Referenced classes of package scala.concurrent:
//            ThreadRunner, JavaConversions$, FutureTaskRunner

/**
 * @deprecated Class TaskRunners$ is deprecated
 */

public final class TaskRunners$
{

    public FutureTaskRunner threadRunner()
    {
        return threadRunner;
    }

    public FutureTaskRunner threadPoolRunner()
    {
        return threadPoolRunner;
    }

    private TaskRunners$()
    {
        int numCores = Runtime.getRuntime().availableProcessors();
        LinkedBlockingQueue workQueue = new LinkedBlockingQueue();
        ThreadPoolExecutor exec;
        threadPoolRunner = JavaConversions$.MODULE$.asTaskRunner(exec = new ThreadPoolExecutor(numCores, numCores, 60000L, TimeUnit.MILLISECONDS, workQueue, new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy()));
    }

    public static final TaskRunners$ MODULE$ = this;
    private final FutureTaskRunner threadRunner = new ThreadRunner();
    private final FutureTaskRunner threadPoolRunner;

    static 
    {
        new TaskRunners$();
    }
}
