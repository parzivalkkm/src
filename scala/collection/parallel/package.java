// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ResizableParArrayCombiner;
import scala.collection.parallel.mutable.ResizableParArrayCombiner$;
import scala.collection.parallel.mutable.package$;

// Referenced classes of package scala.collection.parallel:
//            package$, ThrowableOps, TraversableOps, FactoryOps, 
//            TaskSupport, ParIterable, ParSeq, CompositeThrowable

public final class package
{

    public static ThrowableOps throwable2ops(Throwable throwable)
    {
        return package$.MODULE$.throwable2ops(throwable);
    }

    public static TraversableOps traversable2ops(GenTraversableOnce gentraversableonce)
    {
        return package$.MODULE$.traversable2ops(gentraversableonce);
    }

    public static FactoryOps factory2ops(CanBuildFrom canbuildfrom)
    {
        return package$.MODULE$.factory2ops(canbuildfrom);
    }

    public static Object setTaskSupport(Object obj, TaskSupport tasksupport)
    {
        return package$.MODULE$.setTaskSupport(obj, tasksupport);
    }

    public static TaskSupport defaultTaskSupport()
    {
        return package$.MODULE$.defaultTaskSupport();
    }

    public static int thresholdFromSize(int i, int j)
    {
        return package$.MODULE$.thresholdFromSize(i, j);
    }

    public static int availableProcessors()
    {
        return package$.MODULE$.availableProcessors();
    }

    public static double SQRT2()
    {
        return package$.MODULE$.SQRT2();
    }

    public static int CHECK_RATE()
    {
        return package$.MODULE$.CHECK_RATE();
    }

    public static int MIN_FOR_COPY()
    {
        return package$.MODULE$.MIN_FOR_COPY();
    }

    // Unreferenced inner class scala/collection/parallel/package$$anon$4

/* anonymous class */
    public static class .anon._cls4
        implements FactoryOps
    {

        public boolean isParallel()
        {
            return bf$1 instanceof Parallel;
        }

        public CanCombineFrom asParallel()
        {
            return (CanCombineFrom)bf$1;
        }

        public FactoryOps.Otherwise ifParallel(Function1 isbody)
        {
            return new FactoryOps.Otherwise(isbody) {

                public Object otherwise(Function0 notbody)
                {
    public static class .anon._cls4
        implements FactoryOps
    {

        public boolean isParallel()
        {
            return bf$1 instanceof Parallel;
        }

        public CanCombineFrom asParallel()
        {
            return (CanCombineFrom)bf$1;
        }

        public FactoryOps.Otherwise ifParallel(Function1 isbody)
        {
            return new FactoryOps.Otherwise(isbody)                     return $outer.isParallel() ? isbody$2.apply($outer.asParallel()) : notbody.apply();
                }

                private final .anon._cls4 $outer;
                private final Function1 isbody$2;

                    public 
                    {
                        if(.anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls4.this;
                            this.isbody$2 = isbody$2;
                            super();
                            return;
                        }
                    }
            }
;
        }

        private final CanBuildFrom bf$1;

            public 
            {
                this.bf$1 = bf$1;
                super();
                FactoryOps.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/package$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements TraversableOps
    {

        public boolean isParallel()
        {
            return t$1 instanceof Parallel;
        }

        public boolean isParIterable()
        {
            return t$1 instanceof ParIterable;
        }

        public ParIterable asParIterable()
        {
            return (ParIterable)t$1;
        }

        public boolean isParSeq()
        {
            return t$1 instanceof ParSeq;
        }

        public ParSeq asParSeq()
        {
            return (ParSeq)t$1;
        }

        public TraversableOps.Otherwise ifParSeq(Function1 isbody)
        {
            return new TraversableOps.Otherwise(isbody) {

                public Object otherwise(Function0 notbody)
                {
    public static class .anon._cls2
        implements TraversableOps
    {

        public boolean isParallel()
        {
            return t$1 instanceof Parallel;
        }

        public boolean isParIterable()
        {
            return t$1 instanceof ParIterable;
        }

        public ParIterable asParIterable()
        {
            return (ParIterable)t$1;
        }

        public boolean isParSeq()
        {
            return t$1 instanceof ParSeq;
        }

        public ParSeq asParSeq()
        {
            return (ParSeq)t$1;
        }

        public TraversableOps.Otherwise ifParSeq(Function1 isbody)
        {
            return new TraversableOps.Otherwise(isbody)                     return $outer.isParallel() ? isbody$1.apply($outer.asParSeq()) : notbody.apply();
                }

                private final .anon._cls2 $outer;
                private final Function1 isbody$1;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            this.isbody$1 = isbody$1;
                            super();
                            return;
                        }
                    }
            }
;
        }

        public ParArray toParArray()
        {
            if(!(t$1 instanceof ParArray)) goto _L2; else goto _L1
_L1:
            (ParArray)t$1;
              goto _L3
_L2:
            ResizableParArrayCombiner cb;
            Iterator it = t$1.toIterator();
            cb = package$.MODULE$.ParArrayCombiner().apply();
            for(; it.hasNext(); cb.$plus$eq(it.next()));
            (ParArray)cb.result();
_L3:
            return;
        }

        private final GenTraversableOnce t$1;

            public 
            {
                this.t$1 = t$1;
                super();
                TraversableOps.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/package$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ThrowableOps
    {

        public Throwable alongWith(Throwable that)
        {
            CompositeThrowable compositethrowable2;
label0:
            {
                Tuple2 tuple2 = new Tuple2(self$1, that);
                if(tuple2 != null && (tuple2._1() instanceof CompositeThrowable))
                {
                    CompositeThrowable compositethrowable = (CompositeThrowable)tuple2._1();
                    if(tuple2._2() instanceof CompositeThrowable)
                    {
                        CompositeThrowable compositethrowable1 = (CompositeThrowable)tuple2._2();
                        compositethrowable2 = new CompositeThrowable(compositethrowable.throwables().$plus$plus(compositethrowable1.throwables()));
                        break label0;
                    }
                }
                if(tuple2 != null && (tuple2._1() instanceof CompositeThrowable))
                {
                    CompositeThrowable compositethrowable3 = (CompositeThrowable)tuple2._1();
                    compositethrowable2 = new CompositeThrowable(compositethrowable3.throwables().$plus(that));
                } else
                if(tuple2 != null && (tuple2._2() instanceof CompositeThrowable))
                {
                    CompositeThrowable compositethrowable4 = (CompositeThrowable)tuple2._2();
                    compositethrowable2 = new CompositeThrowable(compositethrowable4.throwables().$plus(self$1));
                } else
                {
                    compositethrowable2 = new CompositeThrowable((Set)Set$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Throwable[] {
                        self$1, that
                    }))));
                }
            }
            return compositethrowable2;
        }

        private final Throwable self$1;

            public 
            {
                this.self$1 = self$1;
                super();
            }
    }

}
