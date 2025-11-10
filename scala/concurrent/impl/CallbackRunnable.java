// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.scala

package scala.concurrent.impl;

import scala.*;
import scala.concurrent.ExecutionContext;
import scala.concurrent.OnCompleteRunnable;
import scala.util.Try;
import scala.util.control.NonFatal$;

public class CallbackRunnable
    implements Runnable, OnCompleteRunnable
{

    public ExecutionContext executor()
    {
        return executor;
    }

    public Function1 onComplete()
    {
        return onComplete;
    }

    public Try value()
    {
        return value;
    }

    public void value_$eq(Try x$1)
    {
        value = x$1;
    }

    public void run()
    {
        Predef$.MODULE$.require(value() != null);
        onComplete().apply(value());
        break MISSING_BLOCK_LABEL_69;
        Exception exception;
        exception;
        Option option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        executor().reportFailure((Throwable)option.get());
    }

    public void executeWithValue(Try v)
    {
        Predef$.MODULE$.require(value() == null);
        value_$eq(v);
        executor().execute(this);
        break MISSING_BLOCK_LABEL_70;
        Exception exception;
        exception;
        Option option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        executor().reportFailure((Throwable)option.get());
    }

    public CallbackRunnable(ExecutionContext executor, Function1 onComplete)
    {
        this.executor = executor;
        this.onComplete = onComplete;
        super();
        value = null;
    }

    private final ExecutionContext executor;
    private final Function1 onComplete;
    private Try value;
}
