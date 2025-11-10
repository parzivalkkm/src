// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequentialExecutor.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

final class SequentialExecutor
    implements Executor
{
    private final class QueueWorker
        implements Runnable
    {

        public void run()
        {
            try
            {
                workOnQueue();
            }
            catch(Error e)
            {
                synchronized(queue)
                {
                    workerRunningState = WorkerRunningState.IDLE;
                }
                throw e;
            }
        }

        private void workOnQueue()
        {
            boolean interruptedDuringTask;
            boolean hasSetRunning;
            interruptedDuringTask = false;
            hasSetRunning = false;
_L3:
            synchronized(queue)
            {
                if(hasSetRunning)
                    break MISSING_BLOCK_LABEL_67;
                if(workerRunningState != WorkerRunningState.RUNNING)
                    break MISSING_BLOCK_LABEL_46;
            }
            if(interruptedDuringTask)
                Thread.currentThread().interrupt();
            return;
            workerRunCount++;
            workerRunningState = WorkerRunningState.RUNNING;
            hasSetRunning = true;
            Runnable task;
            task = (Runnable)queue.poll();
            if(task != null)
                break MISSING_BLOCK_LABEL_112;
            workerRunningState = WorkerRunningState.IDLE;
            deque;
            JVM INSTR monitorexit ;
            if(interruptedDuringTask)
                Thread.currentThread().interrupt();
            return;
            deque;
            JVM INSTR monitorexit ;
              goto _L1
            exception;
            throw exception;
_L1:
            interruptedDuringTask |= Thread.interrupted();
            try
            {
                task.run();
            }
            catch(RuntimeException e)
            {
                SequentialExecutor.log.log(Level.SEVERE, (new StringBuilder()).append("Exception while executing runnable ").append(task).toString(), e);
            }
            if(true) goto _L3; else goto _L2
_L2:
            Exception exception1;
            exception1;
            if(interruptedDuringTask)
                Thread.currentThread().interrupt();
            throw exception1;
        }

        final SequentialExecutor this$0;

        private QueueWorker()
        {
            this$0 = SequentialExecutor.this;
            super();
        }

    }

    static final class WorkerRunningState extends Enum
    {

        public static WorkerRunningState[] values()
        {
            return (WorkerRunningState[])$VALUES.clone();
        }

        public static WorkerRunningState valueOf(String name)
        {
            return (WorkerRunningState)Enum.valueOf(com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState, name);
        }

        public static final WorkerRunningState IDLE;
        public static final WorkerRunningState QUEUING;
        public static final WorkerRunningState QUEUED;
        public static final WorkerRunningState RUNNING;
        private static final WorkerRunningState $VALUES[];

        static 
        {
            IDLE = new WorkerRunningState("IDLE", 0);
            QUEUING = new WorkerRunningState("QUEUING", 1);
            QUEUED = new WorkerRunningState("QUEUED", 2);
            RUNNING = new WorkerRunningState("RUNNING", 3);
            $VALUES = (new WorkerRunningState[] {
                IDLE, QUEUING, QUEUED, RUNNING
            });
        }

        private WorkerRunningState(String s, int i)
        {
            super(s, i);
        }
    }


    SequentialExecutor(Executor executor)
    {
        workerRunningState = WorkerRunningState.IDLE;
        workerRunCount = 0L;
        this.executor = (Executor)Preconditions.checkNotNull(executor);
    }

    public void execute(final Runnable task)
    {
label0:
        {
            Preconditions.checkNotNull(task);
            synchronized(queue)
            {
                if(workerRunningState != WorkerRunningState.RUNNING && workerRunningState != WorkerRunningState.QUEUED)
                    break label0;
                queue.add(task);
            }
            return;
        }
        Runnable submittedTask;
        long oldRunCount;
        oldRunCount = workerRunCount;
        submittedTask = new Runnable() {

            public void run()
            {
                task.run();
            }

            final Runnable val$task;
            final SequentialExecutor this$0;

            
            {
                this.this$0 = SequentialExecutor.this;
                task = runnable;
                super();
            }
        }
;
        queue.add(submittedTask);
        workerRunningState = WorkerRunningState.QUEUING;
        deque;
        JVM INSTR monitorexit ;
        break MISSING_BLOCK_LABEL_95;
        exception;
        throw exception;
        try
        {
            executor.execute(worker);
        }
        catch(Throwable t)
        {
            synchronized(queue)
            {
                boolean removed = (workerRunningState == WorkerRunningState.IDLE || workerRunningState == WorkerRunningState.QUEUING) && queue.removeLastOccurrence(submittedTask);
                if(!(t instanceof RejectedExecutionException) || removed)
                    throw t;
            }
            return;
        }
        boolean alreadyMarkedQueued = workerRunningState != WorkerRunningState.QUEUING;
        if(alreadyMarkedQueued)
            return;
        synchronized(queue)
        {
            if(workerRunCount == oldRunCount && workerRunningState == WorkerRunningState.QUEUING)
                workerRunningState = WorkerRunningState.QUEUED;
        }
        return;
    }

    private static final Logger log = Logger.getLogger(com/google/common/util/concurrent/SequentialExecutor.getName());
    private final Executor executor;
    private final Deque queue = new ArrayDeque();
    private WorkerRunningState workerRunningState;
    private long workerRunCount;
    private final QueueWorker worker = new QueueWorker();






}
