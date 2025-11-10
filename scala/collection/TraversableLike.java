// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableLike.scala

package scala.collection;

import java.util.NoSuchElementException;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.HasNewBuilder;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.immutable.Map;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.Map$;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.WrappedArray;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParIterable$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.math.package$;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BooleanRef;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.Nothing$;
import scala.runtime.ObjectRef;
import scala.runtime.RichInt$;
import scala.runtime.ScalaRunTime$;
import scala.util.control.Breaks;

// Referenced classes of package scala.collection:
//            TraversableOnce, GenTraversableLike, Traversable, GenTraversableOnce, 
//            Iterator, TraversableView, TraversableViewLike, GenTraversable, 
//            Seq, Parallel, Iterable, GenMap, 
//            GenSet, GenSeq, GenIterable, Traversable$, 
//            IndexedSeqLike, package$, SeqLike, IterableLike, 
//            Iterator$, AbstractIterator

public interface TraversableLike
    extends HasNewBuilder, FilterMonadic, TraversableOnce, GenTraversableLike
{
    public class WithFilter
        implements FilterMonadic
    {

        public Object map(Function1 f, CanBuildFrom bf)
        {
            Builder b = bf.apply(scala$collection$TraversableLike$WithFilter$$$outer().repr());
            scala$collection$TraversableLike$WithFilter$$$outer().foreach(new Serializable(f, b) {

                public final Object apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) ? b$12.$plus$eq(f$1.apply(x)) : BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final WithFilter $outer;
                private final Function1 f$1;
                private final Builder b$12;

                public 
                {
                    if(WithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithFilter.this;
                        this.f$1 = f$1;
                        this.b$12 = b$12;
                        super();
                        return;
                    }
                }
            }
);
            return b.result();
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            Builder b = bf.apply(scala$collection$TraversableLike$WithFilter$$$outer().repr());
            scala$collection$TraversableLike$WithFilter$$$outer().foreach(new Serializable(f, b) {

                public final Object apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) ? b$13.$plus$plus$eq(((GenTraversableOnce)f$2.apply(x)).seq()) : BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final WithFilter $outer;
                private final Function1 f$2;
                private final Builder b$13;

                public 
                {
                    if(WithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithFilter.this;
                        this.f$2 = f$2;
                        this.b$13 = b$13;
                        super();
                        return;
                    }
                }
            }
);
            return b.result();
        }

        public void foreach(Function1 f)
        {
            scala$collection$TraversableLike$WithFilter$$$outer().foreach(new Serializable(f) {

                public final Object apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) ? f$3.apply(x) : BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final WithFilter $outer;
                private final Function1 f$3;

                public 
                {
                    if(WithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithFilter.this;
                        this.f$3 = f$3;
                        super();
                        return;
                    }
                }
            }
);
        }

        public WithFilter withFilter(Function1 q)
        {
            return scala$collection$TraversableLike$WithFilter$$$outer(). new WithFilter(new Serializable(q) {

                public final boolean apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) && BoxesRunTime.unboxToBoolean(q$1.apply(x));
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(v1));
                }

                public static final long serialVersionUID = 0L;
                private final WithFilter $outer;
                private final Function1 q$1;

                public 
                {
                    if(WithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithFilter.this;
                        this.q$1 = q$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public TraversableLike scala$collection$TraversableLike$WithFilter$$$outer()
        {
            return $outer;
        }

        public volatile FilterMonadic withFilter(Function1 p)
        {
            return withFilter(p);
        }

        public final Function1 scala$collection$TraversableLike$WithFilter$$p;
        public final TraversableLike $outer;

        public WithFilter(Function1 p)
        {
            scala$collection$TraversableLike$WithFilter$$p = p;
            if(TraversableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = TraversableLike.this;
                super();
                return;
            }
        }
    }


    public abstract Object repr();

    public abstract boolean isTraversableAgain();

    public abstract Traversable thisCollection();

    public abstract Traversable toCollection(Object obj);

    public abstract Builder newBuilder();

    public abstract Combiner parCombiner();

    public abstract void foreach(Function1 function1);

    public abstract boolean isEmpty();

    public abstract boolean hasDefiniteSize();

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract Object $plus$plus$colon(TraversableOnce traversableonce, CanBuildFrom canbuildfrom);

    public abstract Object $plus$plus$colon(Traversable traversable, CanBuildFrom canbuildfrom);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object filter(Function1 function1);

    public abstract Object filterNot(Function1 function1);

    public abstract Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom);

    public abstract Tuple2 partition(Function1 function1);

    public abstract Map groupBy(Function1 function1);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract Object scan(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object head();

    public abstract Option headOption();

    public abstract Object tail();

    public abstract Object last();

    public abstract Option lastOption();

    public abstract Object init();

    public abstract Object take(int i);

    public abstract Object drop(int i);

    public abstract Object slice(int i, int j);

    public abstract Object sliceWithKnownDelta(int i, int j, int k);

    public abstract Object sliceWithKnownBound(int i, int j);

    public abstract Object takeWhile(Function1 function1);

    public abstract Object dropWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract Tuple2 splitAt(int i);

    public abstract Iterator tails();

    public abstract Iterator inits();

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract Traversable toTraversable();

    public abstract Iterator toIterator();

    public abstract Stream toStream();

    public abstract Object to(CanBuildFrom canbuildfrom);

    public abstract String toString();

    public abstract String stringPrefix();

    public abstract TraversableView view();

    public abstract TraversableView view(int i, int j);

    public abstract FilterMonadic withFilter(Function1 function1);

    // Unreferenced inner class scala/collection/TraversableLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements TraversableView
    {
            private class class
            {

                public static Object repr(TraversableLike $this)
                {
                    return $this;
                }

                public static final boolean isTraversableAgain(TraversableLike $this)
                {
                    return true;
                }

                public static Traversable thisCollection(TraversableLike $this)
                {
                    return (Traversable)$this;
                }

                public static Traversable toCollection(TraversableLike $this, Object repr)
                {
                    return (Traversable)repr;
                }

                public static Combiner parCombiner(TraversableLike $this)
                {
                    return ParIterable$.MODULE$.newCombiner();
                }

                public static boolean isEmpty(TraversableLike $this)
                {
                    BooleanRef result = new BooleanRef(true);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(result) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final Nothing$ apply(Object x)
                                {
                                    $outer._fld1.elem = false;
                                    return Traversable$.MODULE$.breaks()._mthbreak();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    throw apply(v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.isEmpty._cls1 $outer;

                    public 
                    {
                        if(.anonfun.isEmpty._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.isEmpty._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls1());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final BooleanRef result$1;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.result$1 = result$1;
                    super();
                    return;
                }
            }
                    }
);
                    return result.elem;
                }

                public static boolean hasDefiniteSize(TraversableLike $this)
                {
                    return true;
                }

                public static Object $plus$plus(TraversableLike $this, GenTraversableOnce that, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    if(that instanceof IndexedSeqLike)
                        b.sizeHint($this, that.seq().size());
                    b.$plus$plus$eq($this.thisCollection());
                    b.$plus$plus$eq(that.seq());
                    return b.result();
                }

                public static Object $plus$plus$colon(TraversableLike $this, TraversableOnce that, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    if(that instanceof IndexedSeqLike)
                        b.sizeHint($this, that.size());
                    b.$plus$plus$eq(that);
                    b.$plus$plus$eq($this.thisCollection());
                    return b.result();
                }

                public static Object $plus$plus$colon(TraversableLike $this, Traversable that, CanBuildFrom bf)
                {
                    return that.$plus$plus($this.seq(), package$.MODULE$.breakOut(bf));
                }

                public static Object map(TraversableLike $this, Function1 f, CanBuildFrom bf)
                {
                    Builder b = builder$1($this, bf);
                    $this.foreach($this. new Serializable(b, f) {

                        public final Builder apply(Object x)
                        {
                            return b$1.$plus$eq(f$4.apply(x));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$1;
                        private final Function1 f$4;

            public 
            {
                this.b$1 = b$1;
                this.f$4 = f$4;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object flatMap(TraversableLike $this, Function1 f, CanBuildFrom bf)
                {
                    Builder b = builder$2($this, bf);
                    $this.foreach($this. new Serializable(b, f) {

                        public final Builder apply(Object x)
                        {
                            return (Builder)b$2.$plus$plus$eq(((GenTraversableOnce)f$5.apply(x)).seq());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$2;
                        private final Function1 f$5;

            public 
            {
                this.b$2 = b$2;
                this.f$5 = f$5;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object filter(TraversableLike $this, Function1 p)
                {
                    Builder b = $this.newBuilder();
                    $this.foreach($this. new Serializable(b, p) {

                        public final Object apply(Object x)
                        {
                            return BoxesRunTime.unboxToBoolean(p$1.apply(x)) ? b$3.$plus$eq(x) : BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$3;
                        private final Function1 p$1;

            public 
            {
                this.b$3 = b$3;
                this.p$1 = p$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object filterNot(TraversableLike $this, Function1 p)
                {
                    return $this.filter($this. new Serializable(p) {

                        public final boolean apply(Object x$1)
                        {
                            return !BoxesRunTime.unboxToBoolean(p$2.apply(x$1));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply(v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final Function1 p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
                    }
);
                }

                public static Object collect(TraversableLike $this, PartialFunction pf, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    $this.foreach($this. new Serializable(b, pf) {

                        public final Object apply(Object x)
                        {
                            return pf$1.isDefinedAt(x) ? b$4.$plus$eq(pf$1.apply(x)) : BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$4;
                        private final PartialFunction pf$1;

            public 
            {
                this.b$4 = b$4;
                this.pf$1 = pf$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Tuple2 partition(TraversableLike $this, Function1 p)
                {
                    Builder l = $this.newBuilder();
                    Builder r = $this.newBuilder();
                    $this.foreach($this. new Serializable(l, r, p) {

                        public final Builder apply(Object x)
                        {
                            return (BoxesRunTime.unboxToBoolean(p$3.apply(x)) ? l$1 : r$1).$plus$eq(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder l$1;
                        private final Builder r$1;
                        private final Function1 p$3;

            public 
            {
                this.l$1 = l$1;
                this.r$1 = r$1;
                this.p$3 = p$3;
                super();
            }
                    }
);
                    return new Tuple2(l.result(), r.result());
                }

                public static Map groupBy(TraversableLike $this, Function1 f)
                {
                    scala.collection.mutable.Map m = Map$.MODULE$.empty();
                    $this.foreach($this. new Serializable(m, f) {

                        public final Builder apply(Object elem)
                        {
                            Object key = f$6.apply(elem);
                            Builder bldr = (Builder)m$1.getOrElseUpdate(key, new Serializable() {

                                public final Builder apply()
                                {
                                    return $outer.outer.newBuilder();
                                }

                                public final volatile Object apply()
                                {
                                    return apply();
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.groupBy._cls1 $outer;

                    public 
                    {
                        if(.anonfun.groupBy._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.groupBy._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                            return bldr.$plus$eq(elem);
                        }

                        public TraversableLike scala$collection$TraversableLike$$anonfun$$$outer()
                        {
                            return $outer;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        private final scala.collection.mutable.Map m$1;
                        private final Function1 f$6;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.m$1 = m$1;
                    this.f$6 = f$6;
                    super();
                    return;
                }
            }
                    }
);
                    Builder b = scala.collection.immutable.Map$.MODULE$.newBuilder();
                    m.withFilter($this. new Serializable() {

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
).foreach($this. new Serializable(b) {

                        public final Builder apply(Tuple2 x$2)
                        {
                            if(x$2 != null)
                                return b$5.$plus$eq(new Tuple2(x$2._1(), ((Builder)x$2._2()).result()));
                            else
                                throw new MatchError(x$2);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$5;

            public 
            {
                this.b$5 = b$5;
                super();
            }
                    }
);
                    return (Map)b.result();
                }

                public static boolean forall(TraversableLike $this, Function1 p)
                {
                    BooleanRef result = new BooleanRef(true);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(result, p) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final void apply(Object x)
                                {
                                    if(BoxesRunTime.unboxToBoolean($outer._fld4.apply(x)))
                                    {
                                        return;
                                    } else
                                    {
                                        $outer._fld2.elem = false;
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                    }
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply(v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.forall._cls1 $outer;

                    public 
                    {
                        if(.anonfun.forall._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.forall._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls2());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final BooleanRef result$2;
                        public final Function1 p$4;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.result$2 = result$2;
                    this.p$4 = p$4;
                    super();
                    return;
                }
            }
                    }
);
                    return result.elem;
                }

                public static boolean exists(TraversableLike $this, Function1 p)
                {
                    BooleanRef result = new BooleanRef(false);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(result, p) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final void apply(Object x)
                                {
                                    if(BoxesRunTime.unboxToBoolean($outer._fld5.apply(x)))
                                    {
                                        $outer._fld3.elem = true;
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                    } else
                                    {
                                        return;
                                    }
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply(v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.exists._cls1 $outer;

                    public 
                    {
                        if(.anonfun.exists._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.exists._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls3());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final BooleanRef result$3;
                        public final Function1 p$5;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.result$3 = result$3;
                    this.p$5 = p$5;
                    super();
                    return;
                }
            }
                    }
);
                    return result.elem;
                }

                public static Option find(TraversableLike $this, Function1 p)
                {
                    ObjectRef result = new ObjectRef(None$.MODULE$);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(result, p) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final void apply(Object x)
                                {
                                    if(BoxesRunTime.unboxToBoolean($outer._fld6.apply(x)))
                                    {
                                        $outer._fld4.elem = new Some(x);
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                    } else
                                    {
                                        return;
                                    }
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply(v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.find._cls1 $outer;

                    public 
                    {
                        if(.anonfun.find._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.find._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls4());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final ObjectRef result$4;
                        public final Function1 p$6;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.result$4 = result$4;
                    this.p$6 = p$6;
                    super();
                    return;
                }
            }
                    }
);
                    return (Option)result.elem;
                }

                public static Object scan(TraversableLike $this, Object z, Function2 op, CanBuildFrom cbf)
                {
                    return $this.scanLeft(z, op, cbf);
                }

                public static Object scanLeft(TraversableLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    b.sizeHint($this, 1);
                    ObjectRef acc = new ObjectRef(z);
                    b.$plus$eq(acc.elem);
                    $this.foreach($this. new Serializable(b, acc, op) {

                        public final Builder apply(Object x)
                        {
                            acc$1.elem = op$1.apply(acc$1.elem, x);
                            return b$6.$plus$eq(acc$1.elem);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$6;
                        private final ObjectRef acc$1;
                        private final Function2 op$1;

            public 
            {
                this.b$6 = b$6;
                this.acc$1 = acc$1;
                this.op$1 = op$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object scanRight(TraversableLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    WrappedArray wrappedarray = Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        z
                    })));
                    List$ list$ = List$.MODULE$;
                    ObjectRef scanned = new ObjectRef(wrappedarray.toList());
                    ObjectRef acc = new ObjectRef(z);
                    List these1 = $this.reversed();
                    do
                    {
                        if(these1.isEmpty())
                        {
                            Builder b = bf.apply($this.repr());
                            List these2 = (List)scanned.elem;
                            do
                            {
                                if(these2.isEmpty())
                                    return b.result();
                                Object obj = these2.head();
                                b.$plus$eq(obj);
                                these2 = (List)these2.tail();
                            } while(true);
                        }
                        Object obj1 = these1.head();
                        acc.elem = op.apply(obj1, acc.elem);
                        scanned.elem = ((List)scanned.elem).$colon$colon(acc.elem);
                        these1 = (List)these1.tail();
                    } while(true);
                }

                public static Object head(TraversableLike $this)
                {
                    Function0 temp1 = $this. new Serializable() {

                        public final Nothing$ apply()
                        {
                            throw new NoSuchElementException();
                        }

                        public final volatile Object apply()
                        {
                            throw apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
;
                    ObjectRef result = new ObjectRef(temp1);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(result) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final Nothing$ apply(Object x)
                                {
                                    $outer._fld5.elem = new Serializable(x) {

                                        public final Object apply()
                                        {
                                            return x$5;
                                        }

                                        public static final long serialVersionUID = 0L;
                                        private final Object x$5;

                        public 
                        {
                            this.x$5 = x$5;
                            super();
                        }
                                    }
;
                                    return Traversable$.MODULE$.breaks()._mthbreak();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    throw apply(v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.head._cls1 $outer;

                    public 
                    {
                        if(.anonfun.head._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.head._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls5());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final ObjectRef result$5;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.result$5 = result$5;
                    super();
                    return;
                }
            }
                    }
);
                    return ((Function0)result.elem).apply();
                }

                public static Option headOption(TraversableLike $this)
                {
                    return ((Option) ($this.isEmpty() ? None$.MODULE$ : new Some($this.head())));
                }

                public static Object tail(TraversableLike $this)
                {
                    if($this.isEmpty())
                        throw new UnsupportedOperationException("empty.tail");
                    else
                        return $this.drop(1);
                }

                public static Object last(TraversableLike $this)
                {
                    ObjectRef lst = new ObjectRef($this.head());
                    $this.foreach($this. new Serializable(lst) {

                        public final void apply(Object x)
                        {
                            lst$1.elem = x;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef lst$1;

            public 
            {
                this.lst$1 = lst$1;
                super();
            }
                    }
);
                    return lst.elem;
                }

                public static Option lastOption(TraversableLike $this)
                {
                    return ((Option) ($this.isEmpty() ? None$.MODULE$ : new Some($this.last())));
                }

                public static Object init(TraversableLike $this)
                {
                    if($this.isEmpty())
                    {
                        throw new UnsupportedOperationException("empty.init");
                    } else
                    {
                        ObjectRef lst = new ObjectRef($this.head());
                        BooleanRef follow = new BooleanRef(false);
                        Builder b = $this.newBuilder();
                        b.sizeHint($this, -1);
                        $this.seq().foreach($this. new Serializable(lst, follow, b) {

                            public final void apply(Object x)
                            {
                                if(!follow$1.elem) goto _L2; else goto _L1
_L1:
                                b$8.$plus$eq(lst$2.elem);
                                  goto _L3
_L2:
                                follow$1.elem = true;
                                BoxedUnit.UNIT;
_L3:
                                JVM INSTR pop ;
                                lst$2.elem = x;
                                return;
                            }

                            public final volatile Object apply(Object v1)
                            {
                                apply(v1);
                                return BoxedUnit.UNIT;
                            }

                            public static final long serialVersionUID = 0L;
                            private final ObjectRef lst$2;
                            private final BooleanRef follow$1;
                            private final Builder b$8;

            public 
            {
                this.lst$2 = lst$2;
                this.follow$1 = follow$1;
                this.b$8 = b$8;
                super();
            }
                        }
);
                        return b.result();
                    }
                }

                public static Object take(TraversableLike $this, int n)
                {
                    return $this.slice(0, n);
                }

                public static Object drop(TraversableLike $this, int n)
                {
                    if(n > 0) goto _L2; else goto _L1
_L1:
                    Builder b;
                    b = $this.newBuilder();
                    b.sizeHint($this);
                    ((Builder)b.$plus$plus$eq($this.thisCollection())).result();
                      goto _L3
_L2:
                    $this.sliceWithKnownDelta(n, 0x7fffffff, -n);
_L3:
                    return;
                }

                public static Object slice(TraversableLike $this, int from, int until)
                {
                    return $this.sliceWithKnownBound(package$.MODULE$.max(from, 0), until);
                }

                public static Object scala$collection$TraversableLike$$sliceInternal(TraversableLike $this, int from, int until, Builder b)
                {
                    IntRef i = new IntRef(0);
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(from, until, b, i) {

                        public final void apply()
                        {
                            $outer.seq().foreach(new Serializable() {

                                public final void apply(Object x)
                                {
                                    Object _tmp = $outer._fld1.elem < $outer._fld1 ? BoxedUnit.UNIT : $outer._fld9.$plus$eq(x);
                                    $outer._fld1.elem = $outer._fld1.elem + 1;
                                    if($outer._fld1.elem >= $outer._fld1)
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                    else
                                        return;
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply(v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.scala.collection.TraversableLike..sliceInternal._cls1 $outer;

                    public 
                    {
                        if(.anonfun.scala.collection.TraversableLike..sliceInternal._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.scala.collection.TraversableLike..sliceInternal._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.seq().foreach(new .anonfun.apply.mcV.sp._cls6());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final int from$1;
                        public final int until$1;
                        public final Builder b$9;
                        public final IntRef i$1;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.from$1 = from$1;
                    this.until$1 = until$1;
                    this.b$9 = b$9;
                    this.i$1 = i$1;
                    super();
                    return;
                }
            }
                    }
);
                    return b.result();
                }

                public static Object sliceWithKnownDelta(TraversableLike $this, int from, int until, int delta)
                {
                    Builder b = $this.newBuilder();
                    if(until > from) goto _L2; else goto _L1
_L1:
                    b.result();
                      goto _L3
_L2:
                    b.sizeHint($this, delta);
                    scala$collection$TraversableLike$$sliceInternal($this, from, until, b);
_L3:
                    return;
                }

                public static Object sliceWithKnownBound(TraversableLike $this, int from, int until)
                {
                    Builder b = $this.newBuilder();
                    if(until > from) goto _L2; else goto _L1
_L1:
                    b.result();
                      goto _L3
_L2:
                    b.sizeHintBounded(until - from, $this);
                    scala$collection$TraversableLike$$sliceInternal($this, from, until, b);
_L3:
                    return;
                }

                public static Object takeWhile(TraversableLike $this, Function1 p)
                {
                    Builder b = $this.newBuilder();
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(b, p) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final Builder apply(Object x)
                                {
                                    if(BoxesRunTime.unboxToBoolean($outer._fld7.apply(x)))
                                        return $outer._fld10.$plus$eq(x);
                                    else
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply(v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.takeWhile._cls1 $outer;

                    public 
                    {
                        if(.anonfun.takeWhile._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.takeWhile._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls7());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final Builder b$10;
                        public final Function1 p$7;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.b$10 = b$10;
                    this.p$7 = p$7;
                    super();
                    return;
                }
            }
                    }
);
                    return b.result();
                }

                public static Object dropWhile(TraversableLike $this, Function1 p)
                {
                    Builder b = $this.newBuilder();
                    BooleanRef go = new BooleanRef(false);
                    $this.foreach($this. new Serializable(b, go, p) {

                        public final Object apply(Object x)
                        {
                            if(!go$1.elem && !BoxesRunTime.unboxToBoolean(p$8.apply(x)))
                                go$1.elem = true;
                            return go$1.elem ? b$11.$plus$eq(x) : BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$11;
                        private final BooleanRef go$1;
                        private final Function1 p$8;

            public 
            {
                this.b$11 = b$11;
                this.go$1 = go$1;
                this.p$8 = p$8;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Tuple2 span(TraversableLike $this, Function1 p)
                {
                    Builder l = $this.newBuilder();
                    Builder r = $this.newBuilder();
                    BooleanRef toLeft = new BooleanRef(true);
                    $this.foreach($this. new Serializable(l, r, toLeft, p) {

                        public final Builder apply(Object x)
                        {
                            toLeft$1.elem = toLeft$1.elem && BoxesRunTime.unboxToBoolean(p$9.apply(x));
                            return (toLeft$1.elem ? l$2 : r$2).$plus$eq(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder l$2;
                        private final Builder r$2;
                        private final BooleanRef toLeft$1;
                        private final Function1 p$9;

            public 
            {
                this.l$2 = l$2;
                this.r$2 = r$2;
                this.toLeft$1 = toLeft$1;
                this.p$9 = p$9;
                super();
            }
                    }
);
                    return new Tuple2(l.result(), r.result());
                }

                public static Tuple2 splitAt(TraversableLike $this, int n)
                {
                    Builder l = $this.newBuilder();
                    Builder r = $this.newBuilder();
                    l.sizeHintBounded(n, $this);
                    if(n >= 0)
                        r.sizeHint($this, -n);
                    IntRef i = new IntRef(0);
                    $this.foreach($this. new Serializable(l, r, i, n) {

                        public final void apply(Object x)
                        {
                            (i$2.elem >= n$1 ? r$3 : l$3).$plus$eq(x);
                            i$2.elem = i$2.elem + 1;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder l$3;
                        private final Builder r$3;
                        private final IntRef i$2;
                        private final int n$1;

            public 
            {
                this.l$3 = l$3;
                this.r$3 = r$3;
                this.i$2 = i$2;
                this.n$1 = n$1;
                super();
            }
                    }
);
                    return new Tuple2(l.result(), r.result());
                }

                public static Iterator tails(TraversableLike $this)
                {
                    return iterateUntilEmpty($this, $this. new Serializable() {

                        public final Traversable apply(Traversable x$3)
                        {
                            return (Traversable)x$3.tail();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Traversable)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static Iterator inits(TraversableLike $this)
                {
                    return iterateUntilEmpty($this, $this. new Serializable() {

                        public final Traversable apply(Traversable x$4)
                        {
                            return (Traversable)x$4.init();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Traversable)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static void copyToArray(TraversableLike $this, Object xs, int start, int len)
                {
                    IntRef i = new IntRef(start);
                    int j = start + len;
                    Predef$ predef$ = Predef$.MODULE$;
                    int end = RichInt$.MODULE$.min$extension(j, ScalaRunTime$.MODULE$.array_length(xs));
                    Traversable$.MODULE$.breaks().breakable($this. new Serializable(i, end, xs) {

                        public final void apply()
                        {
                            $outer.foreach(new Serializable() {

                                public final void apply(Object x)
                                {
                                    if($outer._fld3.elem >= $outer._fld1)
                                    {
                                        throw Traversable$.MODULE$.breaks()._mthbreak();
                                    } else
                                    {
                                        ScalaRunTime$.MODULE$.array_update($outer._fld1, $outer._fld3.elem, x);
                                        $outer._fld3.elem = $outer._fld3.elem + 1;
                                        return;
                                    }
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply(v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.copyToArray._cls1 $outer;

                    public 
                    {
                        if(.anonfun.copyToArray._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.copyToArray._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public void apply$mcV$sp()
                        {
                            $outer.foreach(new .anonfun.apply.mcV.sp._cls8());
                        }

                        public final volatile Object apply()
                        {
                            apply();
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        public final TraversableLike $outer;
                        public final IntRef i$3;
                        public final int end$1;
                        public final Object xs$1;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    this.i$3 = i$3;
                    this.end$1 = end$1;
                    this.xs$1 = xs$1;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Traversable toTraversable(TraversableLike $this)
                {
                    return $this.thisCollection();
                }

                public static Iterator toIterator(TraversableLike $this)
                {
                    return $this.toStream().iterator();
                }

                public static Stream toStream(TraversableLike $this)
                {
                    return $this.toBuffer().toStream();
                }

                public static Object to(TraversableLike $this, CanBuildFrom cbf)
                {
                    Builder b = cbf.apply();
                    b.sizeHint($this);
                    b.$plus$plus$eq($this.thisCollection());
                    return b.result();
                }

                public static String toString(TraversableLike $this)
                {
                    return $this.mkString((new StringBuilder()).append($this.stringPrefix()).append("(").toString(), ", ", ")");
                }

                public static String stringPrefix(TraversableLike $this)
                {
                    String string = $this.repr().getClass().getName();
                    int idx1 = string.lastIndexOf('.');
                    if(idx1 != -1)
                        string = string.substring(idx1 + 1);
                    int idx2 = string.indexOf('$');
                    if(idx2 != -1)
                        string = string.substring(0, idx2);
                    return string;
                }

                public static TraversableView view(TraversableLike $this)
                {
                    return $this. new TraversableView()     public class .anon._cls1
        implements TraversableView
    {;
                }

                public static TraversableView view(TraversableLike $this, int from, int until)
                {
                    return $this.view().slice(from, until);
                }

                public static FilterMonadic withFilter(TraversableLike $this, Function1 p)
                {
                    return $this. new WithFilter(p);
                }

                private static Iterator iterateUntilEmpty(TraversableLike $this, Function1 f)
                {
                    Traversable traversable = $this.thisCollection();
                    Iterator$ iterator$ = Iterator$.MODULE$;
                    Iterator it = (new Iterator..anon._cls7(traversable, f)).takeWhile($this. new Serializable() {

                        public final boolean apply(Traversable x)
                        {
                            return !x.isEmpty();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((Traversable)v1));
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                    return it.$plus$plus($this. new Serializable() {

                        public final Iterator apply()
                        {
                            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Nil$[] {
                                Nil$.MODULE$
                            })));
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
).map($this. new Serializable() {

                        public final Object apply(Traversable x)
                        {
                            return ((Builder)$outer.newBuilder().$plus$plus$eq(x)).result();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Traversable)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final TraversableLike $outer;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    super();
                    return;
                }
            }
                    }
);
                }

                private static final Builder builder$1(TraversableLike $this, CanBuildFrom bf$1)
                {
                    Builder b = bf$1.apply($this.repr());
                    b.sizeHint($this);
                    return b;
                }

                private static final Builder builder$2(TraversableLike $this, CanBuildFrom bf$2)
                {
                    return bf$2.apply($this.repr());
                }

                public static void $init$(TraversableLike traversablelike)
                {
                }

                // Unreferenced inner class scala/collection/Iterator$$anon$7

/* anonymous class */
                public static class Iterator..anon._cls7 extends AbstractIterator
                {

                    public boolean hasNext()
                    {
                        return true;
                    }

                    public Object next()
                    {
                        if(first)
                            first = false;
                        else
                            acc = f$2.apply(acc);
                        return acc;
                    }

                    private boolean first;
                    private Object acc;
                    private final Function1 f$2;

                        public 
                        {
                            this.f$2 = f$2;
                            super();
                            first = true;
                            acc = start$2;
                        }
                }

            }


        private Object underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = $outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Builder newBuilder()
        {
            return TraversableViewLike.class.newBuilder(this);
        }

        public String viewIdentifier()
        {
            return TraversableViewLike.class.viewIdentifier(this);
        }

        public String viewIdString()
        {
            return TraversableViewLike.class.viewIdString(this);
        }

        public String stringPrefix()
        {
            return TraversableViewLike.class.stringPrefix(this);
        }

        public Object force(CanBuildFrom bf)
        {
            return TraversableViewLike.class.force(this, bf);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return TraversableViewLike.class.$plus$plus(this, xs, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return TraversableViewLike.class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return TraversableViewLike.class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return TraversableViewLike.class.flatMap(this, f, bf);
        }

        public TraversableViewLike.Transformed flatten(Function1 asTraversable)
        {
            return TraversableViewLike.class.flatten(this, asTraversable);
        }

        public TraversableViewLike.Transformed newForced(Function0 xs)
        {
            return TraversableViewLike.class.newForced(this, xs);
        }

        public TraversableViewLike.Transformed newAppended(GenTraversable that)
        {
            return TraversableViewLike.class.newAppended(this, that);
        }

        public TraversableViewLike.Transformed newMapped(Function1 f)
        {
            return TraversableViewLike.class.newMapped(this, f);
        }

        public TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return TraversableViewLike.class.newFlatMapped(this, f);
        }

        public TraversableViewLike.Transformed newFiltered(Function1 p)
        {
            return TraversableViewLike.class.newFiltered(this, p);
        }

        public TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return TraversableViewLike.class.newSliced(this, _endpoints);
        }

        public TraversableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return TraversableViewLike.class.newDroppedWhile(this, p);
        }

        public TraversableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return TraversableViewLike.class.newTakenWhile(this, p);
        }

        public TraversableViewLike.Transformed newTaken(int n)
        {
            return TraversableViewLike.class.newTaken(this, n);
        }

        public TraversableViewLike.Transformed newDropped(int n)
        {
            return TraversableViewLike.class.newDropped(this, n);
        }

        public TraversableView filter(Function1 p)
        {
            return TraversableViewLike.class.filter(this, p);
        }

        public TraversableView withFilter(Function1 p)
        {
            return TraversableViewLike.class.withFilter(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return TraversableViewLike.class.partition(this, p);
        }

        public TraversableView init()
        {
            return TraversableViewLike.class.init(this);
        }

        public TraversableView drop(int n)
        {
            return TraversableViewLike.class.drop(this, n);
        }

        public TraversableView take(int n)
        {
            return TraversableViewLike.class.take(this, n);
        }

        public TraversableView slice(int from, int until)
        {
            return TraversableViewLike.class.slice(this, from, until);
        }

        public TraversableView dropWhile(Function1 p)
        {
            return TraversableViewLike.class.dropWhile(this, p);
        }

        public TraversableView takeWhile(Function1 p)
        {
            return TraversableViewLike.class.takeWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return TraversableViewLike.class.span(this, p);
        }

        public Tuple2 splitAt(int n)
        {
            return TraversableViewLike.class.splitAt(this, n);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return TraversableViewLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return TraversableViewLike.class.scanRight(this, z, op, bf);
        }

        public Map groupBy(Function1 f)
        {
            return TraversableViewLike.class.groupBy(this, f);
        }

        public Tuple2 unzip(Function1 asPair)
        {
            return TraversableViewLike.class.unzip(this, asPair);
        }

        public Tuple3 unzip3(Function1 asTriple)
        {
            return TraversableViewLike.class.unzip3(this, asTriple);
        }

        public String toString()
        {
            return TraversableViewLike.class.toString(this);
        }

        public String viewToString()
        {
            return GenTraversableViewLike.class.viewToString(this);
        }

        public Seq thisSeq()
        {
            return ViewMkString.class.thisSeq(this);
        }

        public String mkString()
        {
            return ViewMkString.class.mkString(this);
        }

        public String mkString(String sep)
        {
            return ViewMkString.class.mkString(this, sep);
        }

        public String mkString(String start, String sep, String end)
        {
            return ViewMkString.class.mkString(this, start, sep, end);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return ViewMkString.class.addString(this, b, start, sep, end);
        }

        public GenericCompanion companion()
        {
            return Traversable.class.companion(this);
        }

        public Traversable seq()
        {
            return Traversable.class.seq(this);
        }

        public Builder genericBuilder()
        {
            return scala.collection.generic.GenericTraversableTemplate.class.genericBuilder(this);
        }

        public GenTraversable transpose(Function1 asTraversable)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
        }

        public Object repr()
        {
            return class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return class.isTraversableAgain(this);
        }

        public Traversable thisCollection()
        {
            return class.thisCollection(this);
        }

        public Traversable toCollection(Object repr)
        {
            return class.toCollection(this, repr);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public boolean isEmpty()
        {
            return class.isEmpty(this);
        }

        public boolean hasDefiniteSize()
        {
            return class.hasDefiniteSize(this);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return class..plus.plus.colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return class..plus.plus.colon(this, that, bf);
        }

        public Object filterNot(Function1 p)
        {
            return class.filterNot(this, p);
        }

        public boolean forall(Function1 p)
        {
            return class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return class.find(this, p);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return class.scan(this, z, op, cbf);
        }

        public Object head()
        {
            return class.head(this);
        }

        public Option headOption()
        {
            return class.headOption(this);
        }

        public Object tail()
        {
            return class.tail(this);
        }

        public Object last()
        {
            return class.last(this);
        }

        public Option lastOption()
        {
            return class.lastOption(this);
        }

        public Object sliceWithKnownDelta(int from, int until, int delta)
        {
            return class.sliceWithKnownDelta(this, from, until, delta);
        }

        public Object sliceWithKnownBound(int from, int until)
        {
            return class.sliceWithKnownBound(this, from, until);
        }

        public Iterator tails()
        {
            return class.tails(this);
        }

        public Iterator inits()
        {
            return class.inits(this);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Traversable toTraversable()
        {
            return class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return class.toIterator(this);
        }

        public Stream toStream()
        {
            return class.toStream(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return class.to(this, cbf);
        }

        public TraversableView view()
        {
            return class.view(this);
        }

        public TraversableView view(int from, int until)
        {
            return class.view(this, from, until);
        }

        public Parallel par()
        {
            return Parallelizable.class.par(this);
        }

        public List reversed()
        {
            return TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return TraversableOnce.class.nonEmpty(this);
        }

        public int count(Function1 p)
        {
            return TraversableOnce.class.count(this, p);
        }

        public Option collectFirst(PartialFunction pf)
        {
            return TraversableOnce.class.collectFirst(this, pf);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return TraversableOnce.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return TraversableOnce.class.$colon$bslash(this, z, op);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return TraversableOnce.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return TraversableOnce.class.reduceRightOption(this, op);
        }

        public Object reduce(Function2 op)
        {
            return TraversableOnce.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return TraversableOnce.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return TraversableOnce.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return TraversableOnce.class.aggregate(this, z, seqop, combop);
        }

        public Object sum(Numeric num)
        {
            return TraversableOnce.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return TraversableOnce.class.product(this, num);
        }

        public Object min(Ordering cmp)
        {
            return TraversableOnce.class.min(this, cmp);
        }

        public Object max(Ordering cmp)
        {
            return TraversableOnce.class.max(this, cmp);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return TraversableOnce.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return TraversableOnce.class.minBy(this, f, cmp);
        }

        public void copyToBuffer(Buffer dest)
        {
            TraversableOnce.class.copyToBuffer(this, dest);
        }

        public void copyToArray(Object xs, int start)
        {
            TraversableOnce.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs)
        {
            TraversableOnce.class.copyToArray(this, xs);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return TraversableOnce.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return TraversableOnce.class.toList(this);
        }

        public Iterable toIterable()
        {
            return TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return TraversableOnce.class.toBuffer(this);
        }

        public Set toSet()
        {
            return TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return TraversableOnce.class.toVector(this);
        }

        public Map toMap(scala.Predef..less.colon.less ev)
        {
            return TraversableOnce.class.toMap(this, ev);
        }

        public StringBuilder addString(StringBuilder b, String sep)
        {
            return TraversableOnce.class.addString(this, b, sep);
        }

        public StringBuilder addString(StringBuilder b)
        {
            return TraversableOnce.class.addString(this, b);
        }

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public void foreach(Function1 f)
        {
            $outer.foreach(f);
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

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Object takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile Object dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile Object slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile FilterMonadic withFilter(Function1 p)
        {
            return withFilter(p);
        }

        public volatile Object filter(Function1 p)
        {
            return filter(p);
        }

        public volatile GenTraversable flatten(Function1 asTraversable)
        {
            return flatten(asTraversable);
        }

        private Object underlying;
        private final TraversableLike $outer;
        private volatile boolean bitmap$0;

            public 
            {
                if(TraversableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableLike.this;
                    super();
                    GenTraversableOnce.class.$init$(this);
                    TraversableOnce.class.$init$(this);
                    Parallelizable.class.$init$(this);
                    class..init.(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    GenTraversable.class.$init$(this);
                    Traversable.class.$init$(this);
                    ViewMkString.class.$init$(this);
                    GenTraversableViewLike.class.$init$(this);
                    TraversableViewLike.class.$init$(this);
                    return;
                }
            }
    }

}
