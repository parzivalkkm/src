// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractService.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            Monitor, ListenerCallQueue, Service

public abstract class AbstractService
    implements Service
{
    private static final class StateSnapshot
    {

        Service.State externalState()
        {
            if(shutdownWhenStartupFinishes && state == Service.State.STARTING)
                return Service.State.STOPPING;
            else
                return state;
        }

        Throwable failureCause()
        {
            Preconditions.checkState(state == Service.State.FAILED, "failureCause() is only valid if the service has failed, service is %s", state);
            return failure;
        }

        final Service.State state;
        final boolean shutdownWhenStartupFinishes;
        final Throwable failure;

        StateSnapshot(Service.State internalState)
        {
            this(internalState, false, null);
        }

        StateSnapshot(Service.State internalState, boolean shutdownWhenStartupFinishes, Throwable failure)
        {
            Preconditions.checkArgument(!shutdownWhenStartupFinishes || internalState == Service.State.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", internalState);
            Preconditions.checkArgument(!((failure != null) ^ (internalState == Service.State.FAILED)), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", internalState, failure);
            state = internalState;
            this.shutdownWhenStartupFinishes = shutdownWhenStartupFinishes;
            this.failure = failure;
        }
    }

    private final class IsStoppedGuard extends Monitor.Guard
    {

        public boolean isSatisfied()
        {
            return state().isTerminal();
        }

        final AbstractService this$0;

        IsStoppedGuard()
        {
            this$0 = AbstractService.this;
            super(monitor);
        }
    }

    private final class HasReachedRunningGuard extends Monitor.Guard
    {

        public boolean isSatisfied()
        {
            return state().compareTo(Service.State.RUNNING) >= 0;
        }

        final AbstractService this$0;

        HasReachedRunningGuard()
        {
            this$0 = AbstractService.this;
            super(monitor);
        }
    }

    private final class IsStoppableGuard extends Monitor.Guard
    {

        public boolean isSatisfied()
        {
            return state().compareTo(Service.State.RUNNING) <= 0;
        }

        final AbstractService this$0;

        IsStoppableGuard()
        {
            this$0 = AbstractService.this;
            super(monitor);
        }
    }

    private final class IsStartableGuard extends Monitor.Guard
    {

        public boolean isSatisfied()
        {
            return state() == Service.State.NEW;
        }

        final AbstractService this$0;

        IsStartableGuard()
        {
            this$0 = AbstractService.this;
            super(monitor);
        }
    }


    private static ListenerCallQueue.Event terminatedEvent(Service.State from)
    {
        return new ListenerCallQueue.Event(from) {

            public void call(Service.Listener listener)
            {
                listener.terminated(from);
            }

            public String toString()
            {
                return (new StringBuilder()).append("terminated({from = ").append(from).append("})").toString();
            }

            public volatile void call(Object obj)
            {
                call((Service.Listener)obj);
            }

            final Service.State val$from;

            
            {
                from = state1;
                super();
            }
        }
;
    }

    private static ListenerCallQueue.Event stoppingEvent(Service.State from)
    {
        return new ListenerCallQueue.Event(from) {

            public void call(Service.Listener listener)
            {
                listener.stopping(from);
            }

            public String toString()
            {
                return (new StringBuilder()).append("stopping({from = ").append(from).append("})").toString();
            }

            public volatile void call(Object obj)
            {
                call((Service.Listener)obj);
            }

            final Service.State val$from;

            
            {
                from = state1;
                super();
            }
        }
;
    }

    protected AbstractService()
    {
        snapshot = new StateSnapshot(Service.State.NEW);
    }

    protected abstract void doStart();

    protected abstract void doStop();

    protected void doCancelStart()
    {
    }

    public final Service startAsync()
    {
        if(!monitor.enterIf(isStartable))
            break MISSING_BLOCK_LABEL_87;
        snapshot = new StateSnapshot(Service.State.STARTING);
        enqueueStartingEvent();
        doStart();
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_119;
        Throwable startupFailure;
        startupFailure;
        notifyFailed(startupFailure);
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_119;
        Exception exception;
        exception;
        monitor.leave();
        dispatchListenerEvents();
        throw exception;
        throw new IllegalStateException((new StringBuilder()).append("Service ").append(this).append(" has already been started").toString());
        return this;
    }

    public final Service stopAsync()
    {
        if(!monitor.enterIf(isStoppable))
            break MISSING_BLOCK_LABEL_221;
        Service.State previous = state();
        static class _cls6
        {

            static final int $SwitchMap$com$google$common$util$concurrent$Service$State[];

            static 
            {
                $SwitchMap$com$google$common$util$concurrent$Service$State = new int[Service.State.values().length];
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.NEW.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.STARTING.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.RUNNING.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.STOPPING.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.TERMINATED.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$common$util$concurrent$Service$State[Service.State.FAILED.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls6..SwitchMap.com.google.common.util.concurrent.Service.State[previous.ordinal()])
        {
        case 1: // '\001'
            snapshot = new StateSnapshot(Service.State.TERMINATED);
            enqueueTerminatedEvent(Service.State.NEW);
            break;

        case 2: // '\002'
            snapshot = new StateSnapshot(Service.State.STARTING, true, null);
            enqueueStoppingEvent(Service.State.STARTING);
            doCancelStart();
            break;

        case 3: // '\003'
            snapshot = new StateSnapshot(Service.State.STOPPING);
            enqueueStoppingEvent(Service.State.RUNNING);
            doStop();
            break;

        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
            throw new AssertionError((new StringBuilder()).append("isStoppable is incorrectly implemented, saw: ").append(previous).toString());
        }
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_221;
        Throwable shutdownFailure;
        shutdownFailure;
        notifyFailed(shutdownFailure);
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_221;
        Exception exception;
        exception;
        monitor.leave();
        dispatchListenerEvents();
        throw exception;
        return this;
    }

    public final void awaitRunning()
    {
        monitor.enterWhenUninterruptibly(hasReachedRunning);
        checkCurrentState(Service.State.RUNNING);
        monitor.leave();
        break MISSING_BLOCK_LABEL_38;
        Exception exception;
        exception;
        monitor.leave();
        throw exception;
    }

    public final void awaitRunning(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        if(!monitor.enterWhenUninterruptibly(hasReachedRunning, timeout, unit))
            break MISSING_BLOCK_LABEL_48;
        checkCurrentState(Service.State.RUNNING);
        monitor.leave();
        break MISSING_BLOCK_LABEL_80;
        Exception exception;
        exception;
        monitor.leave();
        throw exception;
        throw new TimeoutException((new StringBuilder()).append("Timed out waiting for ").append(this).append(" to reach the RUNNING state.").toString());
    }

    public final void awaitTerminated()
    {
        monitor.enterWhenUninterruptibly(isStopped);
        checkCurrentState(Service.State.TERMINATED);
        monitor.leave();
        break MISSING_BLOCK_LABEL_38;
        Exception exception;
        exception;
        monitor.leave();
        throw exception;
    }

    public final void awaitTerminated(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        if(!monitor.enterWhenUninterruptibly(isStopped, timeout, unit))
            break MISSING_BLOCK_LABEL_48;
        checkCurrentState(Service.State.TERMINATED);
        monitor.leave();
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        monitor.leave();
        throw exception;
        throw new TimeoutException((new StringBuilder()).append("Timed out waiting for ").append(this).append(" to reach a terminal state. Current state: ").append(state()).toString());
    }

    private void checkCurrentState(Service.State expected)
    {
        Service.State actual = state();
        if(actual != expected)
        {
            if(actual == Service.State.FAILED)
                throw new IllegalStateException((new StringBuilder()).append("Expected the service ").append(this).append(" to be ").append(expected).append(", but the service has FAILED").toString(), failureCause());
            else
                throw new IllegalStateException((new StringBuilder()).append("Expected the service ").append(this).append(" to be ").append(expected).append(", but was ").append(actual).toString());
        } else
        {
            return;
        }
    }

    protected final void notifyStarted()
    {
        monitor.enter();
        if(snapshot.state != Service.State.STARTING)
        {
            IllegalStateException failure = new IllegalStateException((new StringBuilder()).append("Cannot notifyStarted() when the service is ").append(snapshot.state).toString());
            notifyFailed(failure);
            throw failure;
        }
        if(snapshot.shutdownWhenStartupFinishes)
        {
            snapshot = new StateSnapshot(Service.State.STOPPING);
            doStop();
        } else
        {
            snapshot = new StateSnapshot(Service.State.RUNNING);
            enqueueRunningEvent();
        }
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_137;
        Exception exception;
        exception;
        monitor.leave();
        dispatchListenerEvents();
        throw exception;
    }

    protected final void notifyStopped()
    {
        monitor.enter();
        Service.State previous = state();
        switch(_cls6..SwitchMap.com.google.common.util.concurrent.Service.State[previous.ordinal()])
        {
        case 1: // '\001'
        case 5: // '\005'
        case 6: // '\006'
            throw new IllegalStateException((new StringBuilder()).append("Cannot notifyStopped() when the service is ").append(previous).toString());

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            snapshot = new StateSnapshot(Service.State.TERMINATED);
            enqueueTerminatedEvent(previous);
            break;
        }
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_134;
        Exception exception;
        exception;
        monitor.leave();
        dispatchListenerEvents();
        throw exception;
    }

    protected final void notifyFailed(Throwable cause)
    {
        Preconditions.checkNotNull(cause);
        monitor.enter();
        Service.State previous = state();
        switch(_cls6..SwitchMap.com.google.common.util.concurrent.Service.State[previous.ordinal()])
        {
        case 1: // '\001'
        case 5: // '\005'
            throw new IllegalStateException((new StringBuilder()).append("Failed while in state:").append(previous).toString(), cause);

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            snapshot = new StateSnapshot(Service.State.FAILED, false, cause);
            enqueueFailedEvent(previous, cause);
            break;
        }
        monitor.leave();
        dispatchListenerEvents();
        break MISSING_BLOCK_LABEL_145;
        Exception exception;
        exception;
        monitor.leave();
        dispatchListenerEvents();
        throw exception;
    }

    public final boolean isRunning()
    {
        return state() == Service.State.RUNNING;
    }

    public final Service.State state()
    {
        return snapshot.externalState();
    }

    public final Throwable failureCause()
    {
        return snapshot.failureCause();
    }

    public final void addListener(Service.Listener listener, Executor executor)
    {
        listeners.addListener(listener, executor);
    }

    public String toString()
    {
        return (new StringBuilder()).append(getClass().getSimpleName()).append(" [").append(state()).append("]").toString();
    }

    private void dispatchListenerEvents()
    {
        if(!monitor.isOccupiedByCurrentThread())
            listeners.dispatch();
    }

    private void enqueueStartingEvent()
    {
        listeners.enqueue(STARTING_EVENT);
    }

    private void enqueueRunningEvent()
    {
        listeners.enqueue(RUNNING_EVENT);
    }

    private void enqueueStoppingEvent(Service.State from)
    {
        if(from == Service.State.STARTING)
            listeners.enqueue(STOPPING_FROM_STARTING_EVENT);
        else
        if(from == Service.State.RUNNING)
            listeners.enqueue(STOPPING_FROM_RUNNING_EVENT);
        else
            throw new AssertionError();
    }

    private void enqueueTerminatedEvent(Service.State from)
    {
        switch(_cls6..SwitchMap.com.google.common.util.concurrent.Service.State[from.ordinal()])
        {
        case 1: // '\001'
            listeners.enqueue(TERMINATED_FROM_NEW_EVENT);
            break;

        case 2: // '\002'
            listeners.enqueue(TERMINATED_FROM_STARTING_EVENT);
            break;

        case 3: // '\003'
            listeners.enqueue(TERMINATED_FROM_RUNNING_EVENT);
            break;

        case 4: // '\004'
            listeners.enqueue(TERMINATED_FROM_STOPPING_EVENT);
            break;

        case 5: // '\005'
        case 6: // '\006'
            throw new AssertionError();
        }
    }

    private void enqueueFailedEvent(final Service.State from, final Throwable cause)
    {
        listeners.enqueue(new ListenerCallQueue.Event() {

            public void call(Service.Listener listener)
            {
                listener.failed(from, cause);
            }

            public String toString()
            {
                return (new StringBuilder()).append("failed({from = ").append(from).append(", cause = ").append(cause).append("})").toString();
            }

            public volatile void call(Object obj)
            {
                call((Service.Listener)obj);
            }

            final Service.State val$from;
            final Throwable val$cause;
            final AbstractService this$0;

            
            {
                this.this$0 = AbstractService.this;
                from = state1;
                cause = throwable;
                super();
            }
        }
);
    }

    private static final ListenerCallQueue.Event STARTING_EVENT = new ListenerCallQueue.Event() {

        public void call(Service.Listener listener)
        {
            listener.starting();
        }

        public String toString()
        {
            return "starting()";
        }

        public volatile void call(Object obj)
        {
            call((Service.Listener)obj);
        }

    }
;
    private static final ListenerCallQueue.Event RUNNING_EVENT = new ListenerCallQueue.Event() {

        public void call(Service.Listener listener)
        {
            listener.running();
        }

        public String toString()
        {
            return "running()";
        }

        public volatile void call(Object obj)
        {
            call((Service.Listener)obj);
        }

    }
;
    private static final ListenerCallQueue.Event STOPPING_FROM_STARTING_EVENT;
    private static final ListenerCallQueue.Event STOPPING_FROM_RUNNING_EVENT;
    private static final ListenerCallQueue.Event TERMINATED_FROM_NEW_EVENT;
    private static final ListenerCallQueue.Event TERMINATED_FROM_STARTING_EVENT;
    private static final ListenerCallQueue.Event TERMINATED_FROM_RUNNING_EVENT;
    private static final ListenerCallQueue.Event TERMINATED_FROM_STOPPING_EVENT;
    private final Monitor monitor = new Monitor();
    private final Monitor.Guard isStartable = new IsStartableGuard();
    private final Monitor.Guard isStoppable = new IsStoppableGuard();
    private final Monitor.Guard hasReachedRunning = new HasReachedRunningGuard();
    private final Monitor.Guard isStopped = new IsStoppedGuard();
    private final ListenerCallQueue listeners = new ListenerCallQueue();
    private volatile StateSnapshot snapshot;

    static 
    {
        STOPPING_FROM_STARTING_EVENT = stoppingEvent(Service.State.STARTING);
        STOPPING_FROM_RUNNING_EVENT = stoppingEvent(Service.State.RUNNING);
        TERMINATED_FROM_NEW_EVENT = terminatedEvent(Service.State.NEW);
        TERMINATED_FROM_STARTING_EVENT = terminatedEvent(Service.State.STARTING);
        TERMINATED_FROM_RUNNING_EVENT = terminatedEvent(Service.State.RUNNING);
        TERMINATED_FROM_STOPPING_EVENT = terminatedEvent(Service.State.STOPPING);
    }

}
