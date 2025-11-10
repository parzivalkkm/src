// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AggregateFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, AbstractFuture, AggregateFutureState, MoreExecutors, 
//            Futures

abstract class AggregateFuture extends AbstractFuture.TrustedFuture
{
    abstract class RunningState extends AggregateFutureState
        implements Runnable
    {

        public final void run()
        {
            decrementCountAndMaybeComplete();
        }

        private void init()
        {
            if(futures.isEmpty())
            {
                handleAllCompleted();
                return;
            }
            if(allMustSucceed)
            {
                int i = 0;
                final ListenableFuture listenable;
                final int index;
                for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator1 = futures.iterator(); unmodifiableiterator1.hasNext(); listenable.addListener(new Runnable() {

        public void run()
        {
            handleOneInputDone(index, listenable);
            decrementCountAndMaybeComplete();
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            decrementCountAndMaybeComplete();
            throw exception;
        }

        final int val$index;
        final ListenableFuture val$listenable;
        final RunningState this$1;

                
                {
                    this.this$1 = RunningState.this;
                    index = i;
                    listenable = listenablefuture;
                    super();
                }
    }
, MoreExecutors.directExecutor()))
                {
                    listenable = (ListenableFuture)unmodifiableiterator1.next();
                    index = i++;
                }

            } else
            {
                ListenableFuture listenable;
                for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = futures.iterator(); unmodifiableiterator.hasNext(); listenable.addListener(this, MoreExecutors.directExecutor()))
                    listenable = (ListenableFuture)unmodifiableiterator.next();

            }
        }

        private void handleException(Throwable throwable)
        {
            Preconditions.checkNotNull(throwable);
            boolean completedWithFailure = false;
            boolean firstTimeSeeingThisException = true;
            if(allMustSucceed)
            {
                completedWithFailure = setException(throwable);
                if(completedWithFailure)
                    releaseResourcesAfterFailure();
                else
                    firstTimeSeeingThisException = AggregateFuture.addCausalChain(getOrInitSeenExceptions(), throwable);
            }
            if((throwable instanceof Error) | allMustSucceed & (!completedWithFailure) & firstTimeSeeingThisException)
            {
                String message = (throwable instanceof Error) ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first";
                AggregateFuture.logger.log(Level.SEVERE, message, throwable);
            }
        }

        final void addInitialException(Set seen)
        {
            boolean flag;
            if(!isCancelled())
                flag = AggregateFuture.addCausalChain(seen, tryInternalFastPathGetFailure());
        }

        private void handleOneInputDone(int index, Future future)
        {
            Preconditions.checkState(allMustSucceed || !isDone() || isCancelled(), "Future was done before all dependencies completed");
            try
            {
                Preconditions.checkState(future.isDone(), "Tried to set value from future which is not done");
                if(allMustSucceed)
                {
                    if(future.isCancelled())
                    {
                        runningState = null;
                        cancel(false);
                    } else
                    {
                        Object result = Futures.getDone(future);
                        if(collectsValues)
                            collectOneValue(allMustSucceed, index, result);
                    }
                } else
                if(collectsValues && !future.isCancelled())
                    collectOneValue(allMustSucceed, index, Futures.getDone(future));
            }
            catch(ExecutionException e)
            {
                handleException(e.getCause());
            }
            catch(Throwable t)
            {
                handleException(t);
            }
        }

        private void decrementCountAndMaybeComplete()
        {
            int newRemaining = decrementRemainingAndGet();
            Preconditions.checkState(newRemaining >= 0, "Less than 0 remaining futures");
            if(newRemaining == 0)
                processCompleted();
        }

        private void processCompleted()
        {
            if(collectsValues & (!allMustSucceed))
            {
                int i = 0;
                ListenableFuture listenable;
                for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = futures.iterator(); unmodifiableiterator.hasNext(); handleOneInputDone(i++, listenable))
                    listenable = (ListenableFuture)unmodifiableiterator.next();

            }
            handleAllCompleted();
        }

        void releaseResourcesAfterFailure()
        {
            futures = null;
        }

        abstract void collectOneValue(boolean flag, int i, Object obj);

        abstract void handleAllCompleted();

        void interruptTask()
        {
        }

        private ImmutableCollection futures;
        private final boolean allMustSucceed;
        private final boolean collectsValues;
        final AggregateFuture this$0;





        RunningState(ImmutableCollection futures, boolean allMustSucceed, boolean collectsValues)
        {
            this.this$0 = AggregateFuture.this;
            super(futures.size());
            this.futures = (ImmutableCollection)Preconditions.checkNotNull(futures);
            this.allMustSucceed = allMustSucceed;
            this.collectsValues = collectsValues;
        }
    }


    AggregateFuture()
    {
    }

    protected final void afterDone()
    {
        super.afterDone();
        RunningState localRunningState = runningState;
        if(localRunningState != null)
        {
            runningState = null;
            ImmutableCollection futures = localRunningState.futures;
            boolean wasInterrupted = wasInterrupted();
            if(wasInterrupted)
                localRunningState.interruptTask();
            if(isCancelled() & (futures != null))
            {
                ListenableFuture future;
                for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = futures.iterator(); unmodifiableiterator.hasNext(); future.cancel(wasInterrupted))
                    future = (ListenableFuture)unmodifiableiterator.next();

            }
        }
    }

    protected String pendingToString()
    {
        RunningState localRunningState = runningState;
        if(localRunningState == null)
            return null;
        ImmutableCollection localFutures = localRunningState.futures;
        if(localFutures != null)
            return (new StringBuilder()).append("futures=[").append(localFutures).append("]").toString();
        else
            return null;
    }

    final void init(RunningState runningState)
    {
        this.runningState = runningState;
        runningState.init();
    }

    private static boolean addCausalChain(Set seen, Throwable t)
    {
        for(; t != null; t = t.getCause())
        {
            boolean firstTimeSeen = seen.add(t);
            if(!firstTimeSeen)
                return false;
        }

        return true;
    }

    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/AggregateFuture.getName());
    private RunningState runningState;




}
