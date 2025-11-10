// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import scala.Function0;
import scala.Option;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.util:
//            Success, Failure, Try

public final class Try$
{

    public Try apply(Function0 r)
    {
        new Success(r.apply());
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

    private Try$()
    {
    }

    public static final Try$ MODULE$ = this;

    static 
    {
        new Try$();
    }
}
