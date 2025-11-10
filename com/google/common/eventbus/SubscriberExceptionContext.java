// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubscriberExceptionContext.java

package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import java.lang.reflect.Method;

// Referenced classes of package com.google.common.eventbus:
//            EventBus

public class SubscriberExceptionContext
{

    SubscriberExceptionContext(EventBus eventBus, Object event, Object subscriber, Method subscriberMethod)
    {
        this.eventBus = (EventBus)Preconditions.checkNotNull(eventBus);
        this.event = Preconditions.checkNotNull(event);
        this.subscriber = Preconditions.checkNotNull(subscriber);
        this.subscriberMethod = (Method)Preconditions.checkNotNull(subscriberMethod);
    }

    public EventBus getEventBus()
    {
        return eventBus;
    }

    public Object getEvent()
    {
        return event;
    }

    public Object getSubscriber()
    {
        return subscriber;
    }

    public Method getSubscriberMethod()
    {
        return subscriberMethod;
    }

    private final EventBus eventBus;
    private final Object event;
    private final Object subscriber;
    private final Method subscriberMethod;
}
