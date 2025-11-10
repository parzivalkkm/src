// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.util.continuations;

import scala.*;
import scala.runtime.*;

// Referenced classes of package scala.util.continuations:
//            package$, ControlContext

public final class package
{

    public static ControlContext reifyR(Function0 function0)
    {
        return package$.MODULE$.reifyR(function0);
    }

    public static ControlContext shiftR(Function1 function1)
    {
        return package$.MODULE$.shiftR(function1);
    }

    public static ControlContext shiftUnitR(Object obj)
    {
        return package$.MODULE$.shiftUnitR(obj);
    }

    public static ControlContext reify(Function0 function0)
    {
        return package$.MODULE$.reify(function0);
    }

    public static ControlContext shiftUnit(Object obj)
    {
        return package$.MODULE$.shiftUnit(obj);
    }

    public static ControlContext shiftUnit0(Object obj)
    {
        return package$.MODULE$.shiftUnit0(obj);
    }

    public static Object run(Function0 function0)
    {
        return package$.MODULE$.run(function0);
    }

    public static Object reset0(Function0 function0)
    {
        return package$.MODULE$.reset0(function0);
    }

    public static Object reset(Function0 function0)
    {
        return package$.MODULE$.reset(function0);
    }

    public static ControlContext shift(Function1 function1)
    {
        return package$.MODULE$.shift(function1);
    }

    // Unreferenced inner class scala/util/continuations/package$$anonfun$run$1

/* anonymous class */
    public static class .anonfun.run._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/continuations/package$$anonfun$reset$1

/* anonymous class */
    public static class .anonfun.reset._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            return x;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/continuations/package$$anonfun$shiftR$1

/* anonymous class */
    public static class .anonfun.shiftR._cls1 extends AbstractFunction2
        implements Serializable
    {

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

}
