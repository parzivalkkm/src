// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableViewLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.SliceInterval;
import scala.collection.generic.SliceInterval$;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            Traversable, ViewMkString, GenTraversableViewLike, GenTraversableOnce, 
//            GenTraversable, TraversableView, TraversableOnce, TraversableLike, 
//            Seq, Iterator, Parallel, Iterable, 
//            GenMap, GenSet, GenSeq, GenIterable, 
//            Seq$

public interface TraversableViewLike
    extends Traversable, ViewMkString, GenTraversableViewLike
{
    public interface Forced
        extends Transformed, GenTraversableViewLike.Forced
    {
    }

    public interface Sliced
        extends Transformed, GenTraversableViewLike.Sliced
    {
    }

    public interface Mapped
        extends Transformed, GenTraversableViewLike.Mapped
    {
    }

    public interface Appended
        extends Transformed, GenTraversableViewLike.Appended
    {
    }

    public interface Filtered
        extends Transformed, GenTraversableViewLike.Filtered
    {
    }

    public interface EmptyView
        extends Transformed, GenTraversableViewLike.EmptyView
    {
    }

    public interface FlatMapped
        extends Transformed, GenTraversableViewLike.FlatMapped
    {
    }

    public interface TakenWhile
        extends Transformed, GenTraversableViewLike.TakenWhile
    {
    }

    public interface Transformed
        extends TraversableView, GenTraversableViewLike.Transformed
    {

        public abstract void foreach(Function1 function1);

        public abstract Option headOption();

        public abstract Option lastOption();

        public abstract String stringPrefix();

        public abstract String toString();

        public abstract TraversableViewLike scala$collection$TraversableViewLike$Transformed$$$outer();

        // Unreferenced inner class scala/collection/TraversableViewLike$Transformed$$anonfun$headOption$1

/* anonymous class */
        public class .anonfun.headOption._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Nothing$ apply(Object x)
            {
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(x));
            }

            public final volatile Object apply(Object v1)
            {
                throw apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final Object nonLocalReturnKey1$1;

                public 
                {
                    this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                    super();
                }
        }


        // Unreferenced inner class scala/collection/TraversableViewLike$Transformed$$anonfun$lastOption$1

/* anonymous class */
        public class .anonfun.lastOption._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                empty$1.elem = false;
                result$1.elem = x;
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final BooleanRef empty$1;
            private final ObjectRef result$1;

                public 
                {
                    this.empty$1 = empty$1;
                    this.result$1 = result$1;
                    super();
                }
        }

    }

    public interface DroppedWhile
        extends Transformed, GenTraversableViewLike.DroppedWhile
    {
    }

    public abstract class Transformed.class
    {

        public static Option headOption(Transformed $this)
        {
            Object obj = new Object();
            $this.foreach($this. new Serializable(obj)         public class .anonfun.headOption._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Nothing$ apply(Object x)
            {
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(x));
            }

            public final volatile Object apply(Object v1)
            {
                throw apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final Object nonLocalReturnKey1$1;

                public 
                {
                    this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                    super();
                }
        }
);
            None$.MODULE$;
              goto _L1
            JVM INSTR dup ;
            NonLocalReturnControl nonlocalreturncontrol;
            nonlocalreturncontrol;
            key();
            obj;
            JVM INSTR if_acmpne 46;
               goto _L2 _L3
_L2:
            (Option)nonlocalreturncontrol.value();
_L1:
            return;
_L3:
            throw nonlocalreturncontrol;
        }

        public static Option lastOption(Transformed $this)
        {
            BooleanRef empty = new BooleanRef(true);
            ObjectRef result = new ObjectRef(null);
            $this.foreach($this. new Serializable(empty, result)         public class .anonfun.lastOption._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                empty$1.elem = false;
                result$1.elem = x;
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final BooleanRef empty$1;
            private final ObjectRef result$1;

                public 
                {
                    this.empty$1 = empty$1;
                    this.result$1 = result$1;
                    super();
                }
        }
);
            return ((Option) (empty.elem ? None$.MODULE$ : new Some(result.elem)));
        }

        public static String stringPrefix(Transformed $this)
        {
            return $this.outer().stringPrefix();
        }

        public static String toString(Transformed $this)
        {
            return $this.viewToString();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }

    public abstract class AbstractTransformed
        implements Transformed
    {
        private class class
        {

            public static Builder newBuilder(TraversableViewLike $this)
            {
                throw new UnsupportedOperationException(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd($this), ".newBuilder"));
            }

            public static String viewIdentifier(TraversableViewLike $this)
            {
                return "";
            }

            public static String viewIdString(TraversableViewLike $this)
            {
                return "";
            }

            public static String stringPrefix(TraversableViewLike $this)
            {
                return "TraversableView";
            }

            public static Object force(TraversableViewLike $this, CanBuildFrom bf)
            {
                Builder b = bf.apply($this.underlying());
                b.$plus$plus$eq($this);
                return b.result();
            }

            public static Object $plus$plus(TraversableViewLike $this, GenTraversableOnce xs, CanBuildFrom bf)
            {
                return $this.newAppended(xs.seq().toTraversable());
            }

            public static Object map(TraversableViewLike $this, Function1 f, CanBuildFrom bf)
            {
                return $this.newMapped(f);
            }

            public static Object collect(TraversableViewLike $this, PartialFunction pf, CanBuildFrom bf)
            {
                return $this.filter($this. new Serializable(pf) {

                    public final boolean apply(Object x)
                    {
                        return pf$1.isDefinedAt(x);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final PartialFunction pf$1;

            public 
            {
                this.pf$1 = pf$1;
                super();
            }
                }
).map(pf, bf);
            }

            public static Object flatMap(TraversableViewLike $this, Function1 f, CanBuildFrom bf)
            {
                return $this.newFlatMapped(f);
            }

            public static Transformed flatten(TraversableViewLike $this, Function1 asTraversable)
            {
                return $this.newFlatMapped(asTraversable);
            }

            public static TraversableView scala$collection$TraversableViewLike$$asThis(TraversableViewLike $this, Transformed xs)
            {
                return xs;
            }

            public static Transformed newForced(TraversableViewLike $this, Function0 xs)
            {
                return $this. new Forced(xs) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.Forced.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.Forced.class.viewIdentifier(this);
                    }

                    public GenSeq forced()
                    {
                        return forced;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    private final GenSeq forced;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    GenSeq forced = (GenSeq)xs$2.apply();
                    this.forced = forced;
                    super();
                    GenTraversableViewLike.Forced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newAppended(TraversableViewLike $this, GenTraversable that)
            {
                return $this. new Appended(that) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.Appended.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.Appended.class.viewIdentifier(this);
                    }

                    public GenTraversable rest()
                    {
                        return rest;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    private final GenTraversable rest;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    rest = that$1;
                    super();
                    GenTraversableViewLike.Appended.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newMapped(TraversableViewLike $this, Function1 f)
            {
                return $this. new Mapped(f) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.Mapped.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.Mapped.class.viewIdentifier(this);
                    }

                    public Function1 mapping()
                    {
                        return mapping;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 mapping;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    mapping = f$1;
                    super();
                    GenTraversableViewLike.Mapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFlatMapped(TraversableViewLike $this, Function1 f)
            {
                return $this. new FlatMapped(f) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.FlatMapped.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.FlatMapped.class.viewIdentifier(this);
                    }

                    public Function1 mapping()
                    {
                        return mapping;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 mapping;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    mapping = f$2;
                    super();
                    GenTraversableViewLike.FlatMapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFiltered(TraversableViewLike $this, Function1 p)
            {
                return $this. new Filtered(p) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.Filtered.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.Filtered.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    pred = p$1;
                    super();
                    GenTraversableViewLike.Filtered.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newSliced(TraversableViewLike $this, SliceInterval _endpoints)
            {
                return $this. new Sliced(_endpoints) {

                    public int from()
                    {
                        return GenTraversableViewLike.Sliced.class.from(this);
                    }

                    public int until()
                    {
                        return GenTraversableViewLike.Sliced.class.until(this);
                    }

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.Sliced.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.Sliced.class.viewIdentifier(this);
                    }

                    public SliceInterval endpoints()
                    {
                        return endpoints;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    private final SliceInterval endpoints;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    endpoints = _endpoints$1;
                    super();
                    GenTraversableViewLike.Sliced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newDroppedWhile(TraversableViewLike $this, Function1 p)
            {
                return $this. new DroppedWhile(p) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.DroppedWhile.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.DroppedWhile.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    pred = p$2;
                    super();
                    GenTraversableViewLike.DroppedWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTakenWhile(TraversableViewLike $this, Function1 p)
            {
                return $this. new TakenWhile(p) {

                    public void foreach(Function1 f)
                    {
                        GenTraversableViewLike.TakenWhile.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return GenTraversableViewLike.TakenWhile.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    pred = p$3;
                    super();
                    GenTraversableViewLike.TakenWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTaken(TraversableViewLike $this, int n)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(0, n));
            }

            public static Transformed newDropped(TraversableViewLike $this, int n)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(n, 0x7fffffff));
            }

            public static TraversableView filter(TraversableViewLike $this, Function1 p)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newFiltered(p));
            }

            public static TraversableView withFilter(TraversableViewLike $this, Function1 p)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newFiltered(p));
            }

            public static Tuple2 partition(TraversableViewLike $this, Function1 p)
            {
                return new Tuple2(scala$collection$TraversableViewLike$$asThis($this, $this.newFiltered(p)), scala$collection$TraversableViewLike$$asThis($this, $this.newFiltered($this. new Serializable(p) {

                    public final boolean apply(Object x$1)
                    {
                        return !BoxesRunTime.unboxToBoolean(p$4.apply(x$1));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 p$4;

            public 
            {
                this.p$4 = p$4;
                super();
            }
                }
)));
            }

            public static TraversableView init(TraversableViewLike $this)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newSliced(SliceInterval$.MODULE$.apply(0, $this.size() - 1)));
            }

            public static TraversableView drop(TraversableViewLike $this, int n)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newDropped(n));
            }

            public static TraversableView take(TraversableViewLike $this, int n)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newTaken(n));
            }

            public static TraversableView slice(TraversableViewLike $this, int from, int until)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newSliced(SliceInterval$.MODULE$.apply(from, until)));
            }

            public static TraversableView dropWhile(TraversableViewLike $this, Function1 p)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newDroppedWhile(p));
            }

            public static TraversableView takeWhile(TraversableViewLike $this, Function1 p)
            {
                return scala$collection$TraversableViewLike$$asThis($this, $this.newTakenWhile(p));
            }

            public static Tuple2 span(TraversableViewLike $this, Function1 p)
            {
                return new Tuple2(scala$collection$TraversableViewLike$$asThis($this, $this.newTakenWhile(p)), scala$collection$TraversableViewLike$$asThis($this, $this.newDroppedWhile(p)));
            }

            public static Tuple2 splitAt(TraversableViewLike $this, int n)
            {
                return new Tuple2(scala$collection$TraversableViewLike$$asThis($this, $this.newTaken(n)), scala$collection$TraversableViewLike$$asThis($this, $this.newDropped(n)));
            }

            public static Object scanLeft(TraversableViewLike $this, Object z, Function2 op, CanBuildFrom bf)
            {
                return $this.newForced($this. new Serializable(z, op) {

                    public final Seq apply()
                    {
                        return (Seq)$outer.thisSeq().scanLeft(z$1, op$1, Seq$.MODULE$.canBuildFrom());
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final TraversableViewLike $outer;
                    private final Object z$1;
                    private final Function2 op$1;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
                }
);
            }

            public static Object scanRight(TraversableViewLike $this, Object z, Function2 op, CanBuildFrom bf)
            {
                return $this.newForced($this. new Serializable(z, op) {

                    public final Seq apply()
                    {
                        return (Seq)$outer.thisSeq().scanRight(z$2, op$2, Seq$.MODULE$.canBuildFrom());
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final TraversableViewLike $outer;
                    private final Object z$2;
                    private final Function2 op$2;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    this.z$2 = z$2;
                    this.op$2 = op$2;
                    super();
                    return;
                }
            }
                }
);
            }

            public static Map groupBy(TraversableViewLike $this, Function1 f)
            {
                return $this.thisSeq().groupBy(f).mapValues($this. new Serializable() {

                    public final TraversableView apply(Seq xs)
                    {
                        return class.scala.collection.TraversableViewLike..asThis($outer, $outer.newForced(new Serializable(xs) {

                            public final Seq apply()
                            {
                                return xs$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final Seq xs$1;

                    public 
                    {
                        this.xs$1 = xs$1;
                        super();
                    }
                        }
));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Seq)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final TraversableViewLike $outer;

            public 
            {
                if(TraversableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TraversableViewLike.this;
                    super();
                    return;
                }
            }
                }
);
            }

            public static Tuple2 unzip(TraversableViewLike $this, Function1 asPair)
            {
                return new Tuple2($this.newMapped($this. new Serializable(asPair) {

                    public final Object apply(Object x)
                    {
                        return ((Tuple2)asPair$1.apply(x))._1();
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 asPair$1;

            public 
            {
                this.asPair$1 = asPair$1;
                super();
            }
                }
), $this.newMapped($this. new Serializable(asPair) {

                    public final Object apply(Object x)
                    {
                        return ((Tuple2)asPair$1.apply(x))._2();
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 asPair$1;

            public 
            {
                this.asPair$1 = asPair$1;
                super();
            }
                }
));
            }

            public static Tuple3 unzip3(TraversableViewLike $this, Function1 asTriple)
            {
                return new Tuple3($this.newMapped($this. new Serializable(asTriple) {

                    public final Object apply(Object x)
                    {
                        return ((Tuple3)asTriple$1.apply(x))._1();
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 asTriple$1;

            public 
            {
                this.asTriple$1 = asTriple$1;
                super();
            }
                }
), $this.newMapped($this. new Serializable(asTriple) {

                    public final Object apply(Object x)
                    {
                        return ((Tuple3)asTriple$1.apply(x))._2();
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 asTriple$1;

            public 
            {
                this.asTriple$1 = asTriple$1;
                super();
            }
                }
), $this.newMapped($this. new Serializable(asTriple) {

                    public final Object apply(Object x)
                    {
                        return ((Tuple3)asTriple$1.apply(x))._3();
                    }

                    public static final long serialVersionUID = 0L;
                    private final Function1 asTriple$1;

            public 
            {
                this.asTriple$1 = asTriple$1;
                super();
            }
                }
));
            }

            public static String toString(TraversableViewLike $this)
            {
                return $this.viewToString();
            }

            public static void $init$(TraversableViewLike traversableviewlike)
            {
            }
        }


        public Option headOption()
        {
            return Transformed.class.headOption(this);
        }

        public Option lastOption()
        {
            return Transformed.class.lastOption(this);
        }

        public String stringPrefix()
        {
            return Transformed.class.stringPrefix(this);
        }

        public String toString()
        {
            return Transformed.class.toString(this);
        }

        private Object underlying$lzycompute()
        {
            AbstractTransformed abstracttransformed = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = GenTraversableViewLike.Transformed.class.underlying(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            abstracttransformed;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public final String viewIdString()
        {
            return GenTraversableViewLike.Transformed.class.viewIdString(this);
        }

        public Builder newBuilder()
        {
            return class.newBuilder(this);
        }

        public String viewIdentifier()
        {
            return class.viewIdentifier(this);
        }

        public Object force(CanBuildFrom bf)
        {
            return class.force(this, bf);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return class..plus.plus(this, xs, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return class.flatMap(this, f, bf);
        }

        public Transformed flatten(Function1 asTraversable)
        {
            return class.flatten(this, asTraversable);
        }

        public Transformed newForced(Function0 xs)
        {
            return class.newForced(this, xs);
        }

        public Transformed newAppended(GenTraversable that)
        {
            return class.newAppended(this, that);
        }

        public Transformed newMapped(Function1 f)
        {
            return class.newMapped(this, f);
        }

        public Transformed newFlatMapped(Function1 f)
        {
            return class.newFlatMapped(this, f);
        }

        public Transformed newFiltered(Function1 p)
        {
            return class.newFiltered(this, p);
        }

        public Transformed newSliced(SliceInterval _endpoints)
        {
            return class.newSliced(this, _endpoints);
        }

        public Transformed newDroppedWhile(Function1 p)
        {
            return class.newDroppedWhile(this, p);
        }

        public Transformed newTakenWhile(Function1 p)
        {
            return class.newTakenWhile(this, p);
        }

        public Transformed newTaken(int n)
        {
            return class.newTaken(this, n);
        }

        public Transformed newDropped(int n)
        {
            return class.newDropped(this, n);
        }

        public TraversableView filter(Function1 p)
        {
            return class.filter(this, p);
        }

        public TraversableView withFilter(Function1 p)
        {
            return class.withFilter(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return class.partition(this, p);
        }

        public TraversableView init()
        {
            return class.init(this);
        }

        public TraversableView drop(int n)
        {
            return class.drop(this, n);
        }

        public TraversableView take(int n)
        {
            return class.take(this, n);
        }

        public TraversableView slice(int from, int until)
        {
            return class.slice(this, from, until);
        }

        public TraversableView dropWhile(Function1 p)
        {
            return class.dropWhile(this, p);
        }

        public TraversableView takeWhile(Function1 p)
        {
            return class.takeWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return class.span(this, p);
        }

        public Tuple2 splitAt(int n)
        {
            return class.splitAt(this, n);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanRight(this, z, op, bf);
        }

        public Map groupBy(Function1 f)
        {
            return class.groupBy(this, f);
        }

        public Tuple2 unzip(Function1 asPair)
        {
            return class.unzip(this, asPair);
        }

        public Tuple3 unzip3(Function1 asTriple)
        {
            return class.unzip3(this, asTriple);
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
            return TraversableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return TraversableLike.class.isTraversableAgain(this);
        }

        public Traversable thisCollection()
        {
            return TraversableLike.class.thisCollection(this);
        }

        public Traversable toCollection(Object repr)
        {
            return TraversableLike.class.toCollection(this, repr);
        }

        public Combiner parCombiner()
        {
            return TraversableLike.class.parCombiner(this);
        }

        public boolean isEmpty()
        {
            return TraversableLike.class.isEmpty(this);
        }

        public boolean hasDefiniteSize()
        {
            return TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object filterNot(Function1 p)
        {
            return TraversableLike.class.filterNot(this, p);
        }

        public boolean forall(Function1 p)
        {
            return TraversableLike.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return TraversableLike.class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return TraversableLike.class.find(this, p);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object head()
        {
            return TraversableLike.class.head(this);
        }

        public Object tail()
        {
            return TraversableLike.class.tail(this);
        }

        public Object last()
        {
            return TraversableLike.class.last(this);
        }

        public Object sliceWithKnownDelta(int from, int until, int delta)
        {
            return TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
        }

        public Object sliceWithKnownBound(int from, int until)
        {
            return TraversableLike.class.sliceWithKnownBound(this, from, until);
        }

        public Iterator tails()
        {
            return TraversableLike.class.tails(this);
        }

        public Iterator inits()
        {
            return TraversableLike.class.inits(this);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            TraversableLike.class.copyToArray(this, xs, start, len);
        }

        public Traversable toTraversable()
        {
            return TraversableLike.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return TraversableLike.class.toIterator(this);
        }

        public Stream toStream()
        {
            return TraversableLike.class.toStream(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return TraversableLike.class.to(this, cbf);
        }

        public TraversableView view()
        {
            return TraversableLike.class.view(this);
        }

        public TraversableView view(int from, int until)
        {
            return TraversableLike.class.view(this, from, until);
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

        public TraversableViewLike scala$collection$TraversableViewLike$AbstractTransformed$$$outer()
        {
            return $outer;
        }

        public TraversableViewLike scala$collection$TraversableViewLike$Transformed$$$outer()
        {
            return scala$collection$TraversableViewLike$AbstractTransformed$$$outer();
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
        {
            return scala$collection$TraversableViewLike$AbstractTransformed$$$outer();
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

        public final TraversableViewLike $outer;
        private final Object underlying;
        private volatile boolean bitmap$0;

        public AbstractTransformed()
        {
            if(TraversableViewLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = TraversableViewLike.this;
                super();
                GenTraversableOnce.class.$init$(this);
                TraversableOnce.class.$init$(this);
                Parallelizable.class.$init$(this);
                TraversableLike.class.$init$(this);
                scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                GenTraversable.class.$init$(this);
                Traversable.class.$init$(this);
                ViewMkString.class.$init$(this);
                GenTraversableViewLike.class.$init$(this);
                class..init.(this);
                GenTraversableViewLike.Transformed.class.$init$(this);
                Transformed.class..init.(this);
                return;
            }
        }
    }


    public abstract Builder newBuilder();

    public abstract Object underlying();

    public abstract String viewIdentifier();

    public abstract String viewIdString();

    public abstract String stringPrefix();

    public abstract Object force(CanBuildFrom canbuildfrom);

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Transformed flatten(Function1 function1);

    public abstract Transformed newForced(Function0 function0);

    public abstract Transformed newAppended(GenTraversable gentraversable);

    public abstract Transformed newMapped(Function1 function1);

    public abstract Transformed newFlatMapped(Function1 function1);

    public abstract Transformed newFiltered(Function1 function1);

    public abstract Transformed newSliced(SliceInterval sliceinterval);

    public abstract Transformed newDroppedWhile(Function1 function1);

    public abstract Transformed newTakenWhile(Function1 function1);

    public abstract Transformed newTaken(int i);

    public abstract Transformed newDropped(int i);

    public abstract TraversableView filter(Function1 function1);

    public abstract TraversableView withFilter(Function1 function1);

    public abstract Tuple2 partition(Function1 function1);

    public abstract TraversableView init();

    public abstract TraversableView drop(int i);

    public abstract TraversableView take(int i);

    public abstract TraversableView slice(int i, int j);

    public abstract TraversableView dropWhile(Function1 function1);

    public abstract TraversableView takeWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract Tuple2 splitAt(int i);

    public abstract Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Map groupBy(Function1 function1);

    public abstract Tuple2 unzip(Function1 function1);

    public abstract Tuple3 unzip3(Function1 function1);

    public abstract String toString();
}
