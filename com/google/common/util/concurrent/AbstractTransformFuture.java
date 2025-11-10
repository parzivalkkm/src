// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractTransformFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, MoreExecutors, Futures, FluentFuture, 
//            AsyncFunction

abstract class AbstractTransformFuture extends FluentFuture.TrustedFuture
    implements Runnable
{
    private static final class TransformFuture extends AbstractTransformFuture
    {

        Object doTransform(Function function, Object input)
        {
            return function.apply(input);
        }

        void setResult(Object result)
        {
            set(result);
        }

        volatile Object doTransform(Object obj, Object obj1)
            throws Exception
        {
            return doTransform((Function)obj, obj1);
        }

        TransformFuture(ListenableFuture inputFuture, Function function)
        {
            super(inputFuture, function);
        }
    }

    private static final class AsyncTransformFuture extends AbstractTransformFuture
    {

        ListenableFuture doTransform(AsyncFunction function, Object input)
            throws Exception
        {
            ListenableFuture outputFuture = function.apply(input);
            Preconditions.checkNotNull(outputFuture, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", function);
            return outputFuture;
        }

        void setResult(ListenableFuture result)
        {
            setFuture(result);
        }

        volatile void setResult(Object obj)
        {
            setResult((ListenableFuture)obj);
        }

        volatile Object doTransform(Object obj, Object obj1)
            throws Exception
        {
            return doTransform((AsyncFunction)obj, obj1);
        }

        AsyncTransformFuture(ListenableFuture inputFuture, AsyncFunction function)
        {
            super(inputFuture, function);
        }
    }


    static ListenableFuture create(ListenableFuture input, AsyncFunction function, Executor executor)
    {
        Preconditions.checkNotNull(executor);
        AsyncTransformFuture output = new AsyncTransformFuture(input, function);
        input.addListener(output, MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return output;
    }

    static ListenableFuture create(ListenableFuture input, Function function, Executor executor)
    {
        Preconditions.checkNotNull(function);
        TransformFuture output = new TransformFuture(input, function);
        input.addListener(output, MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return output;
    }

    AbstractTransformFuture(ListenableFuture inputFuture, Object function)
    {
        this.inputFuture = (ListenableFuture)Preconditions.checkNotNull(inputFuture);
        this.function = Preconditions.checkNotNull(function);
    }

    public final void run()
    {
        Object localFunction;
        Object sourceResult;
        ListenableFuture localInputFuture = inputFuture;
        localFunction = function;
        if(isCancelled() | (localInputFuture == null) | (localFunction == null))
            return;
        inputFuture = null;
        if(localInputFuture.isCancelled())
        {
            boolean unused = setFuture(localInputFuture);
            return;
        }
        try
        {
            sourceResult = Futures.getDone(localInputFuture);
        }
        catch(CancellationException e)
        {
            cancel(false);
            return;
        }
        catch(ExecutionException e)
        {
            setException(e.getCause());
            return;
        }
        catch(RuntimeException e)
        {
            setException(e);
            return;
        }
        catch(Error e)
        {
            setException(e);
            return;
        }
        Object transformResult = doTransform(localFunction, sourceResult);
        function = null;
        break MISSING_BLOCK_LABEL_150;
        Throwable t;
        t;
        setException(t);
        function = null;
        return;
        Exception exception;
        exception;
        function = null;
        throw exception;
        setResult(transformResult);
        return;
    }

    abstract Object doTransform(Object obj, Object obj1)
        throws Exception;

    abstract void setResult(Object obj);

    protected final void afterDone()
    {
        maybePropagateCancellationTo(inputFuture);
        inputFuture = null;
        function = null;
    }

    protected String pendingToString()
    {
        ListenableFuture localInputFuture = inputFuture;
        Object localFunction = function;
        String superString = super.pendingToString();
        String resultString = "";
        if(localInputFuture != null)
            resultString = (new StringBuilder()).append("inputFuture=[").append(localInputFuture).append("], ").toString();
        if(localFunction != null)
            return (new StringBuilder()).append(resultString).append("function=[").append(localFunction).append("]").toString();
        if(superString != null)
            return (new StringBuilder()).append(resultString).append(superString).toString();
        else
            return null;
    }

    ListenableFuture inputFuture;
    Object function;
}
