// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Deadline.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.*;

// Referenced classes of package scala.concurrent.duration:
//            Deadline, Duration$, FiniteDuration

public final class Deadline$
    implements Serializable
{

    public Deadline now()
    {
        return new Deadline(Duration$.MODULE$.apply(System.nanoTime(), TimeUnit.NANOSECONDS));
    }

    public Deadline apply(FiniteDuration time)
    {
        return new Deadline(time);
    }

    public Option unapply(Deadline x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.time()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Deadline$()
    {
    }

    public static final Deadline$ MODULE$ = this;

    static 
    {
        new Deadline$();
    }
}
