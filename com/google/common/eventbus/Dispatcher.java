// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dispatcher.java

package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

// Referenced classes of package com.google.common.eventbus:
//            Subscriber

abstract class Dispatcher
{
    private static final class ImmediateDispatcher extends Dispatcher
    {

        void dispatch(Object event, Iterator subscribers)
        {
            Preconditions.checkNotNull(event);
            for(; subscribers.hasNext(); ((Subscriber)subscribers.next()).dispatchEvent(event));
        }

        private static final ImmediateDispatcher INSTANCE = new ImmediateDispatcher();



        private ImmediateDispatcher()
        {
        }
    }

    private static final class LegacyAsyncDispatcher extends Dispatcher
    {
        private static final class EventWithSubscriber
        {

            private final Object event;
            private final Subscriber subscriber;



            private EventWithSubscriber(Object event, Subscriber subscriber)
            {
                this.event = event;
                this.subscriber = subscriber;
            }

        }


        void dispatch(Object event, Iterator subscribers)
        {
            Preconditions.checkNotNull(event);
            for(; subscribers.hasNext(); queue.add(new EventWithSubscriber(event, (Subscriber)subscribers.next())));
            EventWithSubscriber e;
            while((e = (EventWithSubscriber)queue.poll()) != null) 
                e.subscriber.dispatchEvent(e.event);
        }

        private final ConcurrentLinkedQueue queue;

        private LegacyAsyncDispatcher()
        {
            queue = Queues.newConcurrentLinkedQueue();
        }

    }

    private static final class PerThreadQueuedDispatcher extends Dispatcher
    {
        private static final class Event
        {

            private final Object event;
            private final Iterator subscribers;



            private Event(Object event, Iterator subscribers)
            {
                this.event = event;
                this.subscribers = subscribers;
            }

        }


        void dispatch(Object event, Iterator subscribers)
        {
            Queue queueForThread;
            Preconditions.checkNotNull(event);
            Preconditions.checkNotNull(subscribers);
            queueForThread = (Queue)queue.get();
            queueForThread.offer(new Event(event, subscribers));
            if(((Boolean)dispatching.get()).booleanValue())
                break MISSING_BLOCK_LABEL_153;
            dispatching.set(Boolean.valueOf(true));
            Event nextEvent;
            while((nextEvent = (Event)queueForThread.poll()) != null) 
                while(nextEvent.subscribers.hasNext()) 
                    ((Subscriber)nextEvent.subscribers.next()).dispatchEvent(nextEvent.event);
            dispatching.remove();
            queue.remove();
            break MISSING_BLOCK_LABEL_153;
            Exception exception;
            exception;
            dispatching.remove();
            queue.remove();
            throw exception;
        }

        private final ThreadLocal queue;
        private final ThreadLocal dispatching;

        private PerThreadQueuedDispatcher()
        {
            queue = new ThreadLocal() {

                protected Queue initialValue()
                {
                    return Queues.newArrayDeque();
                }

                protected volatile Object initialValue()
                {
                    return initialValue();
                }

                final PerThreadQueuedDispatcher this$0;

                
                {
                    this.this$0 = PerThreadQueuedDispatcher.this;
                    super();
                }
            }
;
            dispatching = new ThreadLocal() {

                protected Boolean initialValue()
                {
                    return Boolean.valueOf(false);
                }

                protected volatile Object initialValue()
                {
                    return initialValue();
                }

                final PerThreadQueuedDispatcher this$0;

                
                {
                    this.this$0 = PerThreadQueuedDispatcher.this;
                    super();
                }
            }
;
        }

    }


    Dispatcher()
    {
    }

    static Dispatcher perThreadDispatchQueue()
    {
        return new PerThreadQueuedDispatcher();
    }

    static Dispatcher legacyAsync()
    {
        return new LegacyAsyncDispatcher();
    }

    static Dispatcher immediate()
    {
        return ImmediateDispatcher.INSTANCE;
    }

    abstract void dispatch(Object obj, Iterator iterator);
}
