// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import scala.*;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.util:
//            Failure

public final class Failure$
    implements Serializable
{

    public final String toString()
    {
        return "Failure";
    }

    public Failure apply(Throwable exception)
    {
        return new Failure(exception);
    }

    public Option unapply(Failure x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.exception()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Failure$()
    {
    }

    public static final Failure$ MODULE$ = this;

    static 
    {
        new Failure$();
    }

    // Unreferenced inner class scala/util/Failure$$anonfun$recover$1

/* anonymous class */
    public class anonfun.recover._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return rescueException$1.apply($outer.exception());
        }

        public static final long serialVersionUID = 0L;
        private final Failure $outer;
        private final PartialFunction rescueException$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.rescueException$1 = rescueException$1;
                    super();
                    return;
                }
            }
    }

}
