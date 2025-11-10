// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import scala.*;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.util:
//            Try$, Failure, Success

public abstract class Try
{

    public static Try apply(Function0 function0)
    {
        return Try$.MODULE$.apply(function0);
    }

    public abstract boolean isFailure();

    public abstract boolean isSuccess();

    public Object getOrElse(Function0 default)
    {
        return isSuccess() ? get() : default.apply();
    }

    public Try orElse(Function0 default)
    {
        isSuccess() ? this : (Try)default.apply();
          goto _L1
        Exception exception;
        exception;
        Option option;
        option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        new Failure((Throwable)option.get());
_L1:
        return;
    }

    public abstract Object get();

    public abstract void foreach(Function1 function1);

    public abstract Try flatMap(Function1 function1);

    public abstract Try map(Function1 function1);

    public abstract Try filter(Function1 function1);

    public abstract Try recoverWith(PartialFunction partialfunction);

    public abstract Try recover(PartialFunction partialfunction);

    public Option toOption()
    {
        return ((Option) (isSuccess() ? new Some(get()) : None$.MODULE$));
    }

    public abstract Try flatten(scala.Predef..less.colon.less less1);

    public abstract Try failed();

    public Try transform(Function1 s, Function1 f)
    {
        if(!(this instanceof Success)) goto _L2; else goto _L1
_L1:
        Try try1;
        Success success = (Success)this;
        try1 = (Try)s.apply(success.value());
          goto _L3
_L2:
        if(!(this instanceof Failure)) goto _L5; else goto _L4
_L4:
        Failure failure = (Failure)this;
        try1 = (Try)f.apply(failure.exception());
_L3:
        try1;
          goto _L6
_L5:
        Object obj = new MatchError(this);
        Option option;
        option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
        if(!option.isEmpty())
            break MISSING_BLOCK_LABEL_119;
        break MISSING_BLOCK_LABEL_116;
        obj;
        option = NonFatal$.MODULE$.unapply(((Throwable) (obj)));
        if(!option.isEmpty())
            break MISSING_BLOCK_LABEL_119;
        throw obj;
        new Failure((Throwable)option.get());
_L6:
        return;
    }

    public Try()
    {
    }
}
