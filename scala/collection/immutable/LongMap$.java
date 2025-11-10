// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            LongMap

public final class LongMap$
{

    public CanBuildFrom canBuildFrom()
    {
        return new CanBuildFrom() {

            public Builder apply(LongMap from)
            {
                return apply();
            }

            public Builder apply()
            {
                return new MapBuilder(LongMap$.MODULE$.empty());
            }

            public volatile Builder apply(Object from)
            {
                return apply((LongMap)from);
            }

        }
;
    }

    public LongMap empty()
    {
        return LongMap.Nil..MODULE$;
    }

    public LongMap singleton(long key, Object value)
    {
        return new LongMap.Tip(key, value);
    }

    public LongMap apply(Seq elems)
    {
        return (LongMap)elems.foldLeft(empty(), new Serializable() {

            public final LongMap apply(LongMap x, Tuple2 y)
            {
                return x.updated(y._1$mcJ$sp(), y._2());
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((LongMap)v1, (Tuple2)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private LongMap$()
    {
    }

    public static final LongMap$ MODULE$ = this;

    static 
    {
        new LongMap$();
    }

    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$toList$1

/* anonymous class */
    public class anonfun.toList._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ListBuffer apply(Tuple2 x$1)
        {
            return buffer$1.$plus$eq(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;
        private final ListBuffer buffer$1;

            public 
            {
                this.buffer$1 = buffer$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$unionWith$1

/* anonymous class */
    public class anonfun.unionWith._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return f$1.apply(BoxesRunTime.boxToLong(x6$1.key()), y, x);
        }

        public static final long serialVersionUID = 0L;
        private final Function3 f$1;
        private final LongMap.Tip x6$1;

            public 
            {
                this.f$1 = f$1;
                this.x6$1 = x6$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$unionWith$2

/* anonymous class */
    public class anonfun.unionWith._cls2 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return f$1.apply(BoxesRunTime.boxToLong(x8$1.key()), x, y);
        }

        public static final long serialVersionUID = 0L;
        private final Function3 f$1;
        private final LongMap.Tip x8$1;

            public 
            {
                this.f$1 = f$1;
                this.x8$1 = x8$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$$plus$plus$1

/* anonymous class */
    public class anonfun..plus.plus._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final Object apply(long key, Object x, Object y)
        {
            return y;
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return apply(BoxesRunTime.unboxToLong(v1), v2, v3);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$intersection$1

/* anonymous class */
    public class anonfun.intersection._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final Object apply(long key, Object value, Object obj)
        {
            return value;
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return apply(BoxesRunTime.unboxToLong(v1), v2, v3);
        }

        public static final long serialVersionUID = 0L;

    }

}
