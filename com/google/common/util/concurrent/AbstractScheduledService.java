// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractScheduledService.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.util.concurrent:
//            Service, MoreExecutors, AbstractService, ForwardingFuture

public abstract class AbstractScheduledService
    implements Service
{
    public static abstract class CustomScheduler extends Scheduler
    {
        protected static final class Schedule
        {

            private final long delay;
            private final TimeUnit unit;



            public Schedule(long delay, TimeUnit unit)
            {
                this.delay = delay;
                this.unit = (TimeUnit)Preconditions.checkNotNull(unit);
            }
        }

        private class ReschedulableCallable extends ForwardingFuture
            implements Callable
        {

            public Void call()
                throws Exception
            {
                wrappedRunnable.run();
                reschedule();
                return null;
            }

            public void reschedule()
            {
                Schedule schedule;
                Throwable scheduleFailure;
                try
                {
                    schedule = getNextSchedule();
                }
                catch(Throwable t)
                {
                    service.notifyFailed(t);
                    return;
                }
                scheduleFailure = null;
                lock.lock();
                if(currentFuture == null || !currentFuture.isCancelled())
                    currentFuture = executor.schedule(this, schedule.delay, schedule.unit);
                lock.unlock();
                break MISSING_BLOCK_LABEL_106;
                Throwable e;
                e;
                scheduleFailure = e;
                lock.unlock();
                break MISSING_BLOCK_LABEL_106;
                Exception exception;
                exception;
                lock.unlock();
                throw exception;
                if(scheduleFailure != null)
                    service.notifyFailed(scheduleFailure);
                return;
            }

            public boolean cancel(boolean mayInterruptIfRunning)
            {
                lock.lock();
                boolean flag = currentFuture.cancel(mayInterruptIfRunning);
                lock.unlock();
                return flag;
                Exception exception;
                exception;
                lock.unlock();
                throw exception;
            }

            public boolean isCancelled()
            {
                lock.lock();
                boolean flag = currentFuture.isCancelled();
                lock.unlock();
                return flag;
                Exception exception;
                exception;
                lock.unlock();
                throw exception;
            }

            protected Future _mthdelegate()
            {
                throw new UnsupportedOperationException("Only cancel and isCancelled is supported by this future");
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            public volatile Object call()
                throws Exception
            {
                return call();
            }

            private final Runnable wrappedRunnable;
            private final ScheduledExecutorService executor;
            private final AbstractService service;
            private final ReentrantLock lock = new ReentrantLock();
            private Future currentFuture;
            final CustomScheduler this$0;

            ReschedulableCallable(AbstractService service, ScheduledExecutorService executor, Runnable runnable)
            {
                this$0 = CustomScheduler.this;
                super();
                wrappedRunnable = runnable;
                this.executor = executor;
                this.service = service;
            }
        }


        final Future schedule(AbstractService service, ScheduledExecutorService executor, Runnable runnable)
        {
            ReschedulableCallable task = new ReschedulableCallable(service, executor, runnable);
            task.reschedule();
            return task;
        }

        protected abstract Schedule getNextSchedule()
            throws Exception;

        public CustomScheduler()
        {
        }
    }

    private final class ServiceDelegate extends AbstractService
    {
        class Task
            implements Runnable
        {

            public void run()
            {
                lock.lock();
                if(runningTask.isCancelled())
                {
                    lock.unlock();
                    return;
                }
                runOneIteration();
                lock.unlock();
                break MISSING_BLOCK_LABEL_134;
                Throwable t;
                t;
                try
                {
                    shutDown();
                }
                catch(Exception ignored)
                {
                    AbstractScheduledService.logger.log(Level.WARNING, "Error while attempting to shut down the service after failure.", ignored);
                }
                notifyFailed(t);
                runningTask.cancel(false);
                lock.unlock();
                break MISSING_BLOCK_LABEL_134;
                Exception exception;
                exception;
                lock.unlock();
                throw exception;
            }

            final ServiceDelegate this$1;

            Task()
            {
                this.this$1 = ServiceDelegate.this;
                super();
            }
        }


        protected final void doStart()
        {
            executorService = MoreExecutors.renamingDecorator(executor(), new Supplier() {

                public String get()
                {
                    return (new StringBuilder()).append(serviceName()).append(" ").append(state()).toString();
                }

                public volatile Object get()
                {
                    return get();
                }

                final ServiceDelegate this$1;

                
                {
                    this.this$1 = ServiceDelegate.this;
                    super();
                }
            }
);
            executorService.execute(new Runnable() {

                public void run()
                {
                    lock.lock();
                    startUp();
                    runningTask = scheduler().schedule(_flddelegate, executorService, task);
                    notifyStarted();
                    lock.unlock();
                    break MISSING_BLOCK_LABEL_144;
                    Throwable t;
                    t;
                    notifyFailed(t);
                    if(runningTask != null)
                        runningTask.cancel(false);
                    lock.unlock();
                    break MISSING_BLOCK_LABEL_144;
                    Exception exception;
                    exception;
                    lock.unlock();
                    throw exception;
                }

                final ServiceDelegate this$1;

                
                {
                    this.this$1 = ServiceDelegate.this;
                    super();
                }
            }
);
        }

        protected final void doStop()
        {
            runningTask.cancel(false);
            executorService.execute(new Runnable() {

                public void run()
                {
                    lock.lock();
                    if(state() != Service.State.STOPPING)
                    {
                        lock.unlock();
                        return;
                    }
                    shutDown();
                    lock.unlock();
                    break MISSING_BLOCK_LABEL_70;
                    Throwable t;
                    t;
                    lock.unlock();
                    throw t;
                    notifyStopped();
                    break MISSING_BLOCK_LABEL_89;
                    t;
                    notifyFailed(t);
                }

                final ServiceDelegate this$1;

                
                {
                    this.this$1 = ServiceDelegate.this;
                    super();
                }
            }
);
        }

        public String toString()
        {
            return AbstractScheduledService.this.toString();
        }

        private volatile Future runningTask;
        private volatile ScheduledExecutorService executorService;
        private final ReentrantLock lock;
        private final Runnable task;
        final AbstractScheduledService this$0;






        private ServiceDelegate()
        {
            this$0 = AbstractScheduledService.this;
            super();
            lock = new ReentrantLock();
            task = new Task();
        }

    }

    public static abstract class Scheduler
    {

        public static Scheduler newFixedDelaySchedule(long initialDelay, long delay, TimeUnit unit)
        {
            Preconditions.checkNotNull(unit);
            Preconditions.checkArgument(delay > 0L, "delay must be > 0, found %s", delay);
            return new Scheduler(initialDelay, delay, unit) {

                public Future schedule(AbstractService service, ScheduledExecutorService executor, Runnable task)
                {
                    return executor.scheduleWithFixedDelay(task, initialDelay, delay, unit);
                }

                final long val$initialDelay;
                final long val$delay;
                final TimeUnit val$unit;

                
                {
                    initialDelay = l;
                    delay = l1;
                    unit = timeunit;
                    super(null);
                }
            }
;
        }

        public static Scheduler newFixedRateSchedule(long initialDelay, long period, TimeUnit unit)
        {
            Preconditions.checkNotNull(unit);
            Preconditions.checkArgument(period > 0L, "period must be > 0, found %s", period);
            return new Scheduler(initialDelay, period, unit) {

                public Future schedule(AbstractService service, ScheduledExecutorService executor, Runnable task)
                {
                    return executor.scheduleAtFixedRate(task, initialDelay, period, unit);
                }

                final long val$initialDelay;
                final long val$period;
                final TimeUnit val$unit;

                
                {
                    initialDelay = l;
                    period = l1;
                    unit = timeunit;
                    super(null);
                }
            }
;
        }

        abstract Future schedule(AbstractService abstractservice, ScheduledExecutorService scheduledexecutorservice, Runnable runnable);

        private Scheduler()
        {
        }

    }


    protected AbstractScheduledService()
    {
    }

    protected abstract void runOneIteration()
        throws Exception;

    protected void startUp()
        throws Exception
    {
    }

    protected void shutDown()
        throws Exception
    {
    }

    protected abstract Scheduler scheduler();

    protected ScheduledExecutorService executor()
    {
        class _cls1ThreadFactoryImpl
            implements ThreadFactory
        {

            public Thread newThread(Runnable runnable)
            {
                return MoreExecutors.newThread(serviceName(), runnable);
            }

            final AbstractScheduledService this$0;

            _cls1ThreadFactoryImpl()
            {
                this.this$0 = AbstractScheduledService.this;
                super();
            }
        }

        final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(new _cls1ThreadFactoryImpl());
        addListener(new Service.Listener() {

            public void terminated(Service.State from)
            {
                executor.shutdown();
            }

            public void failed(Service.State from, Throwable failure)
            {
                executor.shutdown();
            }

            final ScheduledExecutorService val$executor;
            final AbstractScheduledService this$0;

            
            {
                this.this$0 = AbstractScheduledService.this;
                executor = scheduledexecutorservice;
                super();
            }
        }
, MoreExecutors.directExecutor());
        return executor;
    }

    protected String serviceName()
    {
        return getClass().getSimpleName();
    }

    public String toString()
    {
        return (new StringBuilder()).append(serviceName()).append(" [").append(state()).append("]").toString();
    }

    public final boolean isRunning()
    {
        return _flddelegate.isRunning();
    }

    public final Service.State state()
    {
        return _flddelegate.state();
    }

    public final void addListener(Service.Listener listener, Executor executor)
    {
        _flddelegate.addListener(listener, executor);
    }

    public final Throwable failureCause()
    {
        return _flddelegate.failureCause();
    }

    public final Service startAsync()
    {
        _flddelegate.startAsync();
        return this;
    }

    public final Service stopAsync()
    {
        _flddelegate.stopAsync();
        return this;
    }

    public final void awaitRunning()
    {
        _flddelegate.awaitRunning();
    }

    public final void awaitRunning(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        _flddelegate.awaitRunning(timeout, unit);
    }

    public final void awaitTerminated()
    {
        _flddelegate.awaitTerminated();
    }

    public final void awaitTerminated(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        _flddelegate.awaitTerminated(timeout, unit);
    }

    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/AbstractScheduledService.getName());
    private final AbstractService _flddelegate = new ServiceDelegate();



}
