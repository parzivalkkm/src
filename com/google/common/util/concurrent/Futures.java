// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Futures.java

package com.google.common.util.concurrent;

import com.google.common.base.*;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

// Referenced classes of package com.google.common.util.concurrent:
//            GwtFuturesCatchingSpecialization, ListenableFuture, ExecutionError, UncheckedExecutionException, 
//            ImmediateFuture, TrustedListenableFutureTask, MoreExecutors, AbstractCatchingFuture, 
//            TimeoutFuture, AbstractTransformFuture, CollectionFuture, Uninterruptibles, 
//            FuturesGetChecked, Partially, CheckedFuture, AsyncCallable, 
//            AsyncFunction, FutureCallback, AbstractCheckedFuture, AbstractFuture, 
//            CombinedFuture

public final class Futures extends GwtFuturesCatchingSpecialization
{
    private static class MappingCheckedFuture extends AbstractCheckedFuture
    {

        protected Exception mapException(Exception e)
        {
            return (Exception)mapper.apply(e);
        }

        final Function mapper;

        MappingCheckedFuture(ListenableFuture delegate, Function mapper)
        {
            super(delegate);
            this.mapper = (Function)Preconditions.checkNotNull(mapper);
        }
    }

    private static final class CallbackListener
        implements Runnable
    {

        public void run()
        {
            Object value;
            try
            {
                value = Futures.getDone(future);
            }
            catch(ExecutionException e)
            {
                callback.onFailure(e.getCause());
                return;
            }
            catch(Throwable e)
            {
                callback.onFailure(e);
                return;
            }
            callback.onSuccess(value);
        }

        public String toString()
        {
            return MoreObjects.toStringHelper(this).addValue(callback).toString();
        }

        final Future future;
        final FutureCallback callback;

        CallbackListener(Future future, FutureCallback callback)
        {
            this.future = future;
            this.callback = callback;
        }
    }

    private static final class InCompletionOrderState
    {

        private void recordOutputCancellation(boolean interruptIfRunning)
        {
            wasCancelled = true;
            if(!interruptIfRunning)
                shouldInterrupt = false;
            recordCompletion();
        }

        private void recordInputCompletion(ImmutableList delegates, int inputFutureIndex)
        {
            ListenableFuture inputFuture = inputFutures[inputFutureIndex];
            inputFutures[inputFutureIndex] = null;
            for(int i = delegateIndex; i < delegates.size(); i++)
                if(((AbstractFuture)delegates.get(i)).setFuture(inputFuture))
                {
                    recordCompletion();
                    delegateIndex = i + 1;
                    return;
                }

            delegateIndex = delegates.size();
        }

        private void recordCompletion()
        {
            if(incompleteOutputCount.decrementAndGet() == 0 && wasCancelled)
            {
                ListenableFuture alistenablefuture[] = inputFutures;
                int i = alistenablefuture.length;
                for(int j = 0; j < i; j++)
                {
                    ListenableFuture toCancel = alistenablefuture[j];
                    if(toCancel != null)
                        toCancel.cancel(shouldInterrupt);
                }

            }
        }

        private boolean wasCancelled;
        private boolean shouldInterrupt;
        private final AtomicInteger incompleteOutputCount;
        private final ListenableFuture inputFutures[];
        private volatile int delegateIndex;





        private InCompletionOrderState(ListenableFuture inputFutures[])
        {
            wasCancelled = false;
            shouldInterrupt = true;
            delegateIndex = 0;
            this.inputFutures = inputFutures;
            incompleteOutputCount = new AtomicInteger(inputFutures.length);
        }

    }

    private static final class InCompletionOrderFuture extends AbstractFuture
    {

        public boolean cancel(boolean interruptIfRunning)
        {
            InCompletionOrderState localState = state;
            if(super.cancel(interruptIfRunning))
            {
                localState.recordOutputCancellation(interruptIfRunning);
                return true;
            } else
            {
                return false;
            }
        }

        protected void afterDone()
        {
            state = null;
        }

        protected String pendingToString()
        {
            InCompletionOrderState localState = state;
            if(localState != null)
                return (new StringBuilder()).append("inputCount=[").append(localState.inputFutures.length).append("], remaining=[").append(localState.incompleteOutputCount.get()).append("]").toString();
            else
                return null;
        }

        private InCompletionOrderState state;

        private InCompletionOrderFuture(InCompletionOrderState state)
        {
            this.state = state;
        }

    }

    private static final class NonCancellationPropagatingFuture extends AbstractFuture.TrustedFuture
        implements Runnable
    {

        public void run()
        {
            ListenableFuture localDelegate = _flddelegate;
            if(localDelegate != null)
                setFuture(localDelegate);
        }

        protected String pendingToString()
        {
            ListenableFuture localDelegate = _flddelegate;
            if(localDelegate != null)
                return (new StringBuilder()).append("delegate=[").append(localDelegate).append("]").toString();
            else
                return null;
        }

        protected void afterDone()
        {
            _flddelegate = null;
        }

        private ListenableFuture _flddelegate;

        NonCancellationPropagatingFuture(ListenableFuture delegate)
        {
            _flddelegate = delegate;
        }
    }

    public static final class FutureCombiner
    {

        public ListenableFuture callAsync(AsyncCallable combiner, Executor executor)
        {
            return new CombinedFuture(futures, allMustSucceed, executor, combiner);
        }

        public ListenableFuture call(Callable combiner, Executor executor)
        {
            return new CombinedFuture(futures, allMustSucceed, executor, combiner);
        }

        public ListenableFuture run(final Runnable combiner, Executor executor)
        {
            return call(new Callable() {

                public Void call()
                    throws Exception
                {
                    combiner.run();
                    return null;
                }

                public volatile Object call()
                    throws Exception
                {
                    return call();
                }

                final Runnable val$combiner;
                final FutureCombiner this$0;

                
                {
                    this.this$0 = FutureCombiner.this;
                    combiner = runnable;
                    super();
                }
            }
, executor);
        }

        private final boolean allMustSucceed;
        private final ImmutableList futures;

        private FutureCombiner(boolean allMustSucceed, ImmutableList futures)
        {
            this.allMustSucceed = allMustSucceed;
            this.futures = futures;
        }

    }


    private Futures()
    {
    }

    /**
     * @deprecated Method makeChecked is deprecated
     */

    public static CheckedFuture makeChecked(ListenableFuture future, Function mapper)
    {
        return new MappingCheckedFuture((ListenableFuture)Preconditions.checkNotNull(future), mapper);
    }

    public static ListenableFuture immediateFuture(Object value)
    {
        if(value == null)
        {
            ListenableFuture typedNull = ImmediateFuture.ImmediateSuccessfulFuture.NULL;
            return typedNull;
        } else
        {
            return new ImmediateFuture.ImmediateSuccessfulFuture(value);
        }
    }

    /**
     * @deprecated Method immediateCheckedFuture is deprecated
     */

    public static CheckedFuture immediateCheckedFuture(Object value)
    {
        return new ImmediateFuture.ImmediateSuccessfulCheckedFuture(value);
    }

    public static ListenableFuture immediateFailedFuture(Throwable throwable)
    {
        Preconditions.checkNotNull(throwable);
        return new ImmediateFuture.ImmediateFailedFuture(throwable);
    }

    public static ListenableFuture immediateCancelledFuture()
    {
        return new ImmediateFuture.ImmediateCancelledFuture();
    }

    /**
     * @deprecated Method immediateFailedCheckedFuture is deprecated
     */

    public static CheckedFuture immediateFailedCheckedFuture(Exception exception)
    {
        Preconditions.checkNotNull(exception);
        return new ImmediateFuture.ImmediateFailedCheckedFuture(exception);
    }

    public static ListenableFuture submitAsync(AsyncCallable callable, Executor executor)
    {
        TrustedListenableFutureTask task = TrustedListenableFutureTask.create(callable);
        executor.execute(task);
        return task;
    }

    public static ListenableFuture scheduleAsync(AsyncCallable callable, long delay, TimeUnit timeUnit, ScheduledExecutorService executorService)
    {
        TrustedListenableFutureTask task = TrustedListenableFutureTask.create(callable);
        Future scheduled = executorService.schedule(task, delay, timeUnit);
        task.addListener(new Runnable(scheduled) {

            public void run()
            {
                scheduled.cancel(false);
            }

            final Future val$scheduled;

            
            {
                scheduled = future;
                super();
            }
        }
, MoreExecutors.directExecutor());
        return task;
    }

    public static ListenableFuture catching(ListenableFuture input, Class exceptionType, Function fallback, Executor executor)
    {
        return AbstractCatchingFuture.create(input, exceptionType, fallback, executor);
    }

    public static ListenableFuture catchingAsync(ListenableFuture input, Class exceptionType, AsyncFunction fallback, Executor executor)
    {
        return AbstractCatchingFuture.create(input, exceptionType, fallback, executor);
    }

    public static ListenableFuture withTimeout(ListenableFuture delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor)
    {
        if(delegate.isDone())
            return delegate;
        else
            return TimeoutFuture.create(delegate, time, unit, scheduledExecutor);
    }

    public static ListenableFuture transformAsync(ListenableFuture input, AsyncFunction function, Executor executor)
    {
        return AbstractTransformFuture.create(input, function, executor);
    }

    public static ListenableFuture transform(ListenableFuture input, Function function, Executor executor)
    {
        return AbstractTransformFuture.create(input, function, executor);
    }

    public static Future lazyTransform(Future input, Function function)
    {
        Preconditions.checkNotNull(input);
        Preconditions.checkNotNull(function);
        return new Future(input, function) {

            public boolean cancel(boolean mayInterruptIfRunning)
            {
                return input.cancel(mayInterruptIfRunning);
            }

            public boolean isCancelled()
            {
                return input.isCancelled();
            }

            public boolean isDone()
            {
                return input.isDone();
            }

            public Object get()
                throws InterruptedException, ExecutionException
            {
                return applyTransformation(input.get());
            }

            public Object get(long timeout, TimeUnit unit)
                throws InterruptedException, ExecutionException, TimeoutException
            {
                return applyTransformation(input.get(timeout, unit));
            }

            private Object applyTransformation(Object input)
                throws ExecutionException
            {
                try
                {
                    return function.apply(input);
                }
                catch(Throwable t)
                {
                    throw new ExecutionException(t);
                }
            }

            final Future val$input;
            final Function val$function;

            
            {
                input = future;
                function = function1;
                super();
            }
        }
;
    }

    public static transient ListenableFuture allAsList(ListenableFuture futures[])
    {
        return new CollectionFuture.ListFuture(ImmutableList.copyOf(futures), true);
    }

    public static ListenableFuture allAsList(Iterable futures)
    {
        return new CollectionFuture.ListFuture(ImmutableList.copyOf(futures), true);
    }

    public static transient FutureCombiner whenAllComplete(ListenableFuture futures[])
    {
        return new FutureCombiner(false, ImmutableList.copyOf(futures));
    }

    public static FutureCombiner whenAllComplete(Iterable futures)
    {
        return new FutureCombiner(false, ImmutableList.copyOf(futures));
    }

    public static transient FutureCombiner whenAllSucceed(ListenableFuture futures[])
    {
        return new FutureCombiner(true, ImmutableList.copyOf(futures));
    }

    public static FutureCombiner whenAllSucceed(Iterable futures)
    {
        return new FutureCombiner(true, ImmutableList.copyOf(futures));
    }

    public static ListenableFuture nonCancellationPropagating(ListenableFuture future)
    {
        if(future.isDone())
        {
            return future;
        } else
        {
            NonCancellationPropagatingFuture output = new NonCancellationPropagatingFuture(future);
            future.addListener(output, MoreExecutors.directExecutor());
            return output;
        }
    }

    public static transient ListenableFuture successfulAsList(ListenableFuture futures[])
    {
        return new CollectionFuture.ListFuture(ImmutableList.copyOf(futures), false);
    }

    public static ListenableFuture successfulAsList(Iterable futures)
    {
        return new CollectionFuture.ListFuture(ImmutableList.copyOf(futures), false);
    }

    public static ImmutableList inCompletionOrder(Iterable futures)
    {
        Collection collection;
        if(futures instanceof Collection)
            collection = (Collection)futures;
        else
            collection = ImmutableList.copyOf(futures);
        ListenableFuture copy[] = (ListenableFuture[])(ListenableFuture[])collection.toArray(new ListenableFuture[collection.size()]);
        InCompletionOrderState state = new InCompletionOrderState(copy);
        com.google.common.collect.ImmutableList.Builder delegatesBuilder = ImmutableList.builder();
        for(int i = 0; i < copy.length; i++)
            delegatesBuilder.add(new InCompletionOrderFuture(state));

        ImmutableList delegates = delegatesBuilder.build();
        for(int i = 0; i < copy.length; i++)
        {
            int localI = i;
            copy[i].addListener(new Runnable(state, delegates, localI) {

                public void run()
                {
                    state.recordInputCompletion(delegates, localI);
                }

                final InCompletionOrderState val$state;
                final ImmutableList val$delegates;
                final int val$localI;

            
            {
                state = incompletionorderstate;
                delegates = immutablelist;
                localI = i;
                super();
            }
            }
, MoreExecutors.directExecutor());
        }

        ImmutableList delegatesCast = delegates;
        return delegatesCast;
    }

    public static void addCallback(ListenableFuture future, FutureCallback callback, Executor executor)
    {
        Preconditions.checkNotNull(callback);
        future.addListener(new CallbackListener(future, callback), executor);
    }

    public static Object getDone(Future future)
        throws ExecutionException
    {
        Preconditions.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return Uninterruptibles.getUninterruptibly(future);
    }

    public static Object getChecked(Future future, Class exceptionClass)
        throws Exception
    {
        return FuturesGetChecked.getChecked(future, exceptionClass);
    }

    public static Object getChecked(Future future, Class exceptionClass, long timeout, TimeUnit unit)
        throws Exception
    {
        return FuturesGetChecked.getChecked(future, exceptionClass, timeout, unit);
    }

    public static Object getUnchecked(Future future)
    {
        Preconditions.checkNotNull(future);
        try
        {
            return Uninterruptibles.getUninterruptibly(future);
        }
        catch(ExecutionException e)
        {
            wrapAndThrowUnchecked(e.getCause());
        }
        throw new AssertionError();
    }

    private static void wrapAndThrowUnchecked(Throwable cause)
    {
        if(cause instanceof Error)
            throw new ExecutionError((Error)cause);
        else
            throw new UncheckedExecutionException(cause);
    }
}
