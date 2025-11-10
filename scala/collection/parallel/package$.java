// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.Function0;
import scala.Function1;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.Tuple2;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Set;
import scala.collection.Set$;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ResizableParArrayCombiner;
import scala.collection.parallel.mutable.ResizableParArrayCombiner$;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.util.Properties$;

// Referenced classes of package scala.collection.parallel:
//            ForkJoinTaskSupport, ForkJoinTaskSupport$, ThreadPoolTaskSupport, ThreadPoolTaskSupport$, 
//            ParIterableLike, TaskSupport, FactoryOps, TraversableOps, 
//            ThrowableOps, ParIterable, ParSeq, CompositeThrowable

public final class package$
{

    public int MIN_FOR_COPY()
    {
        return MIN_FOR_COPY;
    }

    public int CHECK_RATE()
    {
        return CHECK_RATE;
    }

    public double SQRT2()
    {
        return SQRT2;
    }

    public int availableProcessors()
    {
        return availableProcessors;
    }

    public int thresholdFromSize(int sz, int parallelismLevel)
    {
        return parallelismLevel <= 1 ? sz : 1 + sz / (8 * parallelismLevel);
    }

    public Nothing$ unsupported()
    {
        throw new UnsupportedOperationException();
    }

    public Nothing$ unsupportedop(String msg)
    {
        throw new UnsupportedOperationException(msg);
    }

    public Nothing$ outofbounds(int idx)
    {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
    }

    public TaskSupport getTaskSupport()
    {
        String vendor;
        return ((TaskSupport) (Properties$.MODULE$.isJavaAtLeast("1.6") ? !(vendor = Properties$.MODULE$.javaVmVendor()).contains("Oracle") && !vendor.contains("Sun") && !vendor.contains("Apple") ? new ThreadPoolTaskSupport(ThreadPoolTaskSupport$.MODULE$.$lessinit$greater$default$1()) : new ForkJoinTaskSupport(ForkJoinTaskSupport$.MODULE$.$lessinit$greater$default$1()) : new ThreadPoolTaskSupport(ThreadPoolTaskSupport$.MODULE$.$lessinit$greater$default$1())));
    }

    public TaskSupport defaultTaskSupport()
    {
        return defaultTaskSupport;
    }

    public Object setTaskSupport(Object c, TaskSupport t)
    {
        if(c instanceof ParIterableLike)
            ((ParIterableLike)c).tasksupport_$eq(t);
        return c;
    }

    public FactoryOps factory2ops(CanBuildFrom bf)
    {
        return new FactoryOps(bf) {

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
                        return $outer.isParallel() ? isbody$2.apply($outer.asParallel()) : notbody.apply();
                    }

                    private final anon._cls4 $outer;
                    private final Function1 isbody$2;

                    public 
                    {
                        if(anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls4.this;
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
;
    }

    public TraversableOps traversable2ops(GenTraversableOnce t)
    {
        return new TraversableOps(t) {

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
                        return $outer.isParallel() ? isbody$1.apply($outer.asParSeq()) : notbody.apply();
                    }

                    private final anon._cls2 $outer;
                    private final Function1 isbody$1;

                    public 
                    {
                        if(anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls2.this;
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
                cb = scala.collection.parallel.mutable.package$.MODULE$.ParArrayCombiner().apply();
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
;
    }

    public ThrowableOps throwable2ops(Throwable self)
    {
        return new ThrowableOps(self) {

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
;
    }

    private package$()
    {
        SQRT2 = scala.math.package$.MODULE$.sqrt(2D);
    }

    public static final package$ MODULE$ = this;
    private final int MIN_FOR_COPY = 512;
    private final int CHECK_RATE = 512;
    private final double SQRT2;
    private final int availableProcessors = Runtime.getRuntime().availableProcessors();
    private final TaskSupport defaultTaskSupport = getTaskSupport();

    static 
    {
        new package$();
    }
}
