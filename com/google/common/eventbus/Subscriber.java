// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Subscriber.java

package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

// Referenced classes of package com.google.common.eventbus:
//            SubscriberExceptionContext, AllowConcurrentEvents, EventBus

class Subscriber
{
    static final class SynchronizedSubscriber extends Subscriber
    {

        void invokeSubscriberMethod(Object event)
            throws InvocationTargetException
        {
            synchronized(this)
            {
                invokeSubscriberMethod(event);
            }
        }

        private SynchronizedSubscriber(EventBus bus, Object target, Method method)
        {
            super(bus, target, method, null);
        }

    }


    static Subscriber create(EventBus bus, Object listener, Method method)
    {
        return ((Subscriber) (isDeclaredThreadSafe(method) ? new Subscriber(bus, listener, method) : new SynchronizedSubscriber(bus, listener, method)));
    }

    private Subscriber(EventBus bus, Object target, Method method)
    {
        this.bus = bus;
        this.target = Preconditions.checkNotNull(target);
        this.method = method;
        method.setAccessible(true);
        executor = bus.executor();
    }

    final void dispatchEvent(final Object event)
    {
        executor.execute(new Runnable() {

            public void run()
            {
                try
                {
                    invokeSubscriberMethod(event);
                }
                catch(InvocationTargetException e)
                {
                    bus.handleSubscriberException(e.getCause(), context(event));
                }
            }

            final Object val$event;
            final Subscriber this$0;

            
            {
                this.this$0 = Subscriber.this;
                event = obj;
                super();
            }
        }
);
    }

    void invokeSubscriberMethod(Object event)
        throws InvocationTargetException
    {
        try
        {
            method.invoke(target, new Object[] {
                Preconditions.checkNotNull(event)
            });
        }
        catch(IllegalArgumentException e)
        {
            throw new Error((new StringBuilder()).append("Method rejected target/argument: ").append(event).toString(), e);
        }
        catch(IllegalAccessException e)
        {
            throw new Error((new StringBuilder()).append("Method became inaccessible: ").append(event).toString(), e);
        }
        catch(InvocationTargetException e)
        {
            if(e.getCause() instanceof Error)
                throw (Error)e.getCause();
            else
                throw e;
        }
    }

    private SubscriberExceptionContext context(Object event)
    {
        return new SubscriberExceptionContext(bus, event, target, method);
    }

    public final int hashCode()
    {
        return (31 + method.hashCode()) * 31 + System.identityHashCode(target);
    }

    public final boolean equals(Object obj)
    {
        if(obj instanceof Subscriber)
        {
            Subscriber that = (Subscriber)obj;
            return target == that.target && method.equals(that.method);
        } else
        {
            return false;
        }
    }

    private static boolean isDeclaredThreadSafe(Method method)
    {
        return method.getAnnotation(com/google/common/eventbus/AllowConcurrentEvents) != null;
    }


    private EventBus bus;
    final Object target;
    private final Method method;
    private final Executor executor;


}
