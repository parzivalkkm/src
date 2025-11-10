// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.scala

package scala.concurrent;

import scala.Serializable;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.util.Try;

// Referenced classes of package scala.concurrent:
//            Future

public interface Promise
{

    public abstract Future future();

    public abstract boolean isCompleted();

    public abstract Promise complete(Try try1);

    public abstract boolean tryComplete(Try try1);

    public abstract Promise completeWith(Future future1);

    public abstract Promise tryCompleteWith(Future future1);

    public abstract Promise success(Object obj);

    public abstract boolean trySuccess(Object obj);

    public abstract Promise failure(Throwable throwable);

    public abstract boolean tryFailure(Throwable throwable);

    // Unreferenced inner class scala/concurrent/Promise$$anonfun$completeWith$1

/* anonymous class */
    public class .anonfun.completeWith._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Promise apply(Try x$1)
        {
            return $outer.complete(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Try)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Promise $outer;

            public 
            {
                if(Promise.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Promise.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/concurrent/Promise$$anonfun$tryCompleteWith$1

/* anonymous class */
    public class .anonfun.tryCompleteWith._cls1 extends AbstractFunction1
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
        private final Promise $outer;

            public 
            {
                if(Promise.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Promise.this;
                    super();
                    return;
                }
            }
    }

}
