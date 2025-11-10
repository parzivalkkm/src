// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapLike.scala

package scala.collection.mutable;

import scala.Function0;
import scala.Function2;
import scala.MatchError;
import scala.Option;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.collection.generic.Shrinkable;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Builder, Cloneable, Map

public interface MapLike
    extends scala.collection.MapLike, Builder, Shrinkable, Cloneable
{

    public abstract Builder newBuilder();

    public abstract Combiner parCombiner();

    public abstract Option put(Object obj, Object obj1);

    public abstract void update(Object obj, Object obj1);

    public abstract MapLike $plus$eq(Tuple2 tuple2);

    public abstract Map updated(Object obj, Object obj1);

    public abstract Map $plus(Tuple2 tuple2);

    public abstract Map $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract Map $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Option remove(Object obj);

    public abstract MapLike $minus$eq(Object obj);

    public abstract Map $minus(Object obj);

    public abstract void clear();

    public abstract Object getOrElseUpdate(Object obj, Function0 function0);

    public abstract MapLike transform(Function2 function2);

    public abstract MapLike retain(Function2 function2);

    public abstract Map clone();

    public abstract Map result();

    public abstract Map $minus(Object obj, Object obj1, Seq seq);

    public abstract Map $minus$minus(GenTraversableOnce gentraversableonce);

    // Unreferenced inner class scala/collection/mutable/MapLike$$anonfun$clear$1

/* anonymous class */
    public class .anonfun.clear._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final MapLike apply(Object key)
        {
            return $outer.$minus$eq(key);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final MapLike $outer;

            public 
            {
                if(MapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MapLike.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/MapLike$$anonfun$retain$1

/* anonymous class */
    public class .anonfun.retain._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 check$ifrefutable$1)
        {
            boolean flag;
            if(check$ifrefutable$1 != null)
                flag = true;
            else
                flag = false;
            return flag;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/MapLike$$anonfun$retain$2

/* anonymous class */
    public class .anonfun.retain._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 x$1)
        {
            if(x$1 != null)
                return !BoxesRunTime.unboxToBoolean(p$1.apply(x$1._1(), x$1._2()));
            else
                throw new MatchError(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function2 p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/MapLike$$anonfun$retain$3

/* anonymous class */
    public class .anonfun.retain._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final MapLike apply(Tuple2 x$2)
        {
            if(x$2 != null)
                return $outer.$minus$eq(x$2._1());
            else
                throw new MatchError(x$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;
        private final MapLike $outer;

            public 
            {
                if(MapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MapLike.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/MapLike$$anonfun$transform$1

/* anonymous class */
    public class .anonfun.transform._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
            {
                $outer.update(x0$1._1(), f$1.apply(x0$1._1(), x0$1._2()));
                return;
            } else
            {
                throw new MatchError(x0$1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply((Tuple2)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MapLike $outer;
        private final Function2 f$1;

            public 
            {
                if(MapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MapLike.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }

}
