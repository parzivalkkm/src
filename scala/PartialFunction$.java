// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PartialFunction.scala

package scala;

import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractPartialFunction;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala:
//            PartialFunction, Function1, Option, Serializable

public final class PartialFunction$
{

    public PartialFunction scala$PartialFunction$$checkFallback()
    {
        return scala$PartialFunction$$fallback_pf;
    }

    public boolean scala$PartialFunction$$fallbackOccurred(Object x)
    {
        return scala$PartialFunction$$fallback_pf == x;
    }

    public PartialFunction unlifted(Function1 f)
    {
        Object obj;
        if(f instanceof PartialFunction.Lifted)
        {
            PartialFunction.Lifted lifted = (PartialFunction.Lifted)f;
            obj = lifted.pf();
        } else
        {
            obj = new PartialFunction.Unlifted(f);
        }
        return ((PartialFunction) (obj));
    }

    public PartialFunction apply(Function1 f)
    {
        return new Serializable(f) {

            public final Object applyOrElse(Object x2, Function1 default)
            {
                return f$1.apply(x2);
            }

            public final boolean isDefinedAt(Object x2)
            {
                return true;
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
        }
;
    }

    public PartialFunction empty()
    {
        return empty_pf;
    }

    public boolean cond(Object x, PartialFunction pf)
    {
        return BoxesRunTime.unboxToBoolean(pf.applyOrElse(x, scala$PartialFunction$$constFalse));
    }

    public Option condOpt(Object x, PartialFunction pf)
    {
        return (Option)pf.lift().apply(x);
    }

    private PartialFunction$()
    {
    }

    public static final PartialFunction$ MODULE$ = this;
    public final PartialFunction scala$PartialFunction$$fallback_pf = new anonfun._cls1();
    public final Function1 scala$PartialFunction$$constFalse = new anonfun._cls2();
    private final PartialFunction empty_pf = new anon._cls1();

    static 
    {
        new PartialFunction$();
    }

    // Unreferenced inner class scala/PartialFunction$$anonfun$runWith$1

/* anonymous class */
    public class anonfun.runWith._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x)
        {
            Object z = $outer.applyOrElse(x, PartialFunction$.MODULE$.scala$PartialFunction$$checkFallback());
            if(!PartialFunction$.MODULE$.scala$PartialFunction$$fallbackOccurred(z)) goto _L2; else goto _L1
_L1:
            false;
              goto _L3
_L2:
            action$1.apply(z);
            true;
_L3:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final PartialFunction $outer;
        private final Function1 action$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.action$1 = action$1;
                    super();
                    return;
                }
            }
    }

}
