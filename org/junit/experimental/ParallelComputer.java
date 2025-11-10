// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParallelComputer.java

package org.junit.experimental;

import java.util.concurrent.*;
import org.junit.runner.Computer;
import org.junit.runner.Runner;
import org.junit.runners.ParentRunner;
import org.junit.runners.model.*;

public class ParallelComputer extends Computer
{

    public ParallelComputer(boolean classes, boolean methods)
    {
        this.classes = classes;
        this.methods = methods;
    }

    public static Computer classes()
    {
        return new ParallelComputer(true, false);
    }

    public static Computer methods()
    {
        return new ParallelComputer(false, true);
    }

    private static Runner parallelize(Runner runner)
    {
        if(runner instanceof ParentRunner)
            ((ParentRunner)runner).setScheduler(new RunnerScheduler() {

                public void schedule(Runnable childStatement)
                {
                    fService.submit(childStatement);
                }

                public void finished()
                {
                    try
                    {
                        fService.shutdown();
                        fService.awaitTermination(0x7fffffffffffffffL, TimeUnit.NANOSECONDS);
                    }
                    catch(InterruptedException e)
                    {
                        e.printStackTrace(System.err);
                    }
                }

                private final ExecutorService fService = Executors.newCachedThreadPool();

            }
);
        return runner;
    }

    public Runner getSuite(RunnerBuilder builder, Class classes[])
        throws InitializationError
    {
        Runner suite = super.getSuite(builder, classes);
        return this.classes ? parallelize(suite) : suite;
    }

    protected Runner getRunner(RunnerBuilder builder, Class testClass)
        throws Throwable
    {
        Runner runner = super.getRunner(builder, testClass);
        return methods ? parallelize(runner) : runner;
    }

    private final boolean classes;
    private final boolean methods;
}
