// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Callables.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;

// Referenced classes of package com.google.common.util.concurrent:
//            ListeningExecutorService, AsyncCallable, ListenableFuture

public final class Callables
{

    private Callables()
    {
    }

    public static Callable returning(Object value)
    {
        return new Callable(value) {

            public Object call()
            {
                return value;
            }

            final Object val$value;

            
            {
                value = obj;
                super();
            }
        }
;
    }

    public static AsyncCallable asAsyncCallable(Callable callable, ListeningExecutorService listeningExecutorService)
    {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(listeningExecutorService);
        return new AsyncCallable(listeningExecutorService, callable) {

            public ListenableFuture call()
                throws Exception
            {
                return listeningExecutorService.submit(callable);
            }

            final ListeningExecutorService val$listeningExecutorService;
            final Callable val$callable;

            
            {
                listeningExecutorService = listeningexecutorservice;
                callable = callable1;
                super();
            }
        }
;
    }

    static Callable threadRenaming(Callable callable, Supplier nameSupplier)
    {
        Preconditions.checkNotNull(nameSupplier);
        Preconditions.checkNotNull(callable);
        return new Callable(nameSupplier, callable) {

            public Object call()
                throws Exception
            {
                Thread currentThread;
                String oldName;
                boolean restoreName;
                currentThread = Thread.currentThread();
                oldName = currentThread.getName();
                restoreName = Callables.trySetName((String)nameSupplier.get(), currentThread);
                Object obj = callable.call();
                boolean flag;
                if(restoreName)
                    flag = Callables.trySetName(oldName, currentThread);
                return obj;
                Exception exception;
                exception;
                boolean flag1;
                if(restoreName)
                    flag1 = Callables.trySetName(oldName, currentThread);
                throw exception;
            }

            final Supplier val$nameSupplier;
            final Callable val$callable;

            
            {
                nameSupplier = supplier;
                callable = callable1;
                super();
            }
        }
;
    }

    static Runnable threadRenaming(Runnable task, Supplier nameSupplier)
    {
        Preconditions.checkNotNull(nameSupplier);
        Preconditions.checkNotNull(task);
        return new Runnable(nameSupplier, task) {

            public void run()
            {
                Thread currentThread;
                String oldName;
                boolean restoreName;
                currentThread = Thread.currentThread();
                oldName = currentThread.getName();
                restoreName = Callables.trySetName((String)nameSupplier.get(), currentThread);
                task.run();
                boolean flag;
                if(restoreName)
                    flag = Callables.trySetName(oldName, currentThread);
                break MISSING_BLOCK_LABEL_65;
                Exception exception;
                exception;
                boolean flag1;
                if(restoreName)
                    flag1 = Callables.trySetName(oldName, currentThread);
                throw exception;
            }

            final Supplier val$nameSupplier;
            final Runnable val$task;

            
            {
                nameSupplier = supplier;
                task = runnable;
                super();
            }
        }
;
    }

    private static boolean trySetName(String threadName, Thread currentThread)
    {
        try
        {
            currentThread.setName(threadName);
            return true;
        }
        catch(SecurityException e)
        {
            return false;
        }
    }

}
