// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeqView.scala

package scala.collection.mutable;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.Predef$;
import scala.Tuple2;
import scala.collection.GenIterable;
import scala.collection.GenIterableViewLike;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenSeqViewLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableViewLike;
import scala.collection.IndexedSeq;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.IterableViewLike;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.SeqView;
import scala.collection.SeqViewLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.TraversableViewLike;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.SliceInterval;
import scala.collection.generic.SliceInterval$;
import scala.collection.parallel.Combiner;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.mutable:
//            IndexedSeq, IndexedSeqOptimized, IndexedSeqLike, Buffer, 
//            SeqLike, Traversable, Iterable, Seq, 
//            IndexedSeqView$, Builder

public interface IndexedSeqView
    extends scala.collection.mutable.IndexedSeq, IndexedSeqOptimized, SeqView
{
    public interface Sliced
        extends scala.collection.SeqViewLike.Sliced, Transformed
    {

        public abstract int length();

        public abstract void update(int i, Object obj);

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$Sliced$$$outer();
    }

    public interface Filtered
        extends scala.collection.SeqViewLike.Filtered, Transformed
    {

        public abstract void update(int i, Object obj);

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$Filtered$$$outer();
    }

    public interface Reversed
        extends scala.collection.SeqViewLike.Reversed, Transformed
    {

        public abstract void update(int i, Object obj);

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$Reversed$$$outer();
    }

    public interface TakenWhile
        extends scala.collection.SeqViewLike.TakenWhile, Transformed
    {

        public abstract void update(int i, Object obj);

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$TakenWhile$$$outer();
    }

    public interface Transformed
        extends IndexedSeqView, scala.collection.SeqViewLike.Transformed
    {

        public abstract void update(int i, Object obj);

        public abstract String toString();

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends scala.collection.SeqViewLike.DroppedWhile, Transformed
    {

        public abstract void update(int i, Object obj);

        public abstract IndexedSeqView scala$collection$mutable$IndexedSeqView$DroppedWhile$$$outer();
    }

    public abstract class Sliced.class
    {

        public static int length(Sliced $this)
        {
            return $this.endpoints().width();
        }

        public static void update(Sliced $this, int idx, Object elem)
        {
            if(idx + $this.from() < $this.until())
            {
                $this.outer().update(idx + $this.from(), elem);
                return;
            } else
            {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
            }
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Filtered.class
    {

        public static void update(Filtered $this, int idx, Object elem)
        {
            $this.outer().update($this.index()[idx], elem);
        }

        public static void $init$(Filtered filtered)
        {
        }
    }

    public abstract class Reversed.class
    {

        public static void update(Reversed $this, int idx, Object elem)
        {
            $this.outer().update($this.outer().length() - 1 - idx, elem);
        }

        public static void $init$(Reversed reversed)
        {
        }
    }

    public abstract class TakenWhile.class
    {

        public static void update(TakenWhile $this, int idx, Object elem)
        {
            if(idx < $this.len())
            {
                $this.outer().update(idx, elem);
                return;
            } else
            {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
            }
        }

        public static void $init$(TakenWhile takenwhile)
        {
        }
    }

    public abstract class Transformed.class
    {

        public static String toString(Transformed $this)
        {
            return $this.viewToString();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }

    public abstract class DroppedWhile.class
    {

        public static void update(DroppedWhile $this, int idx, Object elem)
        {
            if(idx >= 0)
            {
                $this.outer().update(idx + $this.start(), elem);
                return;
            } else
            {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
            }
        }

        public static void $init$(DroppedWhile droppedwhile)
        {
        }
    }

    public abstract class AbstractTransformed extends scala.collection.SeqViewLike.AbstractTransformed
        implements Transformed
    {
        private class class
        {

            public static Transformed newFiltered(IndexedSeqView $this, Function1 p)
            {
                return $this. new Filtered(p) {

                    public void update(int idx, Object elem)
                    {
                        Filtered.class.update(this, idx, elem);
                    }

                    private int[] index$lzycompute()
                    {
                        .anon._cls1 _lcls1 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            index = scala.collection.GenSeqViewLike.Filtered.class.index(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return index;
                        _lcls1;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public int[] index()
                    {
                        return bitmap$0 ? index : index$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Filtered.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Filtered.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.Filtered.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.Filtered.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.Filtered.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public IndexedSeqView scala$collection$mutable$IndexedSeqView$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Filtered$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Function1 pred;
                    private final IndexedSeqView $outer;
                    private final int index[];
                    private volatile boolean bitmap$0;

            public 
            {
                if(IndexedSeqView.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqView.this;
                    pred = p$1;
                    super();
                    scala.collection.GenTraversableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenIterableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenSeqViewLike.Filtered.class.$init$(this);
                    Filtered.class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newSliced(IndexedSeqView $this, SliceInterval _endpoints)
            {
                return $this. new Sliced(_endpoints) {

                    public int length()
                    {
                        return Sliced.class.length(this);
                    }

                    public void update(int idx, Object elem)
                    {
                        Sliced.class.update(this, idx, elem);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Sliced.class.apply(this, idx);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenSeqViewLike.Sliced.class.foreach(this, f);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenSeqViewLike.Sliced.class.iterator(this);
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

                    public SliceInterval endpoints()
                    {
                        return endpoints;
                    }

                    public IndexedSeqView scala$collection$mutable$IndexedSeqView$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final SliceInterval endpoints;
                    private final IndexedSeqView $outer;

            public 
            {
                if(IndexedSeqView.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqView.this;
                    endpoints = _endpoints$1;
                    super();
                    scala.collection.GenTraversableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenIterableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenSeqViewLike.Sliced.class.$init$(this);
                    Sliced.class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newDroppedWhile(IndexedSeqView $this, Function1 p)
            {
                return $this. new DroppedWhile(p) {

                    public void update(int idx, Object elem)
                    {
                        DroppedWhile.class.update(this, idx, elem);
                    }

                    private int start$lzycompute()
                    {
                        .anon._cls3 _lcls3 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            start = scala.collection.GenSeqViewLike.DroppedWhile.class.start(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return start;
                        _lcls3;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public int start()
                    {
                        return bitmap$0 ? start : start$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.DroppedWhile.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.DroppedWhile.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.DroppedWhile.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.DroppedWhile.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.DroppedWhile.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public IndexedSeqView scala$collection$mutable$IndexedSeqView$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$DroppedWhile$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Function1 pred;
                    private final IndexedSeqView $outer;
                    private final int start;
                    private volatile boolean bitmap$0;

            public 
            {
                if(IndexedSeqView.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqView.this;
                    pred = p$2;
                    super();
                    scala.collection.GenTraversableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.DroppedWhile.class.$init$(this);
                    DroppedWhile.class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTakenWhile(IndexedSeqView $this, Function1 p)
            {
                return $this. new TakenWhile(p) {

                    public void update(int idx, Object elem)
                    {
                        TakenWhile.class.update(this, idx, elem);
                    }

                    private int len$lzycompute()
                    {
                        .anon._cls4 _lcls4 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            len = scala.collection.GenSeqViewLike.TakenWhile.class.len(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return len;
                        _lcls4;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public int len()
                    {
                        return bitmap$0 ? len : len$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.TakenWhile.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.TakenWhile.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.TakenWhile.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.TakenWhile.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.TakenWhile.class.viewIdentifier(this);
                    }

                    public Function1 pred()
                    {
                        return pred;
                    }

                    public IndexedSeqView scala$collection$mutable$IndexedSeqView$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$TakenWhile$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Function1 pred;
                    private final IndexedSeqView $outer;
                    private final int len;
                    private volatile boolean bitmap$0;

            public 
            {
                if(IndexedSeqView.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqView.this;
                    pred = p$3;
                    super();
                    scala.collection.GenTraversableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.TakenWhile.class.$init$(this);
                    TakenWhile.class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newReversed(IndexedSeqView $this)
            {
                return $this. new Reversed() {

                    public void update(int idx, Object elem)
                    {
                        Reversed.class.update(this, idx, elem);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenSeqViewLike.Reversed.class.iterator(this);
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Reversed.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Reversed.class.apply(this, idx);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenSeqViewLike.Reversed.class.viewIdentifier(this);
                    }

                    public IndexedSeqView scala$collection$mutable$IndexedSeqView$Reversed$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Reversed$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final IndexedSeqView $outer;

            public 
            {
                if(IndexedSeqView.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqView.this;
                    super();
                    scala.collection.GenSeqViewLike.Reversed.class.$init$(this);
                    Reversed.class..init.(this);
                    return;
                }
            }
                }
;
            }

            private static IndexedSeqView asThis(IndexedSeqView $this, Transformed xs)
            {
                return xs;
            }

            public static IndexedSeqView filter(IndexedSeqView $this, Function1 p)
            {
                return $this.newFiltered(p);
            }

            public static IndexedSeqView init(IndexedSeqView $this)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(0, $this.length() - 1));
            }

            public static IndexedSeqView drop(IndexedSeqView $this, int n)
            {
                return $this.newSliced(SliceInterval$.MODULE$.apply(n, $this.length()));
            }

            public static IndexedSeqView take(IndexedSeqView $this, int n)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return $this.newSliced(SliceInterval$.MODULE$.apply(0, RichInt$.MODULE$.min$extension(n, $this.length())));
            }

            public static IndexedSeqView slice(IndexedSeqView $this, int from, int until)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return $this.newSliced(SliceInterval$.MODULE$.apply(from, RichInt$.MODULE$.min$extension(until, $this.length())));
            }

            public static IndexedSeqView dropWhile(IndexedSeqView $this, Function1 p)
            {
                return $this.newDroppedWhile(p);
            }

            public static IndexedSeqView takeWhile(IndexedSeqView $this, Function1 p)
            {
                return $this.newTakenWhile(p);
            }

            public static Tuple2 span(IndexedSeqView $this, Function1 p)
            {
                return new Tuple2($this.newTakenWhile(p), $this.newDroppedWhile(p));
            }

            public static Tuple2 splitAt(IndexedSeqView $this, int n)
            {
                return new Tuple2($this.take(n), $this.drop(n));
            }

            public static IndexedSeqView reverse(IndexedSeqView $this)
            {
                return $this.newReversed();
            }

            public static void $init$(IndexedSeqView indexedseqview)
            {
            }
        }


        public String toString()
        {
            return Transformed.class.toString(this);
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

        public Transformed newReversed()
        {
            return class.newReversed(this);
        }

        public IndexedSeqView filter(Function1 p)
        {
            return class.filter(this, p);
        }

        public IndexedSeqView init()
        {
            return class.init(this);
        }

        public IndexedSeqView drop(int n)
        {
            return class.drop(this, n);
        }

        public IndexedSeqView take(int n)
        {
            return class.take(this, n);
        }

        public IndexedSeqView slice(int from, int until)
        {
            return class.slice(this, from, until);
        }

        public IndexedSeqView dropWhile(Function1 p)
        {
            return class.dropWhile(this, p);
        }

        public IndexedSeqView takeWhile(Function1 p)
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

        public IndexedSeqView reverse()
        {
            return class.reverse(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceRight(Function2 op)
        {
            return scala.collection.IterableLike.class.reduceRight(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IterableViewLike.class.zip(this, that, bf);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$head()
        {
            return scala.collection.IterableLike.class.head(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$tail()
        {
            return scala.collection.TraversableLike.class.tail(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$last()
        {
            return scala.collection.TraversableLike.class.last(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$init()
        {
            return scala.collection.TraversableViewLike.class.init(this);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$sameElements(GenIterable that)
        {
            return scala.collection.IterableLike.class.sameElements(this, that);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$endsWith(GenSeq that)
        {
            return scala.collection.SeqLike.class.endsWith(this, that);
        }

        public boolean isEmpty()
        {
            return scala.collection.IndexedSeqOptimized.class.isEmpty(this);
        }

        public void foreach(Function1 f)
        {
            scala.collection.IndexedSeqOptimized.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.find(this, p);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceRight(this, op);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IndexedSeqOptimized.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return scala.collection.IndexedSeqOptimized.class.zipWithIndex(this, bf);
        }

        public Object head()
        {
            return scala.collection.IndexedSeqOptimized.class.head(this);
        }

        public Object tail()
        {
            return scala.collection.IndexedSeqOptimized.class.tail(this);
        }

        public Object last()
        {
            return scala.collection.IndexedSeqOptimized.class.last(this);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            scala.collection.IndexedSeqOptimized.class.copyToArray(this, xs, start, len);
        }

        public int lengthCompare(int len)
        {
            return scala.collection.IndexedSeqOptimized.class.lengthCompare(this, len);
        }

        public int segmentLength(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return scala.collection.IndexedSeqOptimized.class.lastIndexWhere(this, p, end);
        }

        public Iterator reverseIterator()
        {
            return scala.collection.IndexedSeqOptimized.class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return scala.collection.IndexedSeqOptimized.class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return scala.collection.IndexedSeqOptimized.class.endsWith(this, that);
        }

        public GenericCompanion companion()
        {
            return IndexedSeq.class.companion(this);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public scala.collection.mutable.IndexedSeq thisCollection()
        {
            return IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return IndexedSeqLike.class.toCollection(this, repr);
        }

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public int hashCode()
        {
            return scala.collection.IndexedSeqLike.class.hashCode(this);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public Combiner parCombiner()
        {
            return SeqLike.class.parCombiner(this);
        }

        public scala.collection.mutable.SeqLike transform(Function1 f)
        {
            return SeqLike.class.transform(this, f);
        }

        public Object scala$collection$mutable$Cloneable$$super$clone()
        {
            return super.clone();
        }

        public Object clone()
        {
            return Cloneable.class.clone(this);
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$AbstractTransformed$$$outer()
        {
            return (IndexedSeqView)$outer;
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$Transformed$$$outer()
        {
            return scala$collection$mutable$IndexedSeqView$AbstractTransformed$$$outer();
        }

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt(BoxesRunTime.unboxToInt(x));
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile FilterMonadic withFilter(Function1 p)
        {
            return withFilter(p);
        }

        public volatile GenTraversable flatten(Function1 asTraversable)
        {
            return flatten(asTraversable);
        }

        public volatile Object sorted(Ordering ord)
        {
            return sorted(ord);
        }

        public volatile Object intersect(GenSeq that)
        {
            return intersect(that);
        }

        public volatile Object diff(GenSeq that)
        {
            return diff(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile scala.collection.IterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.IterableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile scala.collection.IterableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile scala.collection.IterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile scala.collection.IterableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile IterableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile SeqView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile IterableView view()
        {
            return view();
        }

        public volatile SeqView view()
        {
            return view();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
        }

        public volatile Iterable thisCollection()
        {
            return thisCollection();
        }

        public volatile Seq thisCollection()
        {
            return thisCollection();
        }

        public volatile IndexedSeq thisCollection()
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

        public volatile Iterable seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Traversable seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Iterable seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile SeqView reverse()
        {
            return reverse();
        }

        public volatile Object reverse()
        {
            return reverse();
        }

        public volatile TraversableView takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile Object takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile TraversableView dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile Object dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile TraversableView slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Object slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile TraversableView take(int n)
        {
            return take(n);
        }

        public volatile IterableView take(int n)
        {
            return take(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile TraversableView drop(int n)
        {
            return drop(n);
        }

        public volatile IterableView drop(int n)
        {
            return drop(n);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile TraversableView init()
        {
            return init();
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile Object filter(Function1 p)
        {
            return filter(p);
        }

        public volatile TraversableView filter(Function1 p)
        {
            return filter(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newReversed()
        {
            return newReversed();
        }

        public volatile scala.collection.TraversableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.IterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.SeqViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public AbstractTransformed()
        {
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            Cloneable.class.$init$(this);
            SeqLike.class.$init$(this);
            Seq.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeq.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            IndexedSeq.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            class..init.(this);
            Transformed.class..init.(this);
        }
    }


    public abstract void update(int i, Object obj);

    public abstract Transformed newFiltered(Function1 function1);

    public abstract Transformed newSliced(SliceInterval sliceinterval);

    public abstract Transformed newDroppedWhile(Function1 function1);

    public abstract Transformed newTakenWhile(Function1 function1);

    public abstract Transformed newReversed();

    public abstract IndexedSeqView filter(Function1 function1);

    public abstract IndexedSeqView init();

    public abstract IndexedSeqView drop(int i);

    public abstract IndexedSeqView take(int i);

    public abstract IndexedSeqView slice(int i, int j);

    public abstract IndexedSeqView dropWhile(Function1 function1);

    public abstract IndexedSeqView takeWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract Tuple2 splitAt(int i);

    public abstract IndexedSeqView reverse();

    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$6

/* anonymous class */
    public static class .anon._cls6
        implements CanBuildFrom
    {

        public scala.collection.TraversableView.NoBuilder apply(TraversableView from)
        {
            return new scala.collection.TraversableView.NoBuilder();
        }

        public scala.collection.TraversableView.NoBuilder apply()
        {
            return new scala.collection.TraversableView.NoBuilder();
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((TraversableView)from);
        }

    }


    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$7

/* anonymous class */
    public static class .anon._cls7
        implements CanBuildFrom
    {

        public scala.collection.TraversableView.NoBuilder apply(TraversableView from)
        {
            return new scala.collection.TraversableView.NoBuilder();
        }

        public scala.collection.TraversableView.NoBuilder apply()
        {
            return new scala.collection.TraversableView.NoBuilder();
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((TraversableView)from);
        }

    }

}
