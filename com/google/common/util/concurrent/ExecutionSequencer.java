// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionSequencer.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, Futures, SettableFuture, MoreExecutors, 
//            AsyncCallable

public final class ExecutionSequencer
{
    static final class RunningState extends Enum
    {

        public static RunningState[] values()
        {
            return (RunningState[])$VALUES.clone();
        }

        public static RunningState valueOf(String name)
        {
            return (RunningState)Enum.valueOf(com/google/common/util/concurrent/ExecutionSequencer$RunningState, name);
        }

        public static final RunningState NOT_RUN;
        public static final RunningState CANCELLED;
        public static final RunningState STARTED;
        private static final RunningState $VALUES[];

        static 
        {
            NOT_RUN = new RunningState("NOT_RUN", 0);
            CANCELLED = new RunningState("CANCELLED", 1);
            STARTED = new RunningState("STARTED", 2);
            $VALUES = (new RunningState[] {
                NOT_RUN, CANCELLED, STARTED
            });
        }

        private RunningState(String s, int i)
        {
            super(s, i);
        }
    }


    private ExecutionSequencer()
    {
    }

    public static ExecutionSequencer create()
    {
        return new ExecutionSequencer();
    }

    public ListenableFuture submit(final Callable callable, Executor executor)
    {
        Preconditions.checkNotNull(callable);
        return submitAsync(new AsyncCallable() {

            public ListenableFuture call()
                throws Exception
            {
                return Futures.immediateFuture(callable.call());
            }

            public String toString()
            {
                return callable.toString();
            }

            final Callable val$callable;
            final ExecutionSequencer this$0;

            
            {
                this.this$0 = ExecutionSequencer.this;
                callable = callable1;
                super();
            }
        }
, executor);
    }

    public ListenableFuture submitAsync(final AsyncCallable callable, final Executor executor)
    {
        Preconditions.checkNotNull(callable);
        final AtomicReference runningState = new AtomicReference(RunningState.NOT_RUN);
        AsyncCallable task = new AsyncCallable() {

            public ListenableFuture call()
                throws Exception
            {
                if(!runningState.compareAndSet(RunningState.NOT_RUN, RunningState.STARTED))
                    return Futures.immediateCancelledFuture();
                else
                    return callable.call();
            }

            public String toString()
            {
                return callable.toString();
            }

            final AtomicReference val$runningState;
            final AsyncCallable val$callable;
            final ExecutionSequencer this$0;

            
            {
                this.this$0 = ExecutionSequencer.this;
                runningState = atomicreference;
                callable = asynccallable;
                super();
            }
        }
;
        final SettableFuture newFuture = SettableFuture.create();
        final ListenableFuture oldFuture = (ListenableFuture)ref.getAndSet(newFuture);
        final ListenableFuture taskFuture = Futures.submitAsync(task, new Executor() {

            public void execute(Runnable runnable)
            {
                oldFuture.addListener(runnable, executor);
            }

            final ListenableFuture val$oldFuture;
            final Executor val$executor;
            final ExecutionSequencer this$0;

            
            {
                this.this$0 = ExecutionSequencer.this;
                oldFuture = listenablefuture;
                executor = executor1;
                super();
            }
        }
);
        final ListenableFuture outputFuture = Futures.nonCancellationPropagating(taskFuture);
        Runnable listener = new Runnable() {

            public void run()
            {
                if(taskFuture.isDone() || outputFuture.isCancelled() && runningState.compareAndSet(RunningState.NOT_RUN, RunningState.CANCELLED))
                    newFuture.setFuture(oldFuture);
            }

            final ListenableFuture val$taskFuture;
            final ListenableFuture val$outputFuture;
            final AtomicReference val$runningState;
            final SettableFuture val$newFuture;
            final ListenableFuture val$oldFuture;
            final ExecutionSequencer this$0;

            
            {
                this.this$0 = ExecutionSequencer.this;
                taskFuture = listenablefuture;
                outputFuture = listenablefuture1;
                runningState = atomicreference;
                newFuture = settablefuture;
                oldFuture = listenablefuture2;
                super();
            }
        }
;
        outputFuture.addListener(listener, MoreExecutors.directExecutor());
        taskFuture.addListener(listener, MoreExecutors.directExecutor());
        return outputFuture;
    }

    private final AtomicReference ref = new AtomicReference(Futures.immediateFuture(null));
}
