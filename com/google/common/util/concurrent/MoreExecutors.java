// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MoreExecutors.java

package com.google.common.util.concurrent;

import com.google.common.base.*;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ThreadFactoryBuilder, SequentialExecutor, ListeningExecutorService, ListeningScheduledExecutorService, 
//            DirectExecutor, ListenableFuture, AbstractFuture, TrustedListenableFutureTask, 
//            ListenableScheduledFuture, AbstractListeningExecutorService, ForwardingListenableFuture, WrappingScheduledExecutorService, 
//            Callables, WrappingExecutorService

public final class MoreExecutors
{
    private static final class ScheduledListeningDecorator extends ListeningDecorator
        implements ListeningScheduledExecutorService
    {
        private static final class NeverSuccessfulListenableFutureTask extends AbstractFuture.TrustedFuture
            implements Runnable
        {

            public void run()
            {
                try
                {
                    _flddelegate.run();
                }
                catch(Throwable t)
                {
                    setException(t);
                    throw Throwables.propagate(t);
                }
            }

            private final Runnable _flddelegate;

            public NeverSuccessfulListenableFutureTask(Runnable delegate)
            {
                _flddelegate = (Runnable)Preconditions.checkNotNull(delegate);
            }
        }

        private static final class ListenableScheduledTask extends ForwardingListenableFuture.SimpleForwardingListenableFuture
            implements ListenableScheduledFuture
        {

            public boolean cancel(boolean mayInterruptIfRunning)
            {
                boolean cancelled = super.cancel(mayInterruptIfRunning);
                if(cancelled)
                    scheduledDelegate.cancel(mayInterruptIfRunning);
                return cancelled;
            }

            public long getDelay(TimeUnit unit)
            {
                return scheduledDelegate.getDelay(unit);
            }

            public int compareTo(Delayed other)
            {
                return scheduledDelegate.compareTo(other);
            }

            public volatile int compareTo(Object obj)
            {
                return compareTo((Delayed)obj);
            }

            private final ScheduledFuture scheduledDelegate;

            public ListenableScheduledTask(ListenableFuture listenableDelegate, ScheduledFuture scheduledDelegate)
            {
                super(listenableDelegate);
                this.scheduledDelegate = scheduledDelegate;
            }
        }


        public ListenableScheduledFuture schedule(Runnable command, long delay, TimeUnit unit)
        {
            TrustedListenableFutureTask task = TrustedListenableFutureTask.create(command, null);
            ScheduledFuture scheduled = _flddelegate.schedule(task, delay, unit);
            return new ListenableScheduledTask(task, scheduled);
        }

        public ListenableScheduledFuture schedule(Callable callable, long delay, TimeUnit unit)
        {
            TrustedListenableFutureTask task = TrustedListenableFutureTask.create(callable);
            ScheduledFuture scheduled = _flddelegate.schedule(task, delay, unit);
            return new ListenableScheduledTask(task, scheduled);
        }

        public ListenableScheduledFuture scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit)
        {
            NeverSuccessfulListenableFutureTask task = new NeverSuccessfulListenableFutureTask(command);
            ScheduledFuture scheduled = _flddelegate.scheduleAtFixedRate(task, initialDelay, period, unit);
            return new ListenableScheduledTask(task, scheduled);
        }

        public ListenableScheduledFuture scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit)
        {
            NeverSuccessfulListenableFutureTask task = new NeverSuccessfulListenableFutureTask(command);
            ScheduledFuture scheduled = _flddelegate.scheduleWithFixedDelay(task, initialDelay, delay, unit);
            return new ListenableScheduledTask(task, scheduled);
        }

        public volatile ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long l, long l1, TimeUnit timeunit)
        {
            return scheduleWithFixedDelay(runnable, l, l1, timeunit);
        }

        public volatile ScheduledFuture scheduleAtFixedRate(Runnable runnable, long l, long l1, TimeUnit timeunit)
        {
            return scheduleAtFixedRate(runnable, l, l1, timeunit);
        }

        public volatile ScheduledFuture schedule(Callable callable, long l, TimeUnit timeunit)
        {
            return schedule(callable, l, timeunit);
        }

        public volatile ScheduledFuture schedule(Runnable runnable, long l, TimeUnit timeunit)
        {
            return schedule(runnable, l, timeunit);
        }

        final ScheduledExecutorService _flddelegate;

        ScheduledListeningDecorator(ScheduledExecutorService delegate)
        {
            super(delegate);
            _flddelegate = (ScheduledExecutorService)Preconditions.checkNotNull(delegate);
        }
    }

    private static class ListeningDecorator extends AbstractListeningExecutorService
    {

        public final boolean awaitTermination(long timeout, TimeUnit unit)
            throws InterruptedException
        {
            return _flddelegate.awaitTermination(timeout, unit);
        }

        public final boolean isShutdown()
        {
            return _flddelegate.isShutdown();
        }

        public final boolean isTerminated()
        {
            return _flddelegate.isTerminated();
        }

        public final void shutdown()
        {
            _flddelegate.shutdown();
        }

        public final List shutdownNow()
        {
            return _flddelegate.shutdownNow();
        }

        public final void execute(Runnable command)
        {
            _flddelegate.execute(command);
        }

        private final ExecutorService _flddelegate;

        ListeningDecorator(ExecutorService delegate)
        {
            _flddelegate = (ExecutorService)Preconditions.checkNotNull(delegate);
        }
    }

    private static final class DirectExecutorService extends AbstractListeningExecutorService
    {

        public void execute(Runnable command)
        {
            startTask();
            command.run();
            endTask();
            break MISSING_BLOCK_LABEL_24;
            Exception exception;
            exception;
            endTask();
            throw exception;
        }

        public boolean isShutdown()
        {
            Object obj = lock;
            JVM INSTR monitorenter ;
            return shutdown;
            Exception exception;
            exception;
            throw exception;
        }

        public void shutdown()
        {
            synchronized(lock)
            {
                shutdown = true;
                if(runningTasks == 0)
                    lock.notifyAll();
            }
        }

        public List shutdownNow()
        {
            shutdown();
            return Collections.emptyList();
        }

        public boolean isTerminated()
        {
            Object obj = lock;
            JVM INSTR monitorenter ;
            return shutdown && runningTasks == 0;
            Exception exception;
            exception;
            throw exception;
        }

        public boolean awaitTermination(long timeout, TimeUnit unit)
            throws InterruptedException
        {
            long nanos = unit.toNanos(timeout);
            Object obj = lock;
            JVM INSTR monitorenter ;
_L4:
            if(shutdown && runningTasks == 0)
                return true;
            if(nanos > 0L) goto _L2; else goto _L1
_L1:
            false;
            obj;
            JVM INSTR monitorexit ;
            return;
_L2:
            long now = System.nanoTime();
            TimeUnit.NANOSECONDS.timedWait(lock, nanos);
            nanos -= System.nanoTime() - now;
            if(true) goto _L4; else goto _L3
_L3:
            Exception exception;
            exception;
            throw exception;
        }

        private void startTask()
        {
            synchronized(lock)
            {
                if(shutdown)
                    throw new RejectedExecutionException("Executor already shutdown");
                runningTasks++;
            }
        }

        private void endTask()
        {
            synchronized(lock)
            {
                int numRunning = --runningTasks;
                if(numRunning == 0)
                    lock.notifyAll();
            }
        }

        private final Object lock;
        private int runningTasks;
        private boolean shutdown;

        private DirectExecutorService()
        {
            lock = new Object();
            runningTasks = 0;
            shutdown = false;
        }

    }

    static class Application
    {

        final ExecutorService getExitingExecutorService(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit)
        {
            MoreExecutors.useDaemonThreadFactory(executor);
            ExecutorService service = Executors.unconfigurableExecutorService(executor);
            addDelayedShutdownHook(executor, terminationTimeout, timeUnit);
            return service;
        }

        final ExecutorService getExitingExecutorService(ThreadPoolExecutor executor)
        {
            return getExitingExecutorService(executor, 120L, TimeUnit.SECONDS);
        }

        final ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit)
        {
            MoreExecutors.useDaemonThreadFactory(executor);
            ScheduledExecutorService service = Executors.unconfigurableScheduledExecutorService(executor);
            addDelayedShutdownHook(executor, terminationTimeout, timeUnit);
            return service;
        }

        final ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor)
        {
            return getExitingScheduledExecutorService(executor, 120L, TimeUnit.SECONDS);
        }

        final void addDelayedShutdownHook(final ExecutorService service, final long terminationTimeout, final TimeUnit timeUnit)
        {
            Preconditions.checkNotNull(service);
            Preconditions.checkNotNull(timeUnit);
            addShutdownHook(MoreExecutors.newThread((new StringBuilder()).append("DelayedShutdownHook-for-").append(service).toString(), new Runnable() {

                public void run()
                {
                    try
                    {
                        service.shutdown();
                        service.awaitTermination(terminationTimeout, timeUnit);
                    }
                    catch(InterruptedException interruptedexception) { }
                }

                final ExecutorService val$service;
                final long val$terminationTimeout;
                final TimeUnit val$timeUnit;
                final Application this$0;

                
                {
                    this.this$0 = Application.this;
                    service = executorservice;
                    terminationTimeout = l;
                    timeUnit = timeunit;
                    super();
                }
            }
));
        }

        void addShutdownHook(Thread hook)
        {
            Runtime.getRuntime().addShutdownHook(hook);
        }

        Application()
        {
        }
    }


    private MoreExecutors()
    {
    }

    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit)
    {
        return (new Application()).getExitingExecutorService(executor, terminationTimeout, timeUnit);
    }

    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor executor)
    {
        return (new Application()).getExitingExecutorService(executor);
    }

    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor, long terminationTimeout, TimeUnit timeUnit)
    {
        return (new Application()).getExitingScheduledExecutorService(executor, terminationTimeout, timeUnit);
    }

    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor executor)
    {
        return (new Application()).getExitingScheduledExecutorService(executor);
    }

    public static void addDelayedShutdownHook(ExecutorService service, long terminationTimeout, TimeUnit timeUnit)
    {
        (new Application()).addDelayedShutdownHook(service, terminationTimeout, timeUnit);
    }

    private static void useDaemonThreadFactory(ThreadPoolExecutor executor)
    {
        executor.setThreadFactory((new ThreadFactoryBuilder()).setDaemon(true).setThreadFactory(executor.getThreadFactory()).build());
    }

    public static ListeningExecutorService newDirectExecutorService()
    {
        return new DirectExecutorService();
    }

    public static Executor directExecutor()
    {
        return DirectExecutor.INSTANCE;
    }

    public static Executor newSequentialExecutor(Executor delegate)
    {
        return new SequentialExecutor(delegate);
    }

    public static ListeningExecutorService listeningDecorator(ExecutorService delegate)
    {
        return ((ListeningExecutorService) ((delegate instanceof ListeningExecutorService) ? (ListeningExecutorService)delegate : (delegate instanceof ScheduledExecutorService) ? new ScheduledListeningDecorator((ScheduledExecutorService)delegate) : new ListeningDecorator(delegate)));
    }

    public static ListeningScheduledExecutorService listeningDecorator(ScheduledExecutorService delegate)
    {
        return ((ListeningScheduledExecutorService) ((delegate instanceof ListeningScheduledExecutorService) ? (ListeningScheduledExecutorService)delegate : new ScheduledListeningDecorator(delegate)));
    }

    static Object invokeAnyImpl(ListeningExecutorService executorService, Collection tasks, boolean timed, long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        int ntasks;
        List futures;
        BlockingQueue futureQueue;
        long timeoutNanos;
        Preconditions.checkNotNull(executorService);
        Preconditions.checkNotNull(unit);
        ntasks = tasks.size();
        Preconditions.checkArgument(ntasks > 0);
        futures = Lists.newArrayListWithCapacity(ntasks);
        futureQueue = Queues.newLinkedBlockingQueue();
        timeoutNanos = unit.toNanos(timeout);
        ExecutionException ee;
        long lastTime;
        Iterator it;
        int active;
        ee = null;
        lastTime = timed ? System.nanoTime() : 0L;
        it = tasks.iterator();
        futures.add(submitAndAddQueueListener(executorService, (Callable)it.next(), futureQueue));
        ntasks--;
        active = 1;
_L1:
        Future f;
        do
        {
            f = (Future)futureQueue.poll();
            if(f == null)
                if(ntasks > 0)
                {
                    ntasks--;
                    futures.add(submitAndAddQueueListener(executorService, (Callable)it.next(), futureQueue));
                    active++;
                } else
                {
                    if(active == 0)
                        break MISSING_BLOCK_LABEL_325;
                    if(timed)
                    {
                        f = (Future)futureQueue.poll(timeoutNanos, TimeUnit.NANOSECONDS);
                        if(f == null)
                            throw new TimeoutException();
                        long now = System.nanoTime();
                        timeoutNanos -= now - lastTime;
                        lastTime = now;
                    } else
                    {
                        f = (Future)futureQueue.take();
                    }
                }
        } while(f == null);
        active--;
        Object obj = f.get();
        Future f;
        for(Iterator iterator = futures.iterator(); iterator.hasNext(); f.cancel(true))
            f = (Future)iterator.next();

        return obj;
        ExecutionException eex;
        eex;
        ee = eex;
          goto _L1
        RuntimeException rex;
        rex;
        ee = new ExecutionException(rex);
          goto _L1
        if(ee == null)
            ee = new ExecutionException(null);
        throw ee;
        Exception exception;
        exception;
        Future f;
        for(Iterator iterator1 = futures.iterator(); iterator1.hasNext(); f.cancel(true))
            f = (Future)iterator1.next();

        throw exception;
    }

    private static ListenableFuture submitAndAddQueueListener(ListeningExecutorService executorService, Callable task, BlockingQueue queue)
    {
        ListenableFuture future = executorService.submit(task);
        future.addListener(new Runnable(queue, future) {

            public void run()
            {
                queue.add(future);
            }

            final BlockingQueue val$queue;
            final ListenableFuture val$future;

            
            {
                queue = blockingqueue;
                future = listenablefuture;
                super();
            }
        }
, directExecutor());
        return future;
    }

    public static ThreadFactory platformThreadFactory()
    {
        if(!isAppEngine())
            return Executors.defaultThreadFactory();
        try
        {
            return (ThreadFactory)Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", new Class[0]).invoke(null, new Object[0]);
        }
        catch(ReflectiveOperationException e)
        {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        }
        catch(InvocationTargetException e)
        {
            throw Throwables.propagate(e.getCause());
        }
    }

    private static boolean isAppEngine()
    {
        if(System.getProperty("com.google.appengine.runtime.environment") == null)
            return false;
        try
        {
            return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", new Class[0]).invoke(null, new Object[0]) != null;
        }
        catch(ClassNotFoundException e)
        {
            return false;
        }
        catch(InvocationTargetException e)
        {
            return false;
        }
        catch(IllegalAccessException e)
        {
            return false;
        }
        catch(NoSuchMethodException e)
        {
            return false;
        }
    }

    static Thread newThread(String name, Runnable runnable)
    {
        Preconditions.checkNotNull(name);
        Preconditions.checkNotNull(runnable);
        Thread result = platformThreadFactory().newThread(runnable);
        try
        {
            result.setName(name);
        }
        catch(SecurityException securityexception) { }
        return result;
    }

    static Executor renamingDecorator(Executor executor, Supplier nameSupplier)
    {
        Preconditions.checkNotNull(executor);
        Preconditions.checkNotNull(nameSupplier);
        if(isAppEngine())
            return executor;
        else
            return new Executor(executor, nameSupplier) {

                public void execute(Runnable command)
                {
                    executor.execute(Callables.threadRenaming(command, nameSupplier));
                }

                final Executor val$executor;
                final Supplier val$nameSupplier;

            
            {
                executor = executor1;
                nameSupplier = supplier;
                super();
            }
            }
;
    }

    static ExecutorService renamingDecorator(ExecutorService service, Supplier nameSupplier)
    {
        Preconditions.checkNotNull(service);
        Preconditions.checkNotNull(nameSupplier);
        if(isAppEngine())
            return service;
        else
            return new WrappingExecutorService(service, nameSupplier) {

                protected Callable wrapTask(Callable callable)
                {
                    return Callables.threadRenaming(callable, nameSupplier);
                }

                protected Runnable wrapTask(Runnable command)
                {
                    return Callables.threadRenaming(command, nameSupplier);
                }

                final Supplier val$nameSupplier;

            
            {
                nameSupplier = supplier;
                super(delegate);
            }
            }
;
    }

    static ScheduledExecutorService renamingDecorator(ScheduledExecutorService service, Supplier nameSupplier)
    {
        Preconditions.checkNotNull(service);
        Preconditions.checkNotNull(nameSupplier);
        if(isAppEngine())
            return service;
        else
            return new WrappingScheduledExecutorService(service, nameSupplier) {

                protected Callable wrapTask(Callable callable)
                {
                    return Callables.threadRenaming(callable, nameSupplier);
                }

                protected Runnable wrapTask(Runnable command)
                {
                    return Callables.threadRenaming(command, nameSupplier);
                }

                final Supplier val$nameSupplier;

            
            {
                nameSupplier = supplier;
                super(delegate);
            }
            }
;
    }

    public static boolean shutdownAndAwaitTermination(ExecutorService service, long timeout, TimeUnit unit)
    {
        long halfTimeoutNanos = unit.toNanos(timeout) / 2L;
        service.shutdown();
        try
        {
            if(!service.awaitTermination(halfTimeoutNanos, TimeUnit.NANOSECONDS))
            {
                service.shutdownNow();
                service.awaitTermination(halfTimeoutNanos, TimeUnit.NANOSECONDS);
            }
        }
        catch(InterruptedException ie)
        {
            Thread.currentThread().interrupt();
            service.shutdownNow();
        }
        return service.isTerminated();
    }

    static Executor rejectionPropagatingExecutor(Executor delegate, AbstractFuture future)
    {
        Preconditions.checkNotNull(delegate);
        Preconditions.checkNotNull(future);
        if(delegate == directExecutor())
            return delegate;
        else
            return new Executor(delegate, future) {

                public void execute(final Runnable command)
                {
                    try
                    {
                        delegate.execute(new Runnable() {

                            public void run()
                            {
                                thrownFromDelegate = false;
                                command.run();
                            }

                            final Runnable val$command;
                            final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        command = runnable;
                        super();
                    }
                        }
);
                    }
                    catch(RejectedExecutionException e)
                    {
                        if(thrownFromDelegate)
                            future.setException(e);
                    }
                }

                boolean thrownFromDelegate;
                final Executor val$delegate;
                final AbstractFuture val$future;

            
            {
                delegate = executor;
                future = abstractfuture;
                super();
                thrownFromDelegate = true;
            }
            }
;
    }

}
