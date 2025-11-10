// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsyncEventBus.java

package com.google.common.eventbus;

import java.util.concurrent.Executor;

// Referenced classes of package com.google.common.eventbus:
//            EventBus, Dispatcher, SubscriberExceptionHandler

public class AsyncEventBus extends EventBus
{

    public AsyncEventBus(String identifier, Executor executor)
    {
        super(identifier, executor, Dispatcher.legacyAsync(), EventBus.LoggingHandler.INSTANCE);
    }

    public AsyncEventBus(Executor executor, SubscriberExceptionHandler subscriberExceptionHandler)
    {
        super("default", executor, Dispatcher.legacyAsync(), subscriberExceptionHandler);
    }

    public AsyncEventBus(Executor executor)
    {
        super("default", executor, Dispatcher.legacyAsync(), EventBus.LoggingHandler.INSTANCE);
    }
}
