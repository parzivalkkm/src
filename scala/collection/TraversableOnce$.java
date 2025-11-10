// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableOnce.scala

package scala.collection;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            TraversableOnce

public final class TraversableOnce$
{

    /**
     * @deprecated Method traversableOnceCanBuildFrom is deprecated
     */

    public TraversableOnce.OnceCanBuildFrom traversableOnceCanBuildFrom()
    {
        return new TraversableOnce.OnceCanBuildFrom();
    }

    /**
     * @deprecated Method wrapTraversableOnce is deprecated
     */

    public TraversableOnce.MonadOps wrapTraversableOnce(TraversableOnce trav)
    {
        return new TraversableOnce.MonadOps(trav);
    }

    public TraversableOnce.ForceImplicitAmbiguity alternateImplicit(TraversableOnce trav)
    {
        return new TraversableOnce.ForceImplicitAmbiguity();
    }

    public TraversableOnce.FlattenOps flattenTraversableOnce(TraversableOnce travs, Function1 ev)
    {
        return new TraversableOnce.FlattenOps(MonadOps(travs).map(ev));
    }

    public TraversableOnce.OnceCanBuildFrom OnceCanBuildFrom()
    {
        return new TraversableOnce.OnceCanBuildFrom();
    }

    public TraversableOnce.MonadOps MonadOps(TraversableOnce trav)
    {
        return new TraversableOnce.MonadOps(trav);
    }

    private TraversableOnce$()
    {
    }

    public static final TraversableOnce$ MODULE$ = this;

    static 
    {
        new TraversableOnce$();
    }

    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$sum$1

/* anonymous class */
    public class anonfun.sum._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return num$1.plus(x, y);
        }

        public static final long serialVersionUID = 0L;
        private final Numeric num$1;

            public 
            {
                this.num$1 = num$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$min$1

/* anonymous class */
    public class anonfun.min._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$1.lteq(x, y) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Ordering cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$max$1

/* anonymous class */
    public class anonfun.max._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$2.gteq(x, y) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Ordering cmp$2;

            public 
            {
                this.cmp$2 = cmp$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$size$1

/* anonymous class */
    public class anonfun.size._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            result$1.elem = result$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final IntRef result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$count$1

/* anonymous class */
    public class anonfun.count._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(BoxesRunTime.unboxToBoolean(p$1.apply(x)))
                cnt$1.elem = cnt$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final IntRef cnt$1;
        private final Function1 p$1;

            public 
            {
                this.cnt$1 = cnt$1;
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$maxBy$1

/* anonymous class */
    public class anonfun.maxBy._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$3.gteq(f$1.apply(x), f$1.apply(y)) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;
        private final Ordering cmp$3;

            public 
            {
                this.f$1 = f$1;
                this.cmp$3 = cmp$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$minBy$1

/* anonymous class */
    public class anonfun.minBy._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$4.lteq(f$2.apply(x), f$2.apply(y)) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$2;
        private final Ordering cmp$4;

            public 
            {
                this.f$2 = f$2;
                this.cmp$4 = cmp$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$toMap$1

/* anonymous class */
    public class anonfun.toMap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object x)
        {
            return b$1.$plus$eq(ev$1.apply(x));
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;
        private final scala.Predef..less.colon.less ev$1;

            public 
            {
                this.b$1 = b$1;
                this.ev$1 = ev$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$product$1

/* anonymous class */
    public class anonfun.product._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return num$2.times(x, y);
        }

        public static final long serialVersionUID = 0L;
        private final Numeric num$2;

            public 
            {
                this.num$2 = num$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reversed$1

/* anonymous class */
    public class anonfun.reversed._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x$1)
        {
            elems$1.elem = ((List)elems$1.elem).$colon$colon(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef elems$1;

            public 
            {
                this.elems$1 = elems$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$foldLeft$1

/* anonymous class */
    public class anonfun.foldLeft._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            result$2.elem = op$1.apply(result$2.elem, x);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef result$2;
        private final Function2 op$1;

            public 
            {
                this.result$2 = result$2;
                this.op$1 = op$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$foldRight$1

/* anonymous class */
    public class anonfun.foldRight._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return op$2.apply(y, x);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 op$2;

            public 
            {
                this.op$2 = op$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$addString$1

/* anonymous class */
    public class anonfun.addString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            if(!first$2.elem) goto _L2; else goto _L1
_L1:
            b$2.append(x);
            first$2.elem = false;
            BoxedUnit.UNIT;
              goto _L3
_L2:
            b$2.append(sep$1);
            b$2.append(x);
_L3:
            return;
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef first$2;
        private final StringBuilder b$2;
        private final String sep$1;

            public 
            {
                this.first$2 = first$2;
                this.b$2 = b$2;
                this.sep$1 = sep$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reduceLeft$1

/* anonymous class */
    public class anonfun.reduceLeft._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(first$1.elem)
            {
                acc$1.elem = x;
                first$1.elem = false;
            } else
            {
                acc$1.elem = op$3.apply(acc$1.elem, x);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef first$1;
        private final ObjectRef acc$1;
        private final Function2 op$3;

            public 
            {
                this.first$1 = first$1;
                this.acc$1 = acc$1;
                this.op$3 = op$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reduceRight$1

/* anonymous class */
    public class anonfun.reduceRight._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return op$4.apply(y, x);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 op$4;

            public 
            {
                this.op$4 = op$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$collectFirst$1

/* anonymous class */
    public class anonfun.collectFirst._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(pf$1.isDefinedAt(x))
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(pf$1.apply(x)));
            else
                return;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Object nonLocalReturnKey1$1;
        private final PartialFunction pf$1;

            public 
            {
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                this.pf$1 = pf$1;
                super();
            }
    }

}
