// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetPoolExecutor.java

package soot.jimple.infoflow.solver.executors;

import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package soot.jimple.infoflow.solver.executors:
//            InterruptableExecutor

public class SetPoolExecutor extends InterruptableExecutor
{

    public SetPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue workQueue)
    {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue);
        waiting = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public void execute(Runnable command)
    {
        if(waiting.add(command))
            super.execute(command);
    }

    protected void afterExecute(Runnable r, Throwable t)
    {
        waiting.remove(r);
        super.afterExecute(r, t);
    }

    public void interrupt()
    {
        super.interrupt();
        waiting.clear();
    }

    public void shutdown()
    {
        super.shutdown();
        waiting.clear();
    }

    public List shutdownNow()
    {
        List tasks = super.shutdownNow();
        waiting.clear();
        return tasks;
    }

    protected Set waiting;
}
