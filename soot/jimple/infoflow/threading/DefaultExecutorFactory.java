// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultExecutorFactory.java

package soot.jimple.infoflow.threading;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;
import soot.jimple.infoflow.solver.executors.SetPoolExecutor;

// Referenced classes of package soot.jimple.infoflow.threading:
//            IExecutorFactory

public class DefaultExecutorFactory
    implements IExecutorFactory
{

    public DefaultExecutorFactory()
    {
    }

    public InterruptableExecutor createExecutor(int numThreads, boolean allowSetSemantics, InfoflowConfiguration config)
    {
        if(allowSetSemantics)
            return new SetPoolExecutor(config.getMaxThreadNum() != -1 ? Math.min(config.getMaxThreadNum(), numThreads) : numThreads, 0x7fffffff, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        else
            return new InterruptableExecutor(config.getMaxThreadNum() != -1 ? Math.min(config.getMaxThreadNum(), numThreads) : numThreads, 0x7fffffff, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }
}
