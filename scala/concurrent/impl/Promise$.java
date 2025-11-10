// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.scala

package scala.concurrent.impl;

import java.util.concurrent.ExecutionException;
import scala.runtime.NonLocalReturnControl;
import scala.util.*;
import scala.util.control.ControlThrowable;

// Referenced classes of package scala.concurrent.impl:
//            Promise

public final class Promise$
{

    public Try scala$concurrent$impl$Promise$$resolveTry(Try source)
    {
        Try try1;
        if(source instanceof Failure)
        {
            Failure failure = (Failure)source;
            try1 = resolver(failure.exception());
        } else
        {
            try1 = source;
        }
        return try1;
    }

    private Try resolver(Throwable throwable)
    {
        Object obj;
        if(throwable instanceof NonLocalReturnControl)
        {
            NonLocalReturnControl nonlocalreturncontrol = (NonLocalReturnControl)throwable;
            obj = new Success(nonlocalreturncontrol.value());
        } else
        if(throwable instanceof ControlThrowable)
        {
            ControlThrowable controlthrowable = (ControlThrowable)throwable;
            obj = new Failure(new ExecutionException("Boxed ControlThrowable", (Throwable)controlthrowable));
        } else
        if(throwable instanceof InterruptedException)
        {
            InterruptedException interruptedexception = (InterruptedException)throwable;
            obj = new Failure(new ExecutionException("Boxed InterruptedException", interruptedexception));
        } else
        if(throwable instanceof Error)
        {
            Error error = (Error)throwable;
            obj = new Failure(new ExecutionException("Boxed Error", error));
        } else
        {
            obj = new Failure(throwable);
        }
        return ((Try) (obj));
    }

    private Promise$()
    {
    }

    public static final Promise$ MODULE$ = this;

    static 
    {
        new Promise$();
    }
}
