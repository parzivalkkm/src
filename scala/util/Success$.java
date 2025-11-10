// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import scala.*;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.util:
//            Success

public final class Success$
    implements Serializable
{

    public final String toString()
    {
        return "Success";
    }

    public Success apply(Object value)
    {
        return new Success(value);
    }

    public Option unapply(Success x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.value()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Success$()
    {
    }

    public static final Success$ MODULE$ = this;

    static 
    {
        new Success$();
    }

    // Unreferenced inner class scala/util/Success$$anonfun$map$1

/* anonymous class */
    public class anonfun.map._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return f$1.apply($outer.value());
        }

        public static final long serialVersionUID = 0L;
        private final Success $outer;
        private final Function1 f$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }

}
