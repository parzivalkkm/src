// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.scala

package scala.concurrent;

import scala.Serializable;
import scala.concurrent.impl.Promise;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.util.Failure;
import scala.util.Success;
import scala.util.Try;

// Referenced classes of package scala.concurrent:
//            Promise

public final class Promise$
{

    public scala.concurrent.Promise apply()
    {
        return new scala.concurrent.impl.Promise.DefaultPromise();
    }

    public scala.concurrent.Promise failed(Throwable exception)
    {
        return new scala.concurrent.impl.Promise.KeptPromise(new Failure(exception));
    }

    public scala.concurrent.Promise successful(Object result)
    {
        return new scala.concurrent.impl.Promise.KeptPromise(new Success(result));
    }

    private Promise$()
    {
    }

    public static final Promise$ MODULE$ = this;

    static 
    {
        new Promise$();
    }

    // Unreferenced inner class scala/concurrent/Promise$$anonfun$completeWith$1

/* anonymous class */
    public class anonfun.completeWith._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final scala.concurrent.Promise apply(Try x$1)
        {
            return $outer.complete(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final scala.concurrent.Promise $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/concurrent/Promise$$anonfun$tryCompleteWith$1

/* anonymous class */
    public class anonfun.tryCompleteWith._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Try x$2)
        {
            return $outer.tryComplete(x$2);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Try)v1));
        }

        public static final long serialVersionUID = 0L;
        private final scala.concurrent.Promise $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
