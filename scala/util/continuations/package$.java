// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.util.continuations;

import scala.*;
import scala.runtime.*;

// Referenced classes of package scala.util.continuations:
//            ControlContext

public final class package$
{

    public ControlContext shift(Function1 fun)
    {
        throw new NoSuchMethodException("this code has to be compiled with the Scala continuations plugin enabled");
    }

    public Object reset(Function0 ctx)
    {
        final ControlContext ctxR = (ControlContext)ctx.apply();
        if(!ctxR.isTrivial()) goto _L2; else goto _L1
_L1:
        ctxR.x();
          goto _L3
_L2:
        Serializable serializable;
        Serializable serializable1;
        serializable = new Serializable() {

            public final Object apply(Object x)
            {
                return x;
            }

            public static final long serialVersionUID = 0L;

        }
;
        serializable1 = new ControlContext..anonfun.foreach._cls1();
        ctxR.fun() != null ? ctxR.fun().apply(serializable, serializable1) : ctxR.x();
_L3:
        return;
    }

    public Object reset0(Function0 ctx)
    {
        return reset(ctx);
    }

    public Object run(Function0 ctx)
    {
        final ControlContext ctxR = (ControlContext)ctx.apply();
        if(!ctxR.isTrivial()) goto _L2; else goto _L1
_L1:
        ctxR.x();
          goto _L3
_L2:
        Serializable serializable;
        Serializable serializable1;
        serializable = new Serializable() {

            public final void apply(Object obj)
            {
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;

        }
;
        serializable1 = new ControlContext..anonfun.foreach._cls1();
        ctxR.fun() != null ? ctxR.fun().apply(serializable, serializable1) : BoxedUnit.UNIT;
_L3:
        return;
    }

    public ControlContext shiftUnit0(Object x)
    {
        return shiftUnitR(x);
    }

    public ControlContext shiftUnit(Object x)
    {
        throw new NoSuchMethodException("this code has to be compiled with the Scala continuations plugin enabled");
    }

    public ControlContext reify(Function0 ctx)
    {
        throw new NoSuchMethodException("this code has to be compiled with the Scala continuations plugin enabled");
    }

    public ControlContext shiftUnitR(Object x)
    {
        return new ControlContext(null, x);
    }

    public ControlContext shiftR(Function1 fun)
    {
        return new ControlContext(new Serializable(fun) {

            public final Object apply(Function1 f, Function1 g)
            {
                return fun$1.apply(f);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 fun$1;

            public 
            {
                this.fun$1 = fun$1;
                super();
            }
        }
, null);
    }

    public ControlContext reifyR(Function0 ctx)
    {
        return (ControlContext)ctx.apply();
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }

    // Unreferenced inner class scala/util/continuations/ControlContext$$anonfun$foreach$1

/* anonymous class */
    public class ControlContext..anonfun.foreach._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Nothing$ apply(Exception x$1)
        {
            throw x$1;
        }

        public final volatile Object apply(Object v1)
        {
            throw apply((Exception)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
