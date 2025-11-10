// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equiv.scala

package scala.math;

import java.util.Comparator;
import scala.*;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.math:
//            Equiv$

public interface Equiv
    extends Serializable
{

    public abstract boolean equiv(Object obj, Object obj1);

    // Unreferenced inner class scala/math/Equiv$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Equiv
    {

        public boolean equiv(Object x, Object y)
        {
            return x == y;
        }

    }


    // Unreferenced inner class scala/math/Equiv$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements Equiv
    {

        public boolean equiv(Object x, Object y)
        {
            return x != y ? x != null ? (x instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)x, y) : (x instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)x, y) : !x.equals(y) : true : false;
        }

    }


    // Unreferenced inner class scala/math/Equiv$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements Equiv
    {

        public boolean equiv(Object x, Object y)
        {
            return cmp$1.compare(x, y) == 0;
        }

        private final Comparator cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
            }
    }


    // Unreferenced inner class scala/math/Equiv$$anon$4

/* anonymous class */
    public static class .anon._cls4
        implements Equiv
    {

        public boolean equiv(Object x, Object y)
        {
            return BoxesRunTime.unboxToBoolean(cmp$2.apply(x, y));
        }

        private final Function2 cmp$2;

            public 
            {
                this.cmp$2 = cmp$2;
                super();
            }
    }


    // Unreferenced inner class scala/math/Equiv$$anonfun$by$1

/* anonymous class */
    public static class .anonfun.by._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(Object x, Object y)
        {
            Equiv equiv1 = evidence$1$1;
            Predef$ predef$ = Predef$.MODULE$;
            return ((Equiv)equiv1).equiv(f$1.apply(x), f$1.apply(y));
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;
        private final Equiv evidence$1$1;

            public 
            {
                this.f$1 = f$1;
                this.evidence$1$1 = evidence$1$1;
                super();
            }
    }

}
