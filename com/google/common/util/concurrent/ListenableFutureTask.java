// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListenableFutureTask.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ExecutionList, ListenableFuture

public class ListenableFutureTask extends FutureTask
    implements ListenableFuture
{

    public static ListenableFutureTask create(Callable callable)
    {
        return new ListenableFutureTask(callable);
    }

    public static ListenableFutureTask create(Runnable runnable, Object result)
    {
        return new ListenableFutureTask(runnable, result);
    }

    ListenableFutureTask(Callable callable)
    {
        super(callable);
        executionList = new ExecutionList();
    }

    ListenableFutureTask(Runnable runnable, Object result)
    {
        super(runnable, result);
        executionList = new ExecutionList();
    }

    public void addListener(Runnable listener, Executor exec)
    {
        executionList.add(listener, exec);
    }

    protected void done()
    {
        executionList.execute();
    }

    private final ExecutionList executionList;
}
