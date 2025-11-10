// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterableViewLike.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParRange$;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            ParIterable, Combiner, ParSeq, ParIterableView, 
//            IterableSplitter, ParIterableLike, Task, package$, 
//            TraversableOps, TaskSupport, CombinerFactory, Splitter, 
//            FactoryOps, ParSeq$

public interface ParIterableViewLike
    extends GenIterableView, ParIterable
{
    public class Force
        implements ParIterableLike.Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return ParIterableLike.Accessor.class.split(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return ParIterableLike.StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

        public Throwable throwable()
        {
            return throwable;
        }

        public void throwable_$eq(Throwable x$1)
        {
            throwable = x$1;
        }

        public Object repr()
        {
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq((Combiner)pit().copy2builder(scala$collection$parallel$ParIterableViewLike$Force$$$outer().reuse(prev, cbf.apply(scala$collection$parallel$ParIterableViewLike$Force$$$outer().underlying()))));
        }

        public Force newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableViewLike$Force$$$outer(). new Force(cbf, p);
        }

        public void merge(Force that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Force$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableViewLike$Force$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableViewLike$Force$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Force)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final CanCombineFrom cbf;
        private final IterableSplitter pit;
        private Combiner result;
        public final ParIterableViewLike $outer;
        private volatile Throwable throwable;

        public Force(CanCombineFrom cbf, IterableSplitter pit)
        {
            this.cbf = cbf;
            this.pit = pit;
            if(ParIterableViewLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableViewLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public interface Sliced
        extends scala.collection.GenIterableViewLike.Sliced, Transformed
    {

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Sliced$$$outer();
    }

    public interface Mapped
        extends scala.collection.GenIterableViewLike.Mapped, Transformed
    {

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Mapped$$$outer();
    }

    public interface Forced
        extends scala.collection.GenIterableViewLike.Forced, Transformed
    {

        public abstract ParIterable forcedPar();

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Forced$$$outer();
    }

    public interface Zipped
        extends scala.collection.GenIterableViewLike.Zipped, Transformed
    {

        public abstract ParSeq otherPar();

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Zipped$$$outer();
    }

    public interface Appended
        extends scala.collection.GenIterableViewLike.Appended, Transformed
    {

        public abstract ParIterable restPar();

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Appended$$$outer();
    }

    public interface ZippedAll
        extends scala.collection.GenIterableViewLike.ZippedAll, Transformed
    {

        public abstract ParSeq otherPar();

        public abstract IterableSplitter splitter();

        public abstract IterableView seq();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$ZippedAll$$$outer();
    }

    public interface Transformed
        extends ParIterableView, scala.collection.GenIterableViewLike.Transformed
    {

        public abstract IterableSplitter splitter();

        public abstract IterableSplitter iterator();

        public abstract int size();

        public abstract ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer();
    }

    public abstract class Sliced.class
    {

        public static IterableSplitter splitter(Sliced $this)
        {
            return $this.outer().splitter().slice($this.from(), $this.until());
        }

        public static IterableView seq(Sliced $this)
        {
            return (IterableView)((TraversableViewLike)$this.outer().seq()).slice($this.from(), $this.until());
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Mapped.class
    {

        public static IterableSplitter splitter(Mapped $this)
        {
            return $this.outer().splitter().map($this.mapping());
        }

        public static IterableView seq(Mapped $this)
        {
            return (IterableView)((TraversableViewLike)$this.outer().seq()).map($this.mapping(), Iterable$.MODULE$.canBuildFrom());
        }

        public static void $init$(Mapped mapped)
        {
        }
    }

    public abstract class Forced.class
    {

        public static ParIterable forcedPar(Forced $this)
        {
            return package$.MODULE$.traversable2ops($this.forced()).asParIterable();
        }

        public static IterableSplitter splitter(Forced $this)
        {
            return $this.forcedPar().splitter();
        }

        public static IterableView seq(Forced $this)
        {
            return $this.forcedPar().seq().view();
        }

        public static void $init$(Forced forced)
        {
        }
    }

    public abstract class Zipped.class
    {

        public static ParSeq otherPar(Zipped $this)
        {
            return package$.MODULE$.traversable2ops($this.other()).asParSeq();
        }

        public static IterableSplitter splitter(Zipped $this)
        {
            return $this.outer().splitter().zipParSeq($this.otherPar().splitter());
        }

        public static IterableView seq(Zipped $this)
        {
            return (IterableView)((IterableViewLike)$this.outer().seq()).zip($this.other(), Iterable$.MODULE$.canBuildFrom());
        }

        public static void $init$(Zipped zipped)
        {
        }
    }

    public abstract class Appended.class
    {

        public static ParIterable restPar(Appended $this)
        {
            return package$.MODULE$.traversable2ops($this.rest()).asParIterable();
        }

        public static IterableSplitter splitter(Appended $this)
        {
            return $this.outer().splitter().appendParIterable($this.restPar().splitter());
        }

        public static IterableView seq(Appended $this)
        {
            return (IterableView)((TraversableViewLike)$this.outer().seq()).$plus$plus($this.rest(), Iterable$.MODULE$.canBuildFrom());
        }

        public static void $init$(Appended appended)
        {
        }
    }

    public abstract class ZippedAll.class
    {

        public static ParSeq otherPar(ZippedAll $this)
        {
            return package$.MODULE$.traversable2ops($this.other()).asParSeq();
        }

        public static IterableSplitter splitter(ZippedAll $this)
        {
            return $this.outer().splitter().zipAllParSeq($this.otherPar().splitter(), $this.thisElem(), $this.thatElem());
        }

        public static IterableView seq(ZippedAll $this)
        {
            return (IterableView)((IterableViewLike)$this.outer().seq()).zipAll($this.other(), $this.thisElem(), $this.thatElem(), Iterable$.MODULE$.canBuildFrom());
        }

        public static void $init$(ZippedAll zippedall)
        {
        }
    }

    public abstract class Transformed.class
    {

        public static IterableSplitter iterator(Transformed $this)
        {
            return $this.splitter();
        }

        public static int size(Transformed $this)
        {
            return $this.splitter().remaining();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }


    public abstract void foreach(Function1 function1);

    public abstract Combiner newCombiner();

    public abstract String viewIdentifier();

    public abstract String viewIdString();

    public abstract Parallel underlying();

    public abstract ParSeq thisParSeq();

    public abstract ParIterableView take(int i);

    public abstract ParIterableView drop(int i);

    public abstract Tuple2 splitAt(int i);

    public abstract ParIterableView slice(int i, int j);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract ParIterableView filter(Function1 function1);

    public abstract ParIterableView filterNot(Function1 function1);

    public abstract Tuple2 partition(Function1 function1);

    public abstract ParIterableView takeWhile(Function1 function1);

    public abstract ParIterableView dropWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);

    public abstract Object force(CanBuildFrom canbuildfrom);

    public abstract Transformed newSliced(SliceInterval sliceinterval);

    public abstract Transformed newMapped(Function1 function1);

    public abstract Transformed newForced(Function0 function0);

    public abstract Transformed newAppended(GenTraversable gentraversable);

    public abstract Nothing$ newDroppedWhile(Function1 function1);

    public abstract Nothing$ newTakenWhile(Function1 function1);

    public abstract Nothing$ newFlatMapped(Function1 function1);

    public abstract Nothing$ newFiltered(Function1 function1);

    public abstract Transformed newZipped(GenIterable geniterable);

    public abstract Transformed newZippedAll(GenIterable geniterable, Object obj, Object obj1);

    public abstract Transformed newForcedTryParIterable(Function0 function0);

    public abstract Transformed newAppendedTryParIterable(GenTraversable gentraversable);

    public abstract Transformed newZippedTryParSeq(GenIterable geniterable);

    public abstract Transformed newZippedAllTryParSeq(GenIterable geniterable, Object obj, Object obj1);

    // Unreferenced inner class scala/collection/parallel/ParIterableViewLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements Sliced
    {
            private class class
            {

                public static void foreach(ParIterableViewLike $this, Function1 f)
                {
                    ParIterableLike.class.foreach($this, f);
                }

                public static Combiner newCombiner(ParIterableViewLike $this)
                {
                    throw new UnsupportedOperationException(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd($this), ".newCombiner"));
                }

                public static ParSeq thisParSeq(ParIterableViewLike $this)
                {
                    return ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        $this.iterator()
                    }));
                }

                public static ParIterableView scala$collection$parallel$ParIterableViewLike$$asThis(ParIterableViewLike $this, Transformed xs)
                {
                    return xs;
                }

                public static ParIterableView take(ParIterableViewLike $this, int n)
                {
                    return scala$collection$parallel$ParIterableViewLike$$asThis($this, $this.newSliced(SliceInterval$.MODULE$.apply(0, n)));
                }

                public static ParIterableView drop(ParIterableViewLike $this, int n)
                {
                    return scala$collection$parallel$ParIterableViewLike$$asThis($this, $this.newSliced(SliceInterval$.MODULE$.apply(n, $this.splitter().remaining())));
                }

                public static Tuple2 splitAt(ParIterableViewLike $this, int n)
                {
                    return new Tuple2($this.take(n), $this.drop(n));
                }

                public static ParIterableView slice(ParIterableViewLike $this, int from, int until)
                {
                    return scala$collection$parallel$ParIterableViewLike$$asThis($this, $this.newSliced(SliceInterval$.MODULE$.apply(from, until)));
                }

                public static Object map(ParIterableViewLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.newMapped(f);
                }

                public static Object $plus$plus(ParIterableViewLike $this, GenTraversableOnce xs, CanBuildFrom bf)
                {
                    return $this.newAppendedTryParIterable(xs.toTraversable());
                }

                public static ParIterableView filter(ParIterableViewLike $this, Function1 p)
                {
                    return $this.newForced($this. new Serializable(p) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().filter(p$1);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final Function1 p$1;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.p$1 = p$1;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static ParIterableView filterNot(ParIterableViewLike $this, Function1 p)
                {
                    return $this.newForced($this. new Serializable(p) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().filterNot(p$2);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final Function1 p$2;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.p$2 = p$2;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Tuple2 partition(ParIterableViewLike $this, Function1 p)
                {
                    Tuple2 tuple2_1 = $this.thisParSeq().partition(p);
                    if(tuple2_1 != null)
                    {
                        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                        ParSeq t = (ParSeq)tuple2._1();
                        ParSeq f = (ParSeq)tuple2._2();
                        return new Tuple2($this.newForced($this. new Serializable(t) {

                            public final ParSeq apply()
                            {
                                return t$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final ParSeq t$1;

            public 
            {
                this.t$1 = t$1;
                super();
            }
                        }
), $this.newForced($this. new Serializable(f) {

                            public final ParSeq apply()
                            {
                                return f$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final ParSeq f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
                        }
));
                    } else
                    {
                        throw new MatchError(tuple2_1);
                    }
                }

                public static ParIterableView takeWhile(ParIterableViewLike $this, Function1 p)
                {
                    return $this.newForced($this. new Serializable(p) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().takeWhile(p$3);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final Function1 p$3;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.p$3 = p$3;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static ParIterableView dropWhile(ParIterableViewLike $this, Function1 p)
                {
                    return $this.newForced($this. new Serializable(p) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().dropWhile(p$4);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final Function1 p$4;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.p$4 = p$4;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Tuple2 span(ParIterableViewLike $this, Function1 p)
                {
                    Tuple2 tuple2_1 = $this.thisParSeq().span(p);
                    if(tuple2_1 != null)
                    {
                        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                        ParSeq pref = (ParSeq)tuple2._1();
                        ParSeq suff = (ParSeq)tuple2._2();
                        return new Tuple2($this.newForced($this. new Serializable(pref) {

                            public final ParSeq apply()
                            {
                                return pref$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final ParSeq pref$1;

            public 
            {
                this.pref$1 = pref$1;
                super();
            }
                        }
), $this.newForced($this. new Serializable(suff) {

                            public final ParSeq apply()
                            {
                                return suff$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final ParSeq suff$1;

            public 
            {
                this.suff$1 = suff$1;
                super();
            }
                        }
));
                    } else
                    {
                        throw new MatchError(tuple2_1);
                    }
                }

                public static Object flatMap(ParIterableViewLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.newForced($this. new Serializable(f) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().flatMap(f$2, ParSeq$.MODULE$.canBuildFrom());
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final Function1 f$2;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.f$2 = f$2;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Object zip(ParIterableViewLike $this, GenIterable that, CanBuildFrom bf)
                {
                    return $this.newZippedTryParSeq(that);
                }

                public static Object zipWithIndex(ParIterableViewLike $this, CanBuildFrom bf)
                {
                    return $this.newZipped(ParRange$.MODULE$.apply(0, $this.splitter().remaining(), 1, false));
                }

                public static Object zipAll(ParIterableViewLike $this, GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                {
                    return $this.newZippedAllTryParSeq(that, thisElem, thatElem);
                }

                public static Object force(ParIterableViewLike $this, CanBuildFrom bf)
                {
                    return package$.MODULE$.factory2ops(bf).ifParallel($this. new Serializable() {

                        public final Object apply(CanCombineFrom pbf)
                        {
                            return $outer.tasksupport().executeAndWaitResult($outer.task2ops($outer. new Force(pbf, $outer.splitter())).mapResult(new Serializable() {

                                public final Object apply(Combiner x$3)
                                {
                                    return x$3.result();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply((Combiner)v1);
                                }

                                public static final long serialVersionUID = 0L;

                            }
));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((CanCombineFrom)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(bf) {

                        public final Object apply()
                        {
                            Builder b = bf$1.apply($outer.underlying());
                            b.$plus$plus$eq($outer.iterator());
                            return b.result();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableViewLike $outer;
                        private final CanBuildFrom bf$1;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    this.bf$1 = bf$1;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Transformed newSliced(ParIterableViewLike $this, SliceInterval _endpoints)
                {
                    return $this. new Sliced(_endpoints)     public class .anon._cls1
        implements Sliced
    {;
                }

                public static Transformed newMapped(ParIterableViewLike $this, Function1 f)
                {
                    return $this. new Mapped(f) {

                        public IterableSplitter splitter()
                        {
                            return Mapped.class.splitter(this);
                        }

                        public IterableView seq()
                        {
                            return Mapped.class.seq(this);
                        }

                        public IterableSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public void foreach(Function1 f)
                        {
                            class.foreach(this, f);
                        }

                        public Combiner newCombiner()
                        {
                            return class.newCombiner(this);
                        }

                        public ParSeq thisParSeq()
                        {
                            return class.thisParSeq(this);
                        }

                        public ParIterableView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParIterableView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public ParIterableView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public ParIterableView filter(Function1 p)
                        {
                            return class.filter(this, p);
                        }

                        public ParIterableView filterNot(Function1 p)
                        {
                            return class.filterNot(this, p);
                        }

                        public Tuple2 partition(Function1 p)
                        {
                            return class.partition(this, p);
                        }

                        public ParIterableView takeWhile(Function1 p)
                        {
                            return class.takeWhile(this, p);
                        }

                        public ParIterableView dropWhile(Function1 p)
                        {
                            return class.dropWhile(this, p);
                        }

                        public Tuple2 span(Function1 p)
                        {
                            return class.span(this, p);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.flatMap(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Nothing$ newDroppedWhile(Function1 p)
                        {
                            return class.newDroppedWhile(this, p);
                        }

                        public Nothing$ newTakenWhile(Function1 p)
                        {
                            return class.newTakenWhile(this, p);
                        }

                        public Nothing$ newFlatMapped(Function1 f)
                        {
                            return class.newFlatMapped(this, f);
                        }

                        public Nothing$ newFiltered(Function1 p)
                        {
                            return class.newFiltered(this, p);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newForcedTryParIterable(Function0 xs)
                        {
                            return class.newForcedTryParIterable(this, xs);
                        }

                        public Transformed newAppendedTryParIterable(GenTraversable that)
                        {
                            return class.newAppendedTryParIterable(this, that);
                        }

                        public Transformed newZippedTryParSeq(GenIterable that)
                        {
                            return class.newZippedTryParSeq(this, that);
                        }

                        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
                        {
                            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public String stringPrefix()
                        {
                            return ParIterable.class.stringPrefix(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Mapped.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
                        }

                        public String viewToString()
                        {
                            return scala.collection.GenTraversableViewLike.class.viewToString(this);
                        }

                        public Tuple2 unzip(Function1 asPair)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
                        }

                        public Tuple3 unzip3(Function1 asTriple)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
                        }

                        public GenTraversable flatten(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
                        }

                        public GenTraversable transpose(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public Function1 mapping()
                        {
                            return mapping;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Builder genericBuilder()
                        {
                            return genericBuilder();
                        }

                        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return toMap(ev);
                        }

                        public volatile GenSet toSet()
                        {
                            return toSet();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
                        }

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Parallel par()
                        {
                            return par();
                        }

                        public volatile Object init()
                        {
                            return init();
                        }

                        public volatile Object tail()
                        {
                            return tail();
                        }

                        public volatile Object repr()
                        {
                            return repr();
                        }

                        public volatile Object dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile ParIterable dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile Object takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile ParIterable takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile Object filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile ParIterable filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile Object filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile ParIterable filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile Object take(int n)
                        {
                            return take(n);
                        }

                        public volatile ParIterable take(int n)
                        {
                            return take(n);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile TraversableOnce seq()
                        {
                            return seq();
                        }

                        public volatile Traversable seq()
                        {
                            return seq();
                        }

                        public volatile Iterable seq()
                        {
                            return seq();
                        }

                        private final Function1 mapping;
                        private final ParIterableViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Mapped.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Mapped.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Mapped.class..init.(this);
                    mapping = f$3;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newForced(ParIterableViewLike $this, Function0 xs)
                {
                    return $this. new Forced(xs) {

                        public ParIterable forcedPar()
                        {
                            return Forced.class.forcedPar(this);
                        }

                        public IterableSplitter splitter()
                        {
                            return Forced.class.splitter(this);
                        }

                        public IterableView seq()
                        {
                            return Forced.class.seq(this);
                        }

                        public IterableSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public void foreach(Function1 f)
                        {
                            class.foreach(this, f);
                        }

                        public Combiner newCombiner()
                        {
                            return class.newCombiner(this);
                        }

                        public ParSeq thisParSeq()
                        {
                            return class.thisParSeq(this);
                        }

                        public ParIterableView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParIterableView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public ParIterableView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public ParIterableView filter(Function1 p)
                        {
                            return class.filter(this, p);
                        }

                        public ParIterableView filterNot(Function1 p)
                        {
                            return class.filterNot(this, p);
                        }

                        public Tuple2 partition(Function1 p)
                        {
                            return class.partition(this, p);
                        }

                        public ParIterableView takeWhile(Function1 p)
                        {
                            return class.takeWhile(this, p);
                        }

                        public ParIterableView dropWhile(Function1 p)
                        {
                            return class.dropWhile(this, p);
                        }

                        public Tuple2 span(Function1 p)
                        {
                            return class.span(this, p);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.flatMap(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Nothing$ newDroppedWhile(Function1 p)
                        {
                            return class.newDroppedWhile(this, p);
                        }

                        public Nothing$ newTakenWhile(Function1 p)
                        {
                            return class.newTakenWhile(this, p);
                        }

                        public Nothing$ newFlatMapped(Function1 f)
                        {
                            return class.newFlatMapped(this, f);
                        }

                        public Nothing$ newFiltered(Function1 p)
                        {
                            return class.newFiltered(this, p);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newForcedTryParIterable(Function0 xs)
                        {
                            return class.newForcedTryParIterable(this, xs);
                        }

                        public Transformed newAppendedTryParIterable(GenTraversable that)
                        {
                            return class.newAppendedTryParIterable(this, that);
                        }

                        public Transformed newZippedTryParSeq(GenIterable that)
                        {
                            return class.newZippedTryParSeq(this, that);
                        }

                        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
                        {
                            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public String stringPrefix()
                        {
                            return ParIterable.class.stringPrefix(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Forced.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
                        }

                        public String viewToString()
                        {
                            return scala.collection.GenTraversableViewLike.class.viewToString(this);
                        }

                        public Tuple2 unzip(Function1 asPair)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
                        }

                        public Tuple3 unzip3(Function1 asTriple)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
                        }

                        public GenTraversable flatten(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
                        }

                        public GenTraversable transpose(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public GenSeq forced()
                        {
                            return forced;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Builder genericBuilder()
                        {
                            return genericBuilder();
                        }

                        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return toMap(ev);
                        }

                        public volatile GenSet toSet()
                        {
                            return toSet();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
                        }

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Parallel par()
                        {
                            return par();
                        }

                        public volatile Object init()
                        {
                            return init();
                        }

                        public volatile Object tail()
                        {
                            return tail();
                        }

                        public volatile Object repr()
                        {
                            return repr();
                        }

                        public volatile Object dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile ParIterable dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile Object takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile ParIterable takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile Object filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile ParIterable filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile Object filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile ParIterable filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile Object take(int n)
                        {
                            return take(n);
                        }

                        public volatile ParIterable take(int n)
                        {
                            return take(n);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile TraversableOnce seq()
                        {
                            return seq();
                        }

                        public volatile Traversable seq()
                        {
                            return seq();
                        }

                        public volatile Iterable seq()
                        {
                            return seq();
                        }

                        private final GenSeq forced;
                        private final ParIterableViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Forced.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Forced.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Forced.class..init.(this);
                    forced = (GenSeq)xs$1.apply();
                    return;
                }
            }
                    }
;
                }

                public static Transformed newAppended(ParIterableViewLike $this, GenTraversable that)
                {
                    return $this. new Appended(that) {

                        public ParIterable restPar()
                        {
                            return Appended.class.restPar(this);
                        }

                        public IterableSplitter splitter()
                        {
                            return Appended.class.splitter(this);
                        }

                        public IterableView seq()
                        {
                            return Appended.class.seq(this);
                        }

                        public IterableSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public void foreach(Function1 f)
                        {
                            class.foreach(this, f);
                        }

                        public Combiner newCombiner()
                        {
                            return class.newCombiner(this);
                        }

                        public ParSeq thisParSeq()
                        {
                            return class.thisParSeq(this);
                        }

                        public ParIterableView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParIterableView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public ParIterableView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public ParIterableView filter(Function1 p)
                        {
                            return class.filter(this, p);
                        }

                        public ParIterableView filterNot(Function1 p)
                        {
                            return class.filterNot(this, p);
                        }

                        public Tuple2 partition(Function1 p)
                        {
                            return class.partition(this, p);
                        }

                        public ParIterableView takeWhile(Function1 p)
                        {
                            return class.takeWhile(this, p);
                        }

                        public ParIterableView dropWhile(Function1 p)
                        {
                            return class.dropWhile(this, p);
                        }

                        public Tuple2 span(Function1 p)
                        {
                            return class.span(this, p);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.flatMap(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Nothing$ newDroppedWhile(Function1 p)
                        {
                            return class.newDroppedWhile(this, p);
                        }

                        public Nothing$ newTakenWhile(Function1 p)
                        {
                            return class.newTakenWhile(this, p);
                        }

                        public Nothing$ newFlatMapped(Function1 f)
                        {
                            return class.newFlatMapped(this, f);
                        }

                        public Nothing$ newFiltered(Function1 p)
                        {
                            return class.newFiltered(this, p);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newForcedTryParIterable(Function0 xs)
                        {
                            return class.newForcedTryParIterable(this, xs);
                        }

                        public Transformed newAppendedTryParIterable(GenTraversable that)
                        {
                            return class.newAppendedTryParIterable(this, that);
                        }

                        public Transformed newZippedTryParSeq(GenIterable that)
                        {
                            return class.newZippedTryParSeq(this, that);
                        }

                        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
                        {
                            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public String stringPrefix()
                        {
                            return ParIterable.class.stringPrefix(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Appended.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
                        }

                        public String viewToString()
                        {
                            return scala.collection.GenTraversableViewLike.class.viewToString(this);
                        }

                        public Tuple2 unzip(Function1 asPair)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
                        }

                        public Tuple3 unzip3(Function1 asTriple)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
                        }

                        public GenTraversable flatten(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
                        }

                        public GenTraversable transpose(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public GenTraversable rest()
                        {
                            return rest;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Builder genericBuilder()
                        {
                            return genericBuilder();
                        }

                        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return toMap(ev);
                        }

                        public volatile GenSet toSet()
                        {
                            return toSet();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
                        }

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Parallel par()
                        {
                            return par();
                        }

                        public volatile Object init()
                        {
                            return init();
                        }

                        public volatile Object tail()
                        {
                            return tail();
                        }

                        public volatile Object repr()
                        {
                            return repr();
                        }

                        public volatile Object dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile ParIterable dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile Object takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile ParIterable takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile Object filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile ParIterable filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile Object filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile ParIterable filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile Object take(int n)
                        {
                            return take(n);
                        }

                        public volatile ParIterable take(int n)
                        {
                            return take(n);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile TraversableOnce seq()
                        {
                            return seq();
                        }

                        public volatile Traversable seq()
                        {
                            return seq();
                        }

                        public volatile Iterable seq()
                        {
                            return seq();
                        }

                        private final GenTraversable rest;
                        private final ParIterableViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Appended.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Appended.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Appended.class..init.(this);
                    rest = that$1;
                    return;
                }
            }
                    }
;
                }

                public static Nothing$ newDroppedWhile(ParIterableViewLike $this, Function1 p)
                {
                    return package$.MODULE$.unsupported();
                }

                public static Nothing$ newTakenWhile(ParIterableViewLike $this, Function1 p)
                {
                    return package$.MODULE$.unsupported();
                }

                public static Nothing$ newFlatMapped(ParIterableViewLike $this, Function1 f)
                {
                    return package$.MODULE$.unsupported();
                }

                public static Nothing$ newFiltered(ParIterableViewLike $this, Function1 p)
                {
                    return package$.MODULE$.unsupported();
                }

                public static Transformed newZipped(ParIterableViewLike $this, GenIterable that)
                {
                    return $this. new Zipped(that) {

                        public ParSeq otherPar()
                        {
                            return Zipped.class.otherPar(this);
                        }

                        public IterableSplitter splitter()
                        {
                            return Zipped.class.splitter(this);
                        }

                        public IterableView seq()
                        {
                            return Zipped.class.seq(this);
                        }

                        public IterableSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public void foreach(Function1 f)
                        {
                            class.foreach(this, f);
                        }

                        public Combiner newCombiner()
                        {
                            return class.newCombiner(this);
                        }

                        public ParSeq thisParSeq()
                        {
                            return class.thisParSeq(this);
                        }

                        public ParIterableView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParIterableView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public ParIterableView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public ParIterableView filter(Function1 p)
                        {
                            return class.filter(this, p);
                        }

                        public ParIterableView filterNot(Function1 p)
                        {
                            return class.filterNot(this, p);
                        }

                        public Tuple2 partition(Function1 p)
                        {
                            return class.partition(this, p);
                        }

                        public ParIterableView takeWhile(Function1 p)
                        {
                            return class.takeWhile(this, p);
                        }

                        public ParIterableView dropWhile(Function1 p)
                        {
                            return class.dropWhile(this, p);
                        }

                        public Tuple2 span(Function1 p)
                        {
                            return class.span(this, p);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.flatMap(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Nothing$ newDroppedWhile(Function1 p)
                        {
                            return class.newDroppedWhile(this, p);
                        }

                        public Nothing$ newTakenWhile(Function1 p)
                        {
                            return class.newTakenWhile(this, p);
                        }

                        public Nothing$ newFlatMapped(Function1 f)
                        {
                            return class.newFlatMapped(this, f);
                        }

                        public Nothing$ newFiltered(Function1 p)
                        {
                            return class.newFiltered(this, p);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newForcedTryParIterable(Function0 xs)
                        {
                            return class.newForcedTryParIterable(this, xs);
                        }

                        public Transformed newAppendedTryParIterable(GenTraversable that)
                        {
                            return class.newAppendedTryParIterable(this, that);
                        }

                        public Transformed newZippedTryParSeq(GenIterable that)
                        {
                            return class.newZippedTryParSeq(this, that);
                        }

                        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
                        {
                            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public String stringPrefix()
                        {
                            return ParIterable.class.stringPrefix(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenIterableViewLike.Zipped.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
                        }

                        public String viewToString()
                        {
                            return scala.collection.GenTraversableViewLike.class.viewToString(this);
                        }

                        public Tuple2 unzip(Function1 asPair)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
                        }

                        public Tuple3 unzip3(Function1 asTriple)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
                        }

                        public GenTraversable flatten(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
                        }

                        public GenTraversable transpose(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public GenIterable other()
                        {
                            return other;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Builder genericBuilder()
                        {
                            return genericBuilder();
                        }

                        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return toMap(ev);
                        }

                        public volatile GenSet toSet()
                        {
                            return toSet();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
                        }

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Parallel par()
                        {
                            return par();
                        }

                        public volatile Object init()
                        {
                            return init();
                        }

                        public volatile Object tail()
                        {
                            return tail();
                        }

                        public volatile Object repr()
                        {
                            return repr();
                        }

                        public volatile Object dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile ParIterable dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile Object takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile ParIterable takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile Object filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile ParIterable filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile Object filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile ParIterable filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile Object take(int n)
                        {
                            return take(n);
                        }

                        public volatile ParIterable take(int n)
                        {
                            return take(n);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile TraversableOnce seq()
                        {
                            return seq();
                        }

                        public volatile Traversable seq()
                        {
                            return seq();
                        }

                        public volatile Iterable seq()
                        {
                            return seq();
                        }

                        private final GenIterable other;
                        private final ParIterableViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Zipped.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Zipped.class..init.(this);
                    other = that$2;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newZippedAll(ParIterableViewLike $this, GenIterable that, Object _thisElem, Object _thatElem)
                {
                    return $this. new ZippedAll(that, _thisElem, _thatElem) {

                        public ParSeq otherPar()
                        {
                            return ZippedAll.class.otherPar(this);
                        }

                        public IterableSplitter splitter()
                        {
                            return ZippedAll.class.splitter(this);
                        }

                        public IterableView seq()
                        {
                            return ZippedAll.class.seq(this);
                        }

                        public IterableSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public void foreach(Function1 f)
                        {
                            class.foreach(this, f);
                        }

                        public Combiner newCombiner()
                        {
                            return class.newCombiner(this);
                        }

                        public ParSeq thisParSeq()
                        {
                            return class.thisParSeq(this);
                        }

                        public ParIterableView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParIterableView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public ParIterableView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public ParIterableView filter(Function1 p)
                        {
                            return class.filter(this, p);
                        }

                        public ParIterableView filterNot(Function1 p)
                        {
                            return class.filterNot(this, p);
                        }

                        public Tuple2 partition(Function1 p)
                        {
                            return class.partition(this, p);
                        }

                        public ParIterableView takeWhile(Function1 p)
                        {
                            return class.takeWhile(this, p);
                        }

                        public ParIterableView dropWhile(Function1 p)
                        {
                            return class.dropWhile(this, p);
                        }

                        public Tuple2 span(Function1 p)
                        {
                            return class.span(this, p);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.flatMap(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Nothing$ newDroppedWhile(Function1 p)
                        {
                            return class.newDroppedWhile(this, p);
                        }

                        public Nothing$ newTakenWhile(Function1 p)
                        {
                            return class.newTakenWhile(this, p);
                        }

                        public Nothing$ newFlatMapped(Function1 f)
                        {
                            return class.newFlatMapped(this, f);
                        }

                        public Nothing$ newFiltered(Function1 p)
                        {
                            return class.newFiltered(this, p);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newForcedTryParIterable(Function0 xs)
                        {
                            return class.newForcedTryParIterable(this, xs);
                        }

                        public Transformed newAppendedTryParIterable(GenTraversable that)
                        {
                            return class.newAppendedTryParIterable(this, that);
                        }

                        public Transformed newZippedTryParSeq(GenIterable that)
                        {
                            return class.newZippedTryParSeq(this, that);
                        }

                        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
                        {
                            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public String stringPrefix()
                        {
                            return ParIterable.class.stringPrefix(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenIterableViewLike.ZippedAll.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
                        }

                        public String viewToString()
                        {
                            return scala.collection.GenTraversableViewLike.class.viewToString(this);
                        }

                        public Tuple2 unzip(Function1 asPair)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
                        }

                        public Tuple3 unzip3(Function1 asTriple)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
                        }

                        public GenTraversable flatten(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
                        }

                        public GenTraversable transpose(Function1 asTraversable)
                        {
                            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public GenIterable other()
                        {
                            return other;
                        }

                        public Object thisElem()
                        {
                            return thisElem;
                        }

                        public Object thatElem()
                        {
                            return thatElem;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Builder genericBuilder()
                        {
                            return genericBuilder();
                        }

                        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return toMap(ev);
                        }

                        public volatile GenSet toSet()
                        {
                            return toSet();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
                        }

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Parallel par()
                        {
                            return par();
                        }

                        public volatile Object init()
                        {
                            return init();
                        }

                        public volatile Object tail()
                        {
                            return tail();
                        }

                        public volatile Object repr()
                        {
                            return repr();
                        }

                        public volatile Object dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile ParIterable dropWhile(Function1 pred)
                        {
                            return dropWhile(pred);
                        }

                        public volatile Object takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile ParIterable takeWhile(Function1 pred)
                        {
                            return takeWhile(pred);
                        }

                        public volatile Object filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile ParIterable filterNot(Function1 pred)
                        {
                            return filterNot(pred);
                        }

                        public volatile Object filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile ParIterable filter(Function1 pred)
                        {
                            return filter(pred);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile Object take(int n)
                        {
                            return take(n);
                        }

                        public volatile ParIterable take(int n)
                        {
                            return take(n);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile TraversableOnce seq()
                        {
                            return seq();
                        }

                        public volatile Traversable seq()
                        {
                            return seq();
                        }

                        public volatile Iterable seq()
                        {
                            return seq();
                        }

                        private final GenIterable other;
                        private final Object thisElem;
                        private final Object thatElem;
                        private final ParIterableViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.ZippedAll.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    ZippedAll.class..init.(this);
                    other = that$3;
                    thisElem = _thisElem$1;
                    thatElem = _thatElem$1;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newForcedTryParIterable(ParIterableViewLike $this, Function0 xs)
                {
                    return package$.MODULE$.traversable2ops((GenTraversableOnce)xs.apply()).isParIterable() ? $this.newForced(xs) : $this.newForced($this. new Serializable(xs) {

                        public final ParArray apply()
                        {
                            return ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                                (GenTraversableOnce)xs$2.apply()
                            }));
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final Function0 xs$2;

            public 
            {
                this.xs$2 = xs$2;
                super();
            }
                    }
);
                }

                public static Transformed newAppendedTryParIterable(ParIterableViewLike $this, GenTraversable that)
                {
                    return package$.MODULE$.traversable2ops(that).isParIterable() ? $this.newAppended(that) : $this.newAppended(ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        that
                    })));
                }

                public static Transformed newZippedTryParSeq(ParIterableViewLike $this, GenIterable that)
                {
                    return package$.MODULE$.traversable2ops(that).isParSeq() ? $this.newZipped(that) : $this.newZipped(ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        that
                    })));
                }

                public static Transformed newZippedAllTryParSeq(ParIterableViewLike $this, GenIterable that, Object thisElem, Object thatElem)
                {
                    return package$.MODULE$.traversable2ops(that).isParSeq() ? $this.newZippedAll(that, thisElem, thatElem) : $this.newZippedAll(ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        that
                    })), thisElem, thatElem);
                }

                public static void $init$(ParIterableViewLike pariterableviewlike)
                {
                }
            }


        public IterableSplitter splitter()
        {
            return Sliced.class.splitter(this);
        }

        public IterableView seq()
        {
            return Sliced.class.seq(this);
        }

        public IterableSplitter iterator()
        {
            return Transformed.class.iterator(this);
        }

        public int size()
        {
            return Transformed.class.size(this);
        }

        public void foreach(Function1 f)
        {
            class.foreach(this, f);
        }

        public Combiner newCombiner()
        {
            return class.newCombiner(this);
        }

        public ParSeq thisParSeq()
        {
            return class.thisParSeq(this);
        }

        public ParIterableView take(int n)
        {
            return class.take(this, n);
        }

        public ParIterableView drop(int n)
        {
            return class.drop(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return class.splitAt(this, n);
        }

        public ParIterableView slice(int from, int until)
        {
            return class.slice(this, from, until);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return class.map(this, f, bf);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return class..plus.plus(this, xs, bf);
        }

        public ParIterableView filter(Function1 p)
        {
            return class.filter(this, p);
        }

        public ParIterableView filterNot(Function1 p)
        {
            return class.filterNot(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return class.partition(this, p);
        }

        public ParIterableView takeWhile(Function1 p)
        {
            return class.takeWhile(this, p);
        }

        public ParIterableView dropWhile(Function1 p)
        {
            return class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return class.span(this, p);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return class.flatMap(this, f, bf);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object force(CanBuildFrom bf)
        {
            return class.force(this, bf);
        }

        public Transformed newSliced(SliceInterval _endpoints)
        {
            return class.newSliced(this, _endpoints);
        }

        public Transformed newMapped(Function1 f)
        {
            return class.newMapped(this, f);
        }

        public Transformed newForced(Function0 xs)
        {
            return class.newForced(this, xs);
        }

        public Transformed newAppended(GenTraversable that)
        {
            return class.newAppended(this, that);
        }

        public Nothing$ newDroppedWhile(Function1 p)
        {
            return class.newDroppedWhile(this, p);
        }

        public Nothing$ newTakenWhile(Function1 p)
        {
            return class.newTakenWhile(this, p);
        }

        public Nothing$ newFlatMapped(Function1 f)
        {
            return class.newFlatMapped(this, f);
        }

        public Nothing$ newFiltered(Function1 p)
        {
            return class.newFiltered(this, p);
        }

        public Transformed newZipped(GenIterable that)
        {
            return class.newZipped(this, that);
        }

        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public Transformed newForcedTryParIterable(Function0 xs)
        {
            return class.newForcedTryParIterable(this, xs);
        }

        public Transformed newAppendedTryParIterable(GenTraversable that)
        {
            return class.newAppendedTryParIterable(this, that);
        }

        public Transformed newZippedTryParSeq(GenIterable that)
        {
            return class.newZippedTryParSeq(this, that);
        }

        public Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
        {
            return class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
        }

        public GenericCompanion companion()
        {
            return ParIterable.class.companion(this);
        }

        public String stringPrefix()
        {
            return ParIterable.class.stringPrefix(this);
        }

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ParIterableLike.ScanNode. ScanNode$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            ParIterableLike.class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return ParIterableLike.class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            ParIterableLike.class.tasksupport_$eq(this, ts);
        }

        public ParIterable repr()
        {
            return ParIterableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return ParIterableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return ParIterableLike.class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return ParIterableLike.class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return ParIterableLike.class.nonEmpty(this);
        }

        public Object head()
        {
            return ParIterableLike.class.head(this);
        }

        public Option headOption()
        {
            return ParIterableLike.class.headOption(this);
        }

        public ParIterable tail()
        {
            return ParIterableLike.class.tail(this);
        }

        public Object last()
        {
            return ParIterableLike.class.last(this);
        }

        public Option lastOption()
        {
            return ParIterableLike.class.lastOption(this);
        }

        public ParIterable init()
        {
            return ParIterableLike.class.init(this);
        }

        public ParIterable par()
        {
            return ParIterableLike.class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return ParIterableLike.class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return ParIterableLike.class.reuse(this, oldc, newc);
        }

        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
        {
            return ParIterableLike.class.task2ops(this, tsk);
        }

        public ParIterableLike.NonDivisible wrap(Function0 body)
        {
            return ParIterableLike.class.wrap(this, body);
        }

        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return ParIterableLike.class.delegatedSignalling2ops(this, it);
        }

        public ParIterableLike.BuilderOps builder2ops(Builder cb)
        {
            return ParIterableLike.class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return ParIterableLike.class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return ParIterableLike.class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return ParIterableLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return ParIterableLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return ParIterableLike.class.mkString(this);
        }

        public String toString()
        {
            return ParIterableLike.class.toString(this);
        }

        public boolean canEqual(Object other)
        {
            return ParIterableLike.class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return ParIterableLike.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return ParIterableLike.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return ParIterableLike.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return ParIterableLike.class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return ParIterableLike.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return ParIterableLike.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return ParIterableLike.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return ParIterableLike.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return ParIterableLike.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return ParIterableLike.class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return ParIterableLike.class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return ParIterableLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return ParIterableLike.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return ParIterableLike.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return ParIterableLike.class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.minBy(this, f, cmp);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return ParIterableLike.class.collect(this, pf, bf);
        }

        public boolean forall(Function1 pred)
        {
            return ParIterableLike.class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return ParIterableLike.class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return ParIterableLike.class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return ParIterableLike.class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return ParIterableLike.class.combinerFactory(this, cbf);
        }

        public ParMap groupBy(Function1 f)
        {
            return ParIterableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanRight(this, z, op, bf);
        }

        public void copyToArray(Object xs)
        {
            ParIterableLike.class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            ParIterableLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ParIterableLike.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return ParIterableLike.class.sameElements(this, that);
        }

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
        }

        public ParIterableView view()
        {
            return ParIterableLike.class.view(this);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return ParIterableLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return ParIterableLike.class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return ParIterableLike.class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return ParIterableLike.class.toStream(this);
        }

        public Iterator toIterator()
        {
            return ParIterableLike.class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return ParIterableLike.class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return ParIterableLike.class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return ParIterableLike.class.toIterable(this);
        }

        public ParSeq toSeq()
        {
            return ParIterableLike.class.toSeq(this);
        }

        public ParSet toSet()
        {
            return ParIterableLike.class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return ParIterableLike.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return ParIterableLike.class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return ParIterableLike.class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return ParIterableLike.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return ParIterableLike.class.$colon$bslash(this, z, op);
        }

        public String debugInformation()
        {
            return ParIterableLike.class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return ParIterableLike.class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return ParIterableLike.class.debugBuffer(this);
        }

        public void debugclear()
        {
            ParIterableLike.class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return ParIterableLike.class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            ParIterableLike.class.printDebugBuffer(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
        }

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
        }

        public int from()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.from(this);
        }

        public int until()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.until(this);
        }

        public final String viewIdentifier()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.viewIdentifier(this);
        }

        private Object underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public final String viewIdString()
        {
            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
        }

        public String viewToString()
        {
            return scala.collection.GenTraversableViewLike.class.viewToString(this);
        }

        public Tuple2 unzip(Function1 asPair)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
        }

        public Tuple3 unzip3(Function1 asTriple)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
        }

        public GenTraversable flatten(Function1 asTraversable)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
        }

        public GenTraversable transpose(Function1 asTraversable)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
        }

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public SliceInterval endpoints()
        {
            return endpoints;
        }

        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public volatile Parallel underlying()
        {
            return (Parallel)underlying();
        }

        public volatile Builder genericBuilder()
        {
            return genericBuilder();
        }

        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
        {
            return toMap(ev);
        }

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile Object tail()
        {
            return tail();
        }

        public volatile Object repr()
        {
            return repr();
        }

        public volatile Object dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile ParIterable dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile Object takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile ParIterable takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile Object filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile ParIterable filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile Object filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile ParIterable filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile Object slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterable slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterable drop(int n)
        {
            return drop(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile ParIterable take(int n)
        {
            return take(n);
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public volatile Splitter iterator()
        {
            return iterator();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile Iterable seq()
        {
            return seq();
        }

        private final SliceInterval endpoints;
        private final ParIterableViewLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private final Object underlying;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
        private volatile boolean bitmap$0;

            public 
            {
                if(ParIterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableViewLike.this;
                    endpoints = _endpoints$1;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Sliced.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Sliced.class..init.(this);
                    return;
                }
            }
    }

}
