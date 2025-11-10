// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubscriberExceptionHandler.java

package com.google.common.eventbus;


// Referenced classes of package com.google.common.eventbus:
//            SubscriberExceptionContext

public interface SubscriberExceptionHandler
{

    public abstract void handleException(Throwable throwable, SubscriberExceptionContext subscriberexceptioncontext);
}
