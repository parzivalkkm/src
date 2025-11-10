// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Duration.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.Serializable;
import scala.collection.immutable.Map;

// Referenced classes of package scala.concurrent.duration:
//            FiniteDuration, Duration$

public final class FiniteDuration$
    implements Serializable
{

    public FiniteDuration apply(long length, TimeUnit unit)
    {
        return new FiniteDuration(length, unit);
    }

    public FiniteDuration apply(long length, String unit)
    {
        return new FiniteDuration(length, (TimeUnit)Duration$.MODULE$.timeUnit().apply(unit));
    }

    private final long max_ns()
    {
        return 0x7fffffffffffffffL;
    }

    private final long max_B5s()
    {
        return 0x20c49ba5e353f7L;
    }

    private final long max_ms()
    {
        return 0x8637bd05af6L;
    }

    private final long max_s()
    {
        return 0x225c17d04L;
    }

    private final long max_min()
    {
        return 0x9299ff3L;
    }

    private final long max_h()
    {
        return 0x2717ffL;
    }

    private final long max_d()
    {
        return 0x1a0ffL;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private FiniteDuration$()
    {
    }

    public static final FiniteDuration$ MODULE$ = this;
    private final long max_ns;
    private final long max_B5s;
    private final long max_ms;
    private final long max_s;
    private final long max_min;
    private final long max_h;
    private final long max_d;

    static 
    {
        new FiniteDuration$();
    }
}
