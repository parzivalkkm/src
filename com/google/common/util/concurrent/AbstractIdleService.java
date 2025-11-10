// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIdleService.java

package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            Service, AbstractService, MoreExecutors

public abstract class AbstractIdleService
    implements Service
{
    private final class DelegateService extends AbstractService
    {

        protected final void doStart()
        {
            MoreExecutors.renamingDecorator(executor(), threadNameSupplier).execute(new Runnable() {

                public void run()
                {
                    try
                    {
                        startUp();
                        notifyStarted();
                    }
                    catch(Throwable t)
                    {
                        notifyFailed(t);
                    }
                }

                final DelegateService this$1;

                
                {
                    this.this$1 = DelegateService.this;
                    super();
                }
            }
);
        }

        protected final void doStop()
        {
            MoreExecutors.renamingDecorator(executor(), threadNameSupplier).execute(new Runnable() {

                public void run()
                {
                    try
                    {
                        shutDown();
                        notifyStopped();
                    }
                    catch(Throwable t)
                    {
                        notifyFailed(t);
                    }
                }

                final DelegateService this$1;

                
                {
                    this.this$1 = DelegateService.this;
                    super();
                }
            }
);
        }

        public String toString()
        {
            return AbstractIdleService.this.toString();
        }

        final AbstractIdleService this$0;

        private DelegateService()
        {
            this$0 = AbstractIdleService.this;
            super();
        }

    }

    private final class ThreadNameSupplier
        implements Supplier
    {

        public String get()
        {
            return (new StringBuilder()).append(serviceName()).append(" ").append(state()).toString();
        }

        public volatile Object get()
        {
            return get();
        }

        final AbstractIdleService this$0;

        private ThreadNameSupplier()
        {
            this$0 = AbstractIdleService.this;
            super();
        }

    }


    protected AbstractIdleService()
    {
    }

    protected abstract void startUp()
        throws Exception;

    protected abstract void shutDown()
        throws Exception;

    protected Executor executor()
    {
        return new Executor() {

            public void execute(Runnable command)
            {
                MoreExecutors.newThread((String)threadNameSupplier.get(), command).start();
            }

            final AbstractIdleService this$0;

            
            {
                this.this$0 = AbstractIdleService.this;
                super();
            }
        }
;
    }

    public String toString()
    {
        return (new StringBuilder()).append(serviceName()).append(" [").append(state()).append("]").toString();
    }

    public final boolean isRunning()
    {
        return _flddelegate.isRunning();
    }

    public final Service.State state()
    {
        return _flddelegate.state();
    }

    public final void addListener(Service.Listener listener, Executor executor)
    {
        _flddelegate.addListener(listener, executor);
    }

    public final Throwable failureCause()
    {
        return _flddelegate.failureCause();
    }

    public final Service startAsync()
    {
        _flddelegate.startAsync();
        return this;
    }

    public final Service stopAsync()
    {
        _flddelegate.stopAsync();
        return this;
    }

    public final void awaitRunning()
    {
        _flddelegate.awaitRunning();
    }

    public final void awaitRunning(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        _flddelegate.awaitRunning(timeout, unit);
    }

    public final void awaitTerminated()
    {
        _flddelegate.awaitTerminated();
    }

    public final void awaitTerminated(long timeout, TimeUnit unit)
        throws TimeoutException
    {
        _flddelegate.awaitTerminated(timeout, unit);
    }

    protected String serviceName()
    {
        return getClass().getSimpleName();
    }

    private final Supplier threadNameSupplier = new ThreadNameSupplier();
    private final Service _flddelegate = new DelegateService();

}
