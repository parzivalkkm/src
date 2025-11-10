// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForkJoinWorkerThread.java

package scala.concurrent.forkjoin;


// Referenced classes of package scala.concurrent.forkjoin:
//            ForkJoinPool

public class ForkJoinWorkerThread extends Thread
{

    protected ForkJoinWorkerThread(ForkJoinPool pool)
    {
        super(pool.nextWorkerName());
        setDaemon(true);
        Thread.UncaughtExceptionHandler ueh = pool.ueh;
        if(ueh != null)
            setUncaughtExceptionHandler(ueh);
        this.pool = pool;
        pool.registerWorker(workQueue = new ForkJoinPool.WorkQueue(pool, this, pool.localMode));
    }

    public ForkJoinPool getPool()
    {
        return pool;
    }

    public int getPoolIndex()
    {
        return workQueue.poolIndex;
    }

    protected void onStart()
    {
    }

    protected void onTermination(Throwable throwable)
    {
    }

    public void run()
    {
        Throwable exception = null;
        onStart();
        pool.runWorker(workQueue);
        onTermination(exception);
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_181;
        Throwable ex;
        ex;
        if(exception == null)
            exception = ex;
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_181;
        Exception exception1;
        exception1;
        pool.deregisterWorker(this, exception);
        throw exception1;
        ex;
        exception = ex;
        onTermination(exception);
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_181;
        ex;
        if(exception == null)
            exception = ex;
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_181;
        Exception exception2;
        exception2;
        pool.deregisterWorker(this, exception);
        throw exception2;
        Exception exception3;
        exception3;
        onTermination(exception);
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_178;
        Throwable ex;
        ex;
        if(exception == null)
            exception = ex;
        pool.deregisterWorker(this, exception);
        break MISSING_BLOCK_LABEL_178;
        Exception exception4;
        exception4;
        pool.deregisterWorker(this, exception);
        throw exception4;
        throw exception3;
    }

    final ForkJoinPool.WorkQueue workQueue;
    final ForkJoinPool pool;
}
