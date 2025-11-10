// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableViewLike.scala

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
import scala.collection.immutable.Stream$;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection:
//            Iterable, TraversableView, GenIterableViewLike, GenIterable, 
//            GenTraversable, IterableView, Iterator, TraversableViewLike, 
//            TraversableOnce, TraversableLike, IterableLike, GenTraversableViewLike, 
//            GenTraversableOnce, Seq, Traversable, Parallel, 
//            GenMap, GenSet, GenSeq

public interface IterableViewLike
    extends Iterable, TraversableView, GenIterableViewLike
{
    public interface Forced
        extends TraversableViewLike.Forced, GenIterableViewLike.Forced, Transformed
    {
    }

    public interface Sliced
        extends TraversableViewLike.Sliced, GenIterableViewLike.Sliced, Transformed
    {
    }

    public interface Mapped
        extends TraversableViewLike.Mapped, GenIterableViewLike.Mapped, Transformed
    {
    }

    public interface Zipped
        extends Transformed, GenIterableViewLike.Zipped
    {
    }

    public interface Appended
        extends TraversableViewLike.Appended, GenIterableViewLike.Appended, Transformed
    {
    }

    public interface Filtered
        extends TraversableViewLike.Filtered, GenIterableViewLike.Filtered, Transformed
    {
    }

    public interface EmptyView
        extends Transformed, TraversableViewLike.EmptyView, GenIterableViewLike.EmptyView
    {
    }

    public interface ZippedAll
        extends Transformed, GenIterableViewLike.ZippedAll
    {
    }

    public interface FlatMapped
        extends TraversableViewLike.FlatMapped, GenIterableViewLike.FlatMapped, Transformed
    {
    }

    public interface TakenWhile
        extends TraversableViewLike.TakenWhile, GenIterableViewLike.TakenWhile, Transformed
    {
    }

    public interface Transformed
        extends IterableView, TraversableViewLike.Transformed, GenIterableViewLike.Transformed
    {

        public abstract Iterator iterator();

        public abstract void foreach(Function1 function1);

        public abstract String toString();

        public abstract IterableViewLike scala$collection$IterableViewLike$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends TraversableViewLike.DroppedWhile, GenIterableViewLike.DroppedWhile, Transformed
    {
    }

    public abstract class Transformed.class
    {

        public static void foreach(Transformed $this, Function1 f)
        {
            $this.iterator().foreach(f);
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

            public static IterableView scala$collection$IterableViewLike$$asThis(IterableViewLike $this, Transformed xs)
            {
                return xs;
            }

            public static Transformed newZipped(IterableViewLike $this, GenIterable that)
            {
                return $this. new Zipped(that) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Zipped.class.iterator(this);
                    }

                    public final String viewIdentifier()
                    {
                        return GenIterableViewLike.Zipped.class.viewIdentifier(this);
                    }

                    public GenIterable other()
                    {
                        return other;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Zipped$$$outer()
                    {
                        return $outer;
                    }

                    private final GenIterable other;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    other = that$1;
                    super();
                    GenIterableViewLike.Zipped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newZippedAll(IterableViewLike $this, GenIterable that, Object _thisElem, Object _thatElem)
            {
                return $this. new ZippedAll(that, _thisElem, _thatElem) {

                    public final String viewIdentifier()
                    {
                        return GenIterableViewLike.ZippedAll.class.viewIdentifier(this);
                    }

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.ZippedAll.class.iterator(this);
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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$ZippedAll$$$outer()
                    {
                        return $outer;
                    }

                    private final GenIterable other;
                    private final Object thisElem;
                    private final Object thatElem;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    other = that$2;
                    thisElem = _thisElem$1;
                    thatElem = _thatElem$1;
                    super();
                    GenIterableViewLike.ZippedAll.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newForced(IterableViewLike $this, Function0 xs)
            {
                return $this. new Forced(xs) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Forced.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    private final GenSeq forced;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    GenSeq forced = (GenSeq)xs$1.apply();
                    this.forced = forced;
                    super();
                    GenTraversableViewLike.Forced.class.$init$(this);
                    GenIterableViewLike.Forced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newAppended(IterableViewLike $this, GenTraversable that)
            {
                return $this. new Appended(that) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Appended.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    private final GenTraversable rest;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    rest = that$3;
                    super();
                    GenTraversableViewLike.Appended.class.$init$(this);
                    GenIterableViewLike.Appended.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newMapped(IterableViewLike $this, Function1 f)
            {
                return $this. new Mapped(f) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Mapped.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 mapping;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    mapping = f$1;
                    super();
                    GenTraversableViewLike.Mapped.class.$init$(this);
                    GenIterableViewLike.Mapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFlatMapped(IterableViewLike $this, Function1 f)
            {
                return $this. new FlatMapped(f) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.FlatMapped.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 mapping;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    mapping = f$2;
                    super();
                    GenTraversableViewLike.FlatMapped.class.$init$(this);
                    GenIterableViewLike.FlatMapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFiltered(IterableViewLike $this, Function1 p)
            {
                return $this. new Filtered(p) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Filtered.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    pred = p$1;
                    super();
                    GenTraversableViewLike.Filtered.class.$init$(this);
                    GenIterableViewLike.Filtered.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newSliced(IterableViewLike $this, SliceInterval _endpoints)
            {
                return $this. new Sliced(_endpoints) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.Sliced.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    private final SliceInterval endpoints;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    endpoints = _endpoints$1;
                    super();
                    GenTraversableViewLike.Sliced.class.$init$(this);
                    GenIterableViewLike.Sliced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newDroppedWhile(IterableViewLike $this, Function1 p)
            {
                return $this. new DroppedWhile(p) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.DroppedWhile.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    pred = p$2;
                    super();
                    GenTraversableViewLike.DroppedWhile.class.$init$(this);
                    GenIterableViewLike.DroppedWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTakenWhile(IterableViewLike $this, Function1 p)
            {
                return $this. new TakenWhile(p) {

                    public Iterator iterator()
                    {
                        return GenIterableViewLike.TakenWhile.class.iterator(this);
                    }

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

                    public GenIterableViewLike scala$collection$GenIterableViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    private final Function1 pred;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    pred = p$3;
                    super();
                    GenTraversableViewLike.TakenWhile.class.$init$(this);
                    GenIterableViewLike.TakenWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTaken(IterableViewLike $this, int n)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(0, n));
            }

            public static Transformed newDropped(IterableViewLike $this, int n)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(n, 0x7fffffff));
            }

            public static IterableView drop(IterableViewLike $this, int n)
            {
                return scala$collection$IterableViewLike$$asThis($this, $this.newDropped(n));
            }

            public static IterableView take(IterableViewLike $this, int n)
            {
                return scala$collection$IterableViewLike$$asThis($this, $this.newTaken(n));
            }

            public static Object zip(IterableViewLike $this, GenIterable that, CanBuildFrom bf)
            {
                return $this.newZipped(that);
            }

            public static Object zipWithIndex(IterableViewLike $this, CanBuildFrom bf)
            {
                return $this.zip(Stream$.MODULE$.from(0), bf);
            }

            public static Object zipAll(IterableViewLike $this, GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
            {
                return $this.newZippedAll(that, thisElem, thatElem);
            }

            public static Iterator grouped(IterableViewLike $this, int size)
            {
                return $this.iterator().grouped(size).map($this. new Serializable() {

                    public final IterableView apply(Seq x)
                    {
                        return $outer.newForced(new Serializable(x) {

                            public final Seq apply()
                            {
                                return x$1;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final Seq x$1;

                    public 
                    {
                        this.x$1 = x$1;
                        super();
                    }
                        }
);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Seq)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    super();
                    return;
                }
            }
                }
);
            }

            public static Iterator sliding(IterableViewLike $this, int size, int step)
            {
                return $this.iterator().sliding(size, step).map($this. new Serializable() {

                    public final IterableView apply(Seq x)
                    {
                        return $outer.newForced(new Serializable(x) {

                            public final Seq apply()
                            {
                                return x$2;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final Seq x$2;

                    public 
                    {
                        this.x$2 = x$2;
                        super();
                    }
                        }
);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Seq)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final IterableViewLike $outer;

            public 
            {
                if(IterableViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableViewLike.this;
                    super();
                    return;
                }
            }
                }
);
            }

            public static String stringPrefix(IterableViewLike $this)
            {
                return "IterableView";
            }

            public static void $init$(IterableViewLike iterableviewlike)
            {
            }
        }


        public void foreach(Function1 f)
        {
            Transformed.class.foreach(this, f);
        }

        public String toString()
        {
            return Transformed.class.toString(this);
        }

        public boolean isEmpty()
        {
            return GenIterableViewLike.Transformed.class.isEmpty(this);
        }

        public Transformed newZipped(GenIterable that)
        {
            return class.newZipped(this, that);
        }

        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return class.newZippedAll(this, that, _thisElem, _thatElem);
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

        public IterableView drop(int n)
        {
            return class.drop(this, n);
        }

        public IterableView take(int n)
        {
            return class.take(this, n);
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

        public Iterator grouped(int size)
        {
            return class.grouped(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return class.sliding(this, size, step);
        }

        public String stringPrefix()
        {
            return class.stringPrefix(this);
        }

        public Option headOption()
        {
            return TraversableViewLike.Transformed.class.headOption(this);
        }

        public Option lastOption()
        {
            return TraversableViewLike.Transformed.class.lastOption(this);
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
            return TraversableViewLike.class.newBuilder(this);
        }

        public String viewIdentifier()
        {
            return TraversableViewLike.class.viewIdentifier(this);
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
            return Iterable.class.companion(this);
        }

        public Iterable seq()
        {
            return Iterable.class.seq(this);
        }

        public Iterable thisCollection()
        {
            return IterableLike.class.thisCollection(this);
        }

        public Iterable toCollection(Object repr)
        {
            return IterableLike.class.toCollection(this, repr);
        }

        public boolean forall(Function1 p)
        {
            return IterableLike.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return IterableLike.class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return IterableLike.class.find(this, p);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return IterableLike.class.foldRight(this, z, op);
        }

        public Object reduceRight(Function2 op)
        {
            return IterableLike.class.reduceRight(this, op);
        }

        public Iterable toIterable()
        {
            return IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return IterableLike.class.toIterator(this);
        }

        public Object head()
        {
            return IterableLike.class.head(this);
        }

        public Iterator sliding(int size)
        {
            return IterableLike.class.sliding(this, size);
        }

        public Object takeRight(int n)
        {
            return IterableLike.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return IterableLike.class.dropRight(this, n);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            IterableLike.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return IterableLike.class.sameElements(this, that);
        }

        public Stream toStream()
        {
            return IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return IterableLike.class.canEqual(this, that);
        }

        public IterableView view()
        {
            return IterableLike.class.view(this);
        }

        public IterableView view(int from, int until)
        {
            return IterableLike.class.view(this, from, until);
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

        public Combiner parCombiner()
        {
            return TraversableLike.class.parCombiner(this);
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

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return TraversableLike.class.scan(this, z, op, cbf);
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

        public Traversable toTraversable()
        {
            return TraversableLike.class.toTraversable(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return TraversableLike.class.to(this, cbf);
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

        public Object reduceLeft(Function2 op)
        {
            return TraversableOnce.class.reduceLeft(this, op);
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

        public IterableViewLike scala$collection$IterableViewLike$AbstractTransformed$$$outer()
        {
            return $outer;
        }

        public IterableViewLike scala$collection$IterableViewLike$Transformed$$$outer()
        {
            return scala$collection$IterableViewLike$AbstractTransformed$$$outer();
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
        {
            return scala$collection$IterableViewLike$AbstractTransformed$$$outer();
        }

        public TraversableViewLike scala$collection$TraversableViewLike$Transformed$$$outer()
        {
            return scala$collection$IterableViewLike$AbstractTransformed$$$outer();
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
        {
            return scala$collection$IterableViewLike$AbstractTransformed$$$outer();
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

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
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

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile TraversableView take(int n)
        {
            return take(n);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile TraversableView drop(int n)
        {
            return drop(n);
        }

        public volatile TraversableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile TraversableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile TraversableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile TraversableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile TraversableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile TraversableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile TraversableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile TraversableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public final IterableViewLike $outer;
        private final Object underlying;
        private volatile boolean bitmap$0;

        public AbstractTransformed()
        {
            if(IterableViewLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableViewLike.this;
                super();
                GenTraversableOnce.class.$init$(this);
                TraversableOnce.class.$init$(this);
                Parallelizable.class.$init$(this);
                TraversableLike.class.$init$(this);
                scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                GenTraversable.class.$init$(this);
                Traversable.class.$init$(this);
                GenIterable.class.$init$(this);
                IterableLike.class.$init$(this);
                Iterable.class.$init$(this);
                ViewMkString.class.$init$(this);
                GenTraversableViewLike.class.$init$(this);
                TraversableViewLike.class.$init$(this);
                GenTraversableViewLike.Transformed.class.$init$(this);
                TraversableViewLike.Transformed.class.$init$(this);
                GenIterableViewLike.class.$init$(this);
                class..init.(this);
                GenIterableViewLike.Transformed.class.$init$(this);
                Transformed.class..init.(this);
                return;
            }
        }
    }


    public abstract Transformed newZipped(GenIterable geniterable);

    public abstract Transformed newZippedAll(GenIterable geniterable, Object obj, Object obj1);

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

    public abstract IterableView drop(int i);

    public abstract IterableView take(int i);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);

    public abstract Iterator grouped(int i);

    public abstract Iterator sliding(int i, int j);

    public abstract String stringPrefix();
}
