// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinedFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            AggregateFuture, AsyncCallable, InterruptibleTask, ListenableFuture

final class CombinedFuture extends AggregateFuture
{
    private final class CallableInterruptibleTask extends CombinedFutureInterruptibleTask
    {

        Object runInterruptibly()
            throws Exception
        {
            thrownByExecute = false;
            return callable.call();
        }

        void setValue(Object value)
        {
            set(value);
        }

        String toPendingString()
        {
            return callable.toString();
        }

        private final Callable callable;
        final CombinedFuture this$0;

        public CallableInterruptibleTask(Callable callable, Executor listenerExecutor)
        {
            this$0 = CombinedFuture.this;
            super(listenerExecutor);
            this.callable = (Callable)Preconditions.checkNotNull(callable);
        }
    }

    private final class AsyncCallableInterruptibleTask extends CombinedFutureInterruptibleTask
    {

        ListenableFuture runInterruptibly()
            throws Exception
        {
            thrownByExecute = false;
            ListenableFuture result = callable.call();
            return (ListenableFuture)Preconditions.checkNotNull(result, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", callable);
        }

        void setValue(ListenableFuture value)
        {
            setFuture(value);
        }

        String toPendingString()
        {
            return callable.toString();
        }

        volatile void setValue(Object obj)
        {
            setValue((ListenableFuture)obj);
        }

        volatile Object runInterruptibly()
            throws Exception
        {
            return runInterruptibly();
        }

        private final AsyncCallable callable;
        final CombinedFuture this$0;

        public AsyncCallableInterruptibleTask(AsyncCallable callable, Executor listenerExecutor)
        {
            this$0 = CombinedFuture.this;
            super(listenerExecutor);
            this.callable = (AsyncCallable)Preconditions.checkNotNull(callable);
        }
    }

    private abstract class CombinedFutureInterruptibleTask extends InterruptibleTask
    {

        final boolean isDone()
        {
            return CombinedFuture.this.isDone();
        }

        final void execute()
        {
            try
            {
                listenerExecutor.execute(this);
            }
            catch(RejectedExecutionException e)
            {
                if(thrownByExecute)
                    setException(e);
            }
        }

        final void afterRanInterruptibly(Object result, Throwable error)
        {
            if(error != null)
            {
                if(error instanceof ExecutionException)
                    setException(error.getCause());
                else
                if(error instanceof CancellationException)
                    cancel(false);
                else
                    setException(error);
            } else
            {
                setValue(result);
            }
        }

        abstract void setValue(Object obj);

        private final Executor listenerExecutor;
        boolean thrownByExecute;
        final CombinedFuture this$0;

        public CombinedFutureInterruptibleTask(Executor listenerExecutor)
        {
            this$0 = CombinedFuture.this;
            super();
            thrownByExecute = true;
            this.listenerExecutor = (Executor)Preconditions.checkNotNull(listenerExecutor);
        }
    }

    private final class CombinedFutureRunningState extends AggregateFuture.RunningState
    {

        void collectOneValue(boolean flag, int i, Object obj)
        {
        }

        void handleAllCompleted()
        {
            CombinedFutureInterruptibleTask localTask = task;
            if(localTask != null)
                localTask.execute();
            else
                Preconditions.checkState(isDone());
        }

        void releaseResourcesAfterFailure()
        {
            super.releaseResourcesAfterFailure();
            task = null;
        }

        void interruptTask()
        {
            CombinedFutureInterruptibleTask localTask = task;
            if(localTask != null)
                localTask.interruptTask();
        }

        private CombinedFutureInterruptibleTask task;
        final CombinedFuture this$0;

        CombinedFutureRunningState(ImmutableCollection futures, boolean allMustSucceed, CombinedFutureInterruptibleTask task)
        {
            this$0 = CombinedFuture.this;
            super(CombinedFuture.this, futures, allMustSucceed, false);
            this.task = task;
        }
    }


    CombinedFuture(ImmutableCollection futures, boolean allMustSucceed, Executor listenerExecutor, AsyncCallable callable)
    {
        init(new CombinedFutureRunningState(futures, allMustSucceed, new AsyncCallableInterruptibleTask(callable, listenerExecutor)));
    }

    CombinedFuture(ImmutableCollection futures, boolean allMustSucceed, Executor listenerExecutor, Callable callable)
    {
        init(new CombinedFutureRunningState(futures, allMustSucceed, new CallableInterruptibleTask(callable, listenerExecutor)));
    }
}
