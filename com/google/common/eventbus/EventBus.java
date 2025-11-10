// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventBus.java

package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.eventbus:
//            SubscriberRegistry, Dispatcher, SubscriberExceptionHandler, DeadEvent, 
//            SubscriberExceptionContext

public class EventBus
{
    static final class LoggingHandler
        implements SubscriberExceptionHandler
    {

        public void handleException(Throwable exception, SubscriberExceptionContext context)
        {
            Logger logger = logger(context);
            if(logger.isLoggable(Level.SEVERE))
                logger.log(Level.SEVERE, message(context), exception);
        }

        private static Logger logger(SubscriberExceptionContext context)
        {
            return Logger.getLogger((new StringBuilder()).append(com/google/common/eventbus/EventBus.getName()).append(".").append(context.getEventBus().identifier()).toString());
        }

        private static String message(SubscriberExceptionContext context)
        {
            Method method = context.getSubscriberMethod();
            return (new StringBuilder()).append("Exception thrown by subscriber method ").append(method.getName()).append('(').append(method.getParameterTypes()[0].getName()).append(')').append(" on subscriber ").append(context.getSubscriber()).append(" when dispatching event: ").append(context.getEvent()).toString();
        }

        static final LoggingHandler INSTANCE = new LoggingHandler();


        LoggingHandler()
        {
        }
    }


    public EventBus()
    {
        this("default");
    }

    public EventBus(String identifier)
    {
        this(identifier, MoreExecutors.directExecutor(), Dispatcher.perThreadDispatchQueue(), ((SubscriberExceptionHandler) (LoggingHandler.INSTANCE)));
    }

    public EventBus(SubscriberExceptionHandler exceptionHandler)
    {
        this("default", MoreExecutors.directExecutor(), Dispatcher.perThreadDispatchQueue(), exceptionHandler);
    }

    EventBus(String identifier, Executor executor, Dispatcher dispatcher, SubscriberExceptionHandler exceptionHandler)
    {
        subscribers = new SubscriberRegistry(this);
        this.identifier = (String)Preconditions.checkNotNull(identifier);
        this.executor = (Executor)Preconditions.checkNotNull(executor);
        this.dispatcher = (Dispatcher)Preconditions.checkNotNull(dispatcher);
        this.exceptionHandler = (SubscriberExceptionHandler)Preconditions.checkNotNull(exceptionHandler);
    }

    public final String identifier()
    {
        return identifier;
    }

    final Executor executor()
    {
        return executor;
    }

    void handleSubscriberException(Throwable e, SubscriberExceptionContext context)
    {
        Preconditions.checkNotNull(e);
        Preconditions.checkNotNull(context);
        try
        {
            exceptionHandler.handleException(e, context);
        }
        catch(Throwable e2)
        {
            logger.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", new Object[] {
                e2, e
            }), e2);
        }
    }

    public void register(Object object)
    {
        subscribers.register(object);
    }

    public void unregister(Object object)
    {
        subscribers.unregister(object);
    }

    public void post(Object event)
    {
        Iterator eventSubscribers = subscribers.getSubscribers(event);
        if(eventSubscribers.hasNext())
            dispatcher.dispatch(event, eventSubscribers);
        else
        if(!(event instanceof DeadEvent))
            post(new DeadEvent(this, event));
    }

    public String toString()
    {
        return MoreObjects.toStringHelper(this).addValue(identifier).toString();
    }

    private static final Logger logger = Logger.getLogger(com/google/common/eventbus/EventBus.getName());
    private final String identifier;
    private final Executor executor;
    private final SubscriberExceptionHandler exceptionHandler;
    private final SubscriberRegistry subscribers;
    private final Dispatcher dispatcher;

}
