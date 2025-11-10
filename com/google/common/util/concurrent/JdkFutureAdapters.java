// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JdkFutureAdapters.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, ForwardingFuture, ExecutionList, ThreadFactoryBuilder, 
//            Uninterruptibles

public final class JdkFutureAdapters
{
    private static class ListenableFutureAdapter extends ForwardingFuture
        implements ListenableFuture
    {

        protected Future _mthdelegate()
        {
            return _flddelegate;
        }

        public void addListener(Runnable listener, Executor exec)
        {
            executionList.add(listener, exec);
            if(hasListeners.compareAndSet(false, true))
            {
                if(_flddelegate.isDone())
                {
                    executionList.execute();
                    return;
                }
                adapterExecutor.execute(new Runnable() {

                    public void run()
                    {
                        try
                        {
                            Uninterruptibles.getUninterruptibly(_flddelegate);
                        }
                        catch(Throwable throwable) { }
                        executionList.execute();
                    }

                    final ListenableFutureAdapter this$0;

                
                {
                    this.this$0 = ListenableFutureAdapter.this;
                    super();
                }
                }
);
            }
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final ThreadFactory threadFactory;
        private static final Executor defaultAdapterExecutor;
        private final Executor adapterExecutor;
        private final ExecutionList executionList;
        private final AtomicBoolean hasListeners;
        private final Future _flddelegate;

        static 
        {
            threadFactory = (new ThreadFactoryBuilder()).setDaemon(true).setNameFormat("ListenableFutureAdapter-thread-%d").build();
            defaultAdapterExecutor = Executors.newCachedThreadPool(threadFactory);
        }



        ListenableFutureAdapter(Future delegate)
        {
            this(delegate, defaultAdapterExecutor);
        }

        ListenableFutureAdapter(Future delegate, Executor adapterExecutor)
        {
            executionList = new ExecutionList();
            hasListeners = new AtomicBoolean(false);
            _flddelegate = (Future)Preconditions.checkNotNull(delegate);
            this.adapterExecutor = (Executor)Preconditions.checkNotNull(adapterExecutor);
        }
    }


    public static ListenableFuture listenInPoolThread(Future future)
    {
        if(future instanceof ListenableFuture)
            return (ListenableFuture)future;
        else
            return new ListenableFutureAdapter(future);
    }

    public static ListenableFuture listenInPoolThread(Future future, Executor executor)
    {
        Preconditions.checkNotNull(executor);
        if(future instanceof ListenableFuture)
            return (ListenableFuture)future;
        else
            return new ListenableFutureAdapter(future, executor);
    }

    private JdkFutureAdapters()
    {
    }
}
