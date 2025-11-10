// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowDroidTimeoutWatcher.java

package soot.jimple.infoflow.memory;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.memory.reasons.TimeoutReason;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.util.ThreadUtils;

// Referenced classes of package soot.jimple.infoflow.memory:
//            IMemoryBoundedSolver, ISolversTerminatedCallback

public class FlowDroidTimeoutWatcher
    implements IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification
{
    private static final class SolverState extends Enum
    {

        public static SolverState[] values()
        {
            return (SolverState[])$VALUES.clone();
        }

        public static SolverState valueOf(String name)
        {
            return (SolverState)Enum.valueOf(soot/jimple/infoflow/memory/FlowDroidTimeoutWatcher$SolverState, name);
        }

        public static final SolverState IDLE;
        public static final SolverState RUNNING;
        public static final SolverState DONE;
        private static final SolverState $VALUES[];

        static 
        {
            IDLE = new SolverState("IDLE", 0);
            RUNNING = new SolverState("RUNNING", 1);
            DONE = new SolverState("DONE", 2);
            $VALUES = (new SolverState[] {
                IDLE, RUNNING, DONE
            });
        }

        private SolverState(String s, int i)
        {
            super(s, i);
        }
    }


    public FlowDroidTimeoutWatcher(long timeout)
    {
        logger = LoggerFactory.getLogger(getClass());
        solvers = new ConcurrentHashMap();
        stopped = false;
        terminationCallback = null;
        this.timeout = timeout;
        results = null;
    }

    public FlowDroidTimeoutWatcher(long timeout, InfoflowResults res)
    {
        logger = LoggerFactory.getLogger(getClass());
        solvers = new ConcurrentHashMap();
        stopped = false;
        terminationCallback = null;
        this.timeout = timeout;
        results = res;
    }

    public long getTimeout()
    {
        return timeout;
    }

    public void addSolver(IMemoryBoundedSolver solver)
    {
        solvers.put(solver, SolverState.IDLE);
        solver.addStatusListener(this);
    }

    public void start()
    {
        final long startTime = System.nanoTime();
        logger.info("FlowDroid timeout watcher started");
        stopped = false;
        ThreadUtils.createGenericThread(new Runnable() {

            public void run()
            {
                boolean allTerminated = isTerminated();
                long timeoutNano = TimeUnit.SECONDS.toNanos(timeout);
                do
                {
                    if(stopped || System.nanoTime() - startTime >= timeoutNano)
                        break;
                    allTerminated = isTerminated();
                    if(allTerminated)
                        break;
                    try
                    {
                        Thread.sleep(1000L);
                    }
                    catch(InterruptedException interruptedexception) { }
                } while(true);
                long timeElapsed = TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - startTime);
                if(!stopped && !allTerminated)
                {
                    logger.warn("Timeout reached, stopping the solvers...");
                    if(results != null)
                        results.addException("Timeout reached");
                    TimeoutReason reason = new TimeoutReason(timeElapsed, timeout);
                    IMemoryBoundedSolver solver;
                    for(Iterator iterator = solvers.keySet().iterator(); iterator.hasNext(); solver.forceTerminate(reason))
                        solver = (IMemoryBoundedSolver)iterator.next();

                    if(terminationCallback != null)
                        terminationCallback.onSolversTerminated();
                }
                logger.info("FlowDroid timeout watcher terminated");
            }

            private boolean isTerminated()
            {
                for(Iterator iterator = solvers.keySet().iterator(); iterator.hasNext();)
                {
                    IMemoryBoundedSolver solver = (IMemoryBoundedSolver)iterator.next();
                    if(solvers.get(solver) != SolverState.DONE || !solver.isTerminated())
                        return false;
                }

                return true;
            }

            final long val$startTime;
            final FlowDroidTimeoutWatcher this$0;

            
            {
                this.this$0 = FlowDroidTimeoutWatcher.this;
                startTime = l;
                super();
            }
        }
, "FlowDroid Timeout Watcher", true).start();
    }

    public void stop()
    {
        stopped = true;
    }

    public void reset()
    {
        stopped = false;
        IMemoryBoundedSolver solver;
        for(Iterator iterator = solvers.keySet().iterator(); iterator.hasNext(); solvers.put(solver, SolverState.IDLE))
            solver = (IMemoryBoundedSolver)iterator.next();

    }

    public void notifySolverStarted(IMemoryBoundedSolver solver)
    {
        solvers.put(solver, SolverState.RUNNING);
    }

    public void notifySolverTerminated(IMemoryBoundedSolver solver)
    {
        solvers.put(solver, SolverState.DONE);
    }

    public void setTerminationCallback(ISolversTerminatedCallback terminationCallback)
    {
        this.terminationCallback = terminationCallback;
    }

    private final Logger logger;
    private final long timeout;
    private final InfoflowResults results;
    private final Map solvers;
    private volatile boolean stopped;
    private ISolversTerminatedCallback terminationCallback;






}
