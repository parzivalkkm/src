// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServiceManager.java

package com.google.common.util.concurrent;

import com.google.common.base.*;
import com.google.common.collect.*;
import java.lang.ref.WeakReference;
import java.util.*;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.util.concurrent:
//            Service, MoreExecutors, ListenerCallQueue, AbstractService, 
//            Monitor

public final class ServiceManager
{
    private static final class EmptyServiceManagerWarning extends Throwable
    {

        private EmptyServiceManagerWarning()
        {
        }

    }

    private static final class NoOpService extends AbstractService
    {

        protected void doStart()
        {
            notifyStarted();
        }

        protected void doStop()
        {
            notifyStopped();
        }

        private NoOpService()
        {
        }

    }

    private static final class ServiceListener extends Service.Listener
    {

        public void starting()
        {
            ServiceManagerState state = (ServiceManagerState)this.state.get();
            if(state != null)
            {
                state.transitionService(service, Service.State.NEW, Service.State.STARTING);
                if(!(service instanceof NoOpService))
                    ServiceManager.logger.log(Level.FINE, "Starting {0}.", service);
            }
        }

        public void running()
        {
            ServiceManagerState state = (ServiceManagerState)this.state.get();
            if(state != null)
                state.transitionService(service, Service.State.STARTING, Service.State.RUNNING);
        }

        public void stopping(Service.State from)
        {
            ServiceManagerState state = (ServiceManagerState)this.state.get();
            if(state != null)
                state.transitionService(service, from, Service.State.STOPPING);
        }

        public void terminated(Service.State from)
        {
            ServiceManagerState state = (ServiceManagerState)this.state.get();
            if(state != null)
            {
                if(!(service instanceof NoOpService))
                    ServiceManager.logger.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[] {
                        service, from
                    });
                state.transitionService(service, from, Service.State.TERMINATED);
            }
        }

        public void failed(Service.State from, Throwable failure)
        {
            ServiceManagerState state = (ServiceManagerState)this.state.get();
            if(state != null)
            {
                boolean log = !(service instanceof NoOpService);
                if(log)
                    ServiceManager.logger.log(Level.SEVERE, (new StringBuilder()).append("Service ").append(service).append(" has failed in the ").append(from).append(" state.").toString(), failure);
                state.transitionService(service, from, Service.State.FAILED);
            }
        }

        final Service service;
        final WeakReference state;

        ServiceListener(Service service, WeakReference state)
        {
            this.service = service;
            this.state = state;
        }
    }

    private static final class ServiceManagerState
    {
        final class StoppedGuard extends Monitor.Guard
        {

            public boolean isSatisfied()
            {
                return states.count(Service.State.TERMINATED) + states.count(Service.State.FAILED) == numberOfServices;
            }

            final ServiceManagerState this$0;

            StoppedGuard()
            {
                this.this$0 = ServiceManagerState.this;
                super(monitor);
            }
        }

        final class AwaitHealthGuard extends Monitor.Guard
        {

            public boolean isSatisfied()
            {
                return states.count(Service.State.RUNNING) == numberOfServices || states.contains(Service.State.STOPPING) || states.contains(Service.State.TERMINATED) || states.contains(Service.State.FAILED);
            }

            final ServiceManagerState this$0;

            AwaitHealthGuard()
            {
                this.this$0 = ServiceManagerState.this;
                super(monitor);
            }
        }


        void tryStartTiming(Service service)
        {
            monitor.enter();
            Stopwatch stopwatch = (Stopwatch)startupTimers.get(service);
            if(stopwatch == null)
                startupTimers.put(service, Stopwatch.createStarted());
            monitor.leave();
            break MISSING_BLOCK_LABEL_59;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
        }

        void markReady()
        {
            monitor.enter();
            if(!transitioned)
            {
                ready = true;
            } else
            {
                List servicesInBadStates = Lists.newArrayList();
                com.google.common.collect.UnmodifiableIterator unmodifiableiterator = servicesByState().values().iterator();
                do
                {
                    if(!unmodifiableiterator.hasNext())
                        break;
                    Service service = (Service)unmodifiableiterator.next();
                    if(service.state() != Service.State.NEW)
                        servicesInBadStates.add(service);
                } while(true);
                throw new IllegalArgumentException((new StringBuilder()).append("Services started transitioning asynchronously before the ServiceManager was constructed: ").append(servicesInBadStates).toString());
            }
            monitor.leave();
            break MISSING_BLOCK_LABEL_128;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
        }

        void addListener(Listener listener, Executor executor)
        {
            listeners.addListener(listener, executor);
        }

        void awaitHealthy()
        {
            monitor.enterWhenUninterruptibly(awaitHealthGuard);
            checkHealthy();
            monitor.leave();
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
        }

        void awaitHealthy(long timeout, TimeUnit unit)
            throws TimeoutException
        {
            monitor.enter();
            if(!monitor.waitForUninterruptibly(awaitHealthGuard, timeout, unit))
                throw new TimeoutException((new StringBuilder()).append("Timeout waiting for the services to become healthy. The following services have not started: ").append(Multimaps.filterKeys(servicesByState, Predicates.in(ImmutableSet.of(Service.State.NEW, Service.State.STARTING)))).toString());
            checkHealthy();
            monitor.leave();
            break MISSING_BLOCK_LABEL_94;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
        }

        void awaitStopped()
        {
            monitor.enterWhenUninterruptibly(stoppedGuard);
            monitor.leave();
        }

        void awaitStopped(long timeout, TimeUnit unit)
            throws TimeoutException
        {
            monitor.enter();
            if(!monitor.waitForUninterruptibly(stoppedGuard, timeout, unit))
                throw new TimeoutException((new StringBuilder()).append("Timeout waiting for the services to stop. The following services have not stopped: ").append(Multimaps.filterKeys(servicesByState, Predicates.not(Predicates.in(EnumSet.of(Service.State.TERMINATED, Service.State.FAILED))))).toString());
            monitor.leave();
            break MISSING_BLOCK_LABEL_93;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
        }

        ImmutableMultimap servicesByState()
        {
            com.google.common.collect.ImmutableSetMultimap.Builder builder;
            builder = ImmutableSetMultimap.builder();
            monitor.enter();
            Iterator iterator = servicesByState.entries().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                if(!(entry.getValue() instanceof NoOpService))
                    builder.put(entry);
            } while(true);
            monitor.leave();
            break MISSING_BLOCK_LABEL_88;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
            return builder.build();
        }

        ImmutableMap startupTimes()
        {
            monitor.enter();
            List loadTimes;
            loadTimes = Lists.newArrayListWithCapacity(startupTimers.size());
            Iterator iterator = startupTimers.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                Service service = (Service)entry.getKey();
                Stopwatch stopWatch = (Stopwatch)entry.getValue();
                if(!stopWatch.isRunning() && !(service instanceof NoOpService))
                    loadTimes.add(Maps.immutableEntry(service, Long.valueOf(stopWatch.elapsed(TimeUnit.MILLISECONDS))));
            } while(true);
            monitor.leave();
            break MISSING_BLOCK_LABEL_140;
            Exception exception;
            exception;
            monitor.leave();
            throw exception;
            Collections.sort(loadTimes, Ordering.natural().onResultOf(new Function() {

                public Long apply(java.util.Map.Entry input)
                {
                    return (Long)input.getValue();
                }

                public volatile Object apply(Object obj)
                {
                    return apply((java.util.Map.Entry)obj);
                }

                final ServiceManagerState this$0;

                
                {
                    this.this$0 = ServiceManagerState.this;
                    super();
                }
            }
));
            return ImmutableMap.copyOf(loadTimes);
        }

        void transitionService(Service service, Service.State from, Service.State to)
        {
            Preconditions.checkNotNull(service);
            Preconditions.checkArgument(from != to);
            monitor.enter();
            transitioned = true;
            if(!ready)
            {
                monitor.leave();
                dispatchListenerEvents();
                return;
            }
            Preconditions.checkState(servicesByState.remove(from, service), "Service %s not at the expected location in the state map %s", service, from);
            Preconditions.checkState(servicesByState.put(to, service), "Service %s in the state map unexpectedly at %s", service, to);
            Stopwatch stopwatch = (Stopwatch)startupTimers.get(service);
            if(stopwatch == null)
            {
                stopwatch = Stopwatch.createStarted();
                startupTimers.put(service, stopwatch);
            }
            if(to.compareTo(Service.State.RUNNING) >= 0 && stopwatch.isRunning())
            {
                stopwatch.stop();
                if(!(service instanceof NoOpService))
                    ServiceManager.logger.log(Level.FINE, "Started {0} in {1}.", new Object[] {
                        service, stopwatch
                    });
            }
            if(to == Service.State.FAILED)
                enqueueFailedEvent(service);
            if(states.count(Service.State.RUNNING) == numberOfServices)
                enqueueHealthyEvent();
            else
            if(states.count(Service.State.TERMINATED) + states.count(Service.State.FAILED) == numberOfServices)
                enqueueStoppedEvent();
            monitor.leave();
            dispatchListenerEvents();
            break MISSING_BLOCK_LABEL_282;
            Exception exception;
            exception;
            monitor.leave();
            dispatchListenerEvents();
            throw exception;
        }

        void enqueueStoppedEvent()
        {
            listeners.enqueue(ServiceManager.STOPPED_EVENT);
        }

        void enqueueHealthyEvent()
        {
            listeners.enqueue(ServiceManager.HEALTHY_EVENT);
        }

        void enqueueFailedEvent(final Service service)
        {
            listeners.enqueue(new ListenerCallQueue.Event() {

                public void call(Listener listener)
                {
                    listener.failure(service);
                }

                public String toString()
                {
                    return (new StringBuilder()).append("failed({service=").append(service).append("})").toString();
                }

                public volatile void call(Object obj)
                {
                    call((Listener)obj);
                }

                final Service val$service;
                final ServiceManagerState this$0;

                
                {
                    this.this$0 = ServiceManagerState.this;
                    service = service1;
                    super();
                }
            }
);
        }

        void dispatchListenerEvents()
        {
            Preconditions.checkState(!monitor.isOccupiedByCurrentThread(), "It is incorrect to execute listeners with the monitor held.");
            listeners.dispatch();
        }

        void checkHealthy()
        {
            if(states.count(Service.State.RUNNING) != numberOfServices)
            {
                IllegalStateException exception = new IllegalStateException((new StringBuilder()).append("Expected to be healthy after starting. The following services are not running: ").append(Multimaps.filterKeys(servicesByState, Predicates.not(Predicates.equalTo(Service.State.RUNNING)))).toString());
                throw exception;
            } else
            {
                return;
            }
        }

        final Monitor monitor = new Monitor();
        final SetMultimap servicesByState = MultimapBuilder.enumKeys(com/google/common/util/concurrent/Service$State).linkedHashSetValues().build();
        final Multiset states;
        final Map startupTimers = Maps.newIdentityHashMap();
        boolean ready;
        boolean transitioned;
        final int numberOfServices;
        final Monitor.Guard awaitHealthGuard = new AwaitHealthGuard();
        final Monitor.Guard stoppedGuard = new StoppedGuard();
        final ListenerCallQueue listeners = new ListenerCallQueue();

        ServiceManagerState(ImmutableCollection services)
        {
            states = servicesByState.keys();
            numberOfServices = services.size();
            servicesByState.putAll(Service.State.NEW, services);
        }
    }

    public static abstract class Listener
    {

        public void healthy()
        {
        }

        public void stopped()
        {
        }

        public void failure(Service service1)
        {
        }

        public Listener()
        {
        }
    }


    public ServiceManager(Iterable services)
    {
        ImmutableList copy = ImmutableList.copyOf(services);
        if(copy.isEmpty())
        {
            logger.log(Level.WARNING, "ServiceManager configured with no services.  Is your application configured properly?", new EmptyServiceManagerWarning());
            copy = ImmutableList.of(new NoOpService());
        }
        state = new ServiceManagerState(copy);
        this.services = copy;
        WeakReference stateReference = new WeakReference(state);
        Service service;
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = copy.iterator(); unmodifiableiterator.hasNext(); Preconditions.checkArgument(service.state() == Service.State.NEW, "Can only manage NEW services, %s", service))
        {
            service = (Service)unmodifiableiterator.next();
            service.addListener(new ServiceListener(service, stateReference), MoreExecutors.directExecutor());
        }

        state.markReady();
    }

    public void addListener(Listener listener, Executor executor)
    {
        state.addListener(listener, executor);
    }

    public void addListener(Listener listener)
    {
        state.addListener(listener, MoreExecutors.directExecutor());
    }

    public ServiceManager startAsync()
    {
        Service service;
        Service.State state;
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = services.iterator(); unmodifiableiterator.hasNext(); Preconditions.checkState(state == Service.State.NEW, "Service %s is %s, cannot start it.", service, state))
        {
            service = (Service)unmodifiableiterator.next();
            state = service.state();
        }

        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator1 = services.iterator(); unmodifiableiterator1.hasNext();)
        {
            Service service = (Service)unmodifiableiterator1.next();
            try
            {
                this.state.tryStartTiming(service);
                service.startAsync();
            }
            catch(IllegalStateException e)
            {
                logger.log(Level.WARNING, (new StringBuilder()).append("Unable to start Service ").append(service).toString(), e);
            }
        }

        return this;
    }

    public void awaitHealthy()
    {
        state.awaitHealthy();
    }

    public void awaitHealthy(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        state.awaitHealthy(timeout, unit);
    }

    public ServiceManager stopAsync()
    {
        Service service;
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = services.iterator(); unmodifiableiterator.hasNext(); service.stopAsync())
            service = (Service)unmodifiableiterator.next();

        return this;
    }

    public void awaitStopped()
    {
        state.awaitStopped();
    }

    public void awaitStopped(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        state.awaitStopped(timeout, unit);
    }

    public boolean isHealthy()
    {
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = services.iterator(); unmodifiableiterator.hasNext();)
        {
            Service service = (Service)unmodifiableiterator.next();
            if(!service.isRunning())
                return false;
        }

        return true;
    }

    public ImmutableMultimap servicesByState()
    {
        return state.servicesByState();
    }

    public ImmutableMap startupTimes()
    {
        return state.startupTimes();
    }

    public String toString()
    {
        return MoreObjects.toStringHelper(com/google/common/util/concurrent/ServiceManager).add("services", Collections2.filter(services, Predicates.not(Predicates.instanceOf(com/google/common/util/concurrent/ServiceManager$NoOpService)))).toString();
    }

    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/ServiceManager.getName());
    private static final ListenerCallQueue.Event HEALTHY_EVENT = new ListenerCallQueue.Event() {

        public void call(Listener listener)
        {
            listener.healthy();
        }

        public String toString()
        {
            return "healthy()";
        }

        public volatile void call(Object obj)
        {
            call((Listener)obj);
        }

    }
;
    private static final ListenerCallQueue.Event STOPPED_EVENT = new ListenerCallQueue.Event() {

        public void call(Listener listener)
        {
            listener.stopped();
        }

        public String toString()
        {
            return "stopped()";
        }

        public volatile void call(Object obj)
        {
            call((Listener)obj);
        }

    }
;
    private final ServiceManagerState state;
    private final ImmutableList services;




}
