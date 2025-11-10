// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractExecutionThreadService.java

package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.util.concurrent:
//            Service, MoreExecutors, AbstractService

public abstract class AbstractExecutionThreadService
    implements Service
{

    protected AbstractExecutionThreadService()
    {
    }

    protected void startUp()
        throws Exception
    {
    }

    protected abstract void run()
        throws Exception;

    protected void shutDown()
        throws Exception
    {
    }

    protected void triggerShutdown()
    {
    }

    protected Executor executor()
    {
        return new Executor() {

            public void execute(Runnable command)
            {
                MoreExecutors.newThread(serviceName(), command).start();
            }

            final AbstractExecutionThreadService this$0;

            
            {
                this.this$0 = AbstractExecutionThreadService.this;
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

    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/AbstractExecutionThreadService.getName());
    private final Service _flddelegate = new AbstractService() {

        protected final void doStart()
        {
            Executor executor = MoreExecutors.renamingDecorator(AbstractExecutionThreadService.this.executor(), new Supplier() {

                public String get()
                {
                    return serviceName();
                }

                public volatile Object get()
                {
                    return get();
                }

                final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
            }
);
            executor.execute(new Runnable() {

                public void run()
                {
                    startUp();
                    notifyStarted();
                    if(isRunning())
                        try
                        {
                            AbstractExecutionThreadService.this.run();
                        }
                        catch(Throwable t)
                        {
                            try
                            {
                                shutDown();
                            }
                            catch(Exception ignored)
                            {
                                AbstractExecutionThreadService.logger.log(Level.WARNING, "Error while attempting to shut down the service after failure.", ignored);
                            }
                            notifyFailed(t);
                            return;
                        }
                    try
                    {
                        shutDown();
                        notifyStopped();
                    }
                    catch(Throwable t)
                    {
                        notifyFailed(t);
                    }
                    return;
                }

                final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
            }
);
        }

        protected void doStop()
        {
            triggerShutdown();
        }

        public String toString()
        {
            return AbstractExecutionThreadService.this.toString();
        }

        final AbstractExecutionThreadService this$0;

            
            {
                this.this$0 = AbstractExecutionThreadService.this;
                super();
            }
    }
;


}
