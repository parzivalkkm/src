// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Awaitable.scala

package scala.concurrent;

import java.util.concurrent.TimeoutException;
import scala.concurrent.duration.Duration;

// Referenced classes of package scala.concurrent:
//            CanAwait

public interface Awaitable
{

    public abstract Awaitable ready(Duration duration, CanAwait canawait)
        throws TimeoutException, InterruptedException;

    public abstract Object result(Duration duration, CanAwait canawait)
        throws Exception;
}
