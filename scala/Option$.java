// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.scala

package scala;

import scala.collection.Iterable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala:
//            Serializable, Option, None$, Some, 
//            Function1, Predef

public final class Option$
    implements Serializable
{

    public Iterable option2Iterable(Option xo)
    {
        return xo.toList();
    }

    public Option apply(Object x)
    {
        return ((Option) (x != null ? new Some(x) : None$.MODULE$));
    }

    public Option empty()
    {
        return None$.MODULE$;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Option$()
    {
    }

    public static final Option$ MODULE$ = this;

    static 
    {
        new Option$();
    }

    // Unreferenced inner class scala/Option$$anonfun$orNull$1

/* anonymous class */
    public class anonfun.orNull._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return ev$1.apply(null);
        }

        public static final long serialVersionUID = 0L;
        public final Predef..less.colon.less ev$1;

            public 
            {
                this.ev$1 = ev$1;
                super();
            }
    }

}
