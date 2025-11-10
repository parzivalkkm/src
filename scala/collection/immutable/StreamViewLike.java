// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamViewLike.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            StreamView, Map, Range, Stream, 
//            List, IndexedSeq, Set, Vector

public interface StreamViewLike
    extends SeqView
{
    public interface Forced
        extends scala.collection.SeqViewLike.Forced, Transformed
    {
    }

    public interface Sliced
        extends scala.collection.SeqViewLike.Sliced, Transformed
    {
    }

    public interface Mapped
        extends scala.collection.SeqViewLike.Mapped, Transformed
    {
    }

    public interface Zipped
        extends scala.collection.SeqViewLike.Zipped, Transformed
    {
    }

    public interface Patched
        extends scala.collection.SeqViewLike.Patched, Transformed
    {
    }

    public interface Appended
        extends scala.collection.SeqViewLike.Appended, Transformed
    {
    }

    public interface Filtered
        extends scala.collection.SeqViewLike.Filtered, Transformed
    {
    }

    public interface Reversed
        extends scala.collection.SeqViewLike.Reversed, Transformed
    {
    }

    public interface EmptyView
        extends Transformed, scala.collection.SeqViewLike.EmptyView
    {
    }

    public interface ZippedAll
        extends scala.collection.SeqViewLike.ZippedAll, Transformed
    {
    }

    public interface Prepended
        extends scala.collection.SeqViewLike.Prepended, Transformed
    {
    }

    public interface FlatMapped
        extends scala.collection.SeqViewLike.FlatMapped, Transformed
    {
    }

    public interface TakenWhile
        extends scala.collection.SeqViewLike.TakenWhile, Transformed
    {
    }

    public interface Transformed
        extends StreamView, scala.collection.SeqViewLike.Transformed
    {

        public abstract String toString();

        public abstract StreamViewLike scala$collection$immutable$StreamViewLike$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends scala.collection.SeqViewLike.DroppedWhile, Transformed
    {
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

    public abstract class AbstractTransformed extends scala.collection.SeqViewLike.AbstractTransformed
        implements Transformed
    {
        private class class
        {

            public static Object force(StreamViewLike $this, CanBuildFrom bf)
            {
                return $this.iterator().toStream();
            }

            public static Transformed newForced(StreamViewLike $this, Function0 xs)
            {
                return $this. new Forced(xs) {

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Forced.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Forced.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.Forced.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.Forced.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.Forced.class.viewIdentifier(this);
                    }

                    public GenSeq forced()
                    {
                        return forced;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final GenSeq forced;
                    private final StreamViewLike $outer;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    GenSeq forced = (GenSeq)xs$1.apply();
                    this.forced = forced;
                    super();
                    scala.collection.GenTraversableViewLike.Forced.class.$init$(this);
                    scala.collection.GenIterableViewLike.Forced.class.$init$(this);
                    scala.collection.GenSeqViewLike.Forced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newAppended(StreamViewLike $this, GenTraversable that)
            {
                return $this. new Appended(that) {

                    private GenSeq restSeq$lzycompute()
                    {
                        .anon._cls2 _lcls2 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            restSeq = scala.collection.GenSeqViewLike.Appended.class.restSeq(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return restSeq;
                        _lcls2;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public GenSeq restSeq()
                    {
                        return bitmap$0 ? restSeq : restSeq$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Appended.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Appended.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.Appended.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.Appended.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.Appended.class.viewIdentifier(this);
                    }

                    public GenTraversable rest()
                    {
                        return rest;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final GenTraversable rest;
                    private final StreamViewLike $outer;
                    private final GenSeq restSeq;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    rest = that$1;
                    super();
                    scala.collection.GenTraversableViewLike.Appended.class.$init$(this);
                    scala.collection.GenIterableViewLike.Appended.class.$init$(this);
                    scala.collection.GenSeqViewLike.Appended.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newMapped(StreamViewLike $this, Function1 f)
            {
                return $this. new Mapped(f) {

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Mapped.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Mapped.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.Mapped.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.Mapped.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.Mapped.class.viewIdentifier(this);
                    }

                    public Function1 mapping()
                    {
                        return mapping;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Function1 mapping;
                    private final StreamViewLike $outer;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    mapping = f$1;
                    super();
                    scala.collection.GenTraversableViewLike.Mapped.class.$init$(this);
                    scala.collection.GenIterableViewLike.Mapped.class.$init$(this);
                    scala.collection.GenSeqViewLike.Mapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFlatMapped(StreamViewLike $this, Function1 f)
            {
                return $this. new FlatMapped(f) {

                    private int[] index$lzycompute()
                    {
                        .anon._cls4 _lcls4 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            index = scala.collection.GenSeqViewLike.FlatMapped.class.index(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return index;
                        _lcls4;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public int[] index()
                    {
                        return bitmap$0 ? index : index$lzycompute();
                    }

                    public int findRow(int idx, int lo, int hi)
                    {
                        return scala.collection.GenSeqViewLike.FlatMapped.class.findRow(this, idx, lo, hi);
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.FlatMapped.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.FlatMapped.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.FlatMapped.class.iterator(this);
                    }

                    public void foreach(Function1 f)
                    {
                        scala.collection.GenTraversableViewLike.FlatMapped.class.foreach(this, f);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenTraversableViewLike.FlatMapped.class.viewIdentifier(this);
                    }

                    public Function1 mapping()
                    {
                        return mapping;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$FlatMapped$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Function1 mapping;
                    private final StreamViewLike $outer;
                    private final int index[];
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    mapping = f$2;
                    super();
                    scala.collection.GenTraversableViewLike.FlatMapped.class.$init$(this);
                    scala.collection.GenIterableViewLike.FlatMapped.class.$init$(this);
                    scala.collection.GenSeqViewLike.FlatMapped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newFiltered(StreamViewLike $this, Function1 p)
            {
                return $this. new Filtered(p) {

                    private int[] index$lzycompute()
                    {
                        .anon._cls5 _lcls5 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            index = scala.collection.GenSeqViewLike.Filtered.class.index(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return index;
                        _lcls5;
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
                    private final StreamViewLike $outer;
                    private final int index[];
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    pred = p$1;
                    super();
                    scala.collection.GenTraversableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenIterableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenSeqViewLike.Filtered.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newSliced(StreamViewLike $this, SliceInterval _endpoints)
            {
                return $this. new Sliced(_endpoints) {

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Sliced.class.length(this);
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
                    private final StreamViewLike $outer;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    endpoints = _endpoints$1;
                    super();
                    scala.collection.GenTraversableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenIterableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenSeqViewLike.Sliced.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newDroppedWhile(StreamViewLike $this, Function1 p)
            {
                return $this. new DroppedWhile(p) {

                    private int start$lzycompute()
                    {
                        .anon._cls7 _lcls7 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            start = scala.collection.GenSeqViewLike.DroppedWhile.class.start(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return start;
                        _lcls7;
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
                    private final StreamViewLike $outer;
                    private final int start;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    pred = p$2;
                    super();
                    scala.collection.GenTraversableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.DroppedWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newTakenWhile(StreamViewLike $this, Function1 p)
            {
                return $this. new TakenWhile(p) {

                    private int len$lzycompute()
                    {
                        .anon._cls8 _lcls8 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            len = scala.collection.GenSeqViewLike.TakenWhile.class.len(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return len;
                        _lcls8;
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
                    private final StreamViewLike $outer;
                    private final int len;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    pred = p$3;
                    super();
                    scala.collection.GenTraversableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.TakenWhile.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newZipped(StreamViewLike $this, GenIterable that)
            {
                return $this. new Zipped(that) {

                    private Seq thatSeq$lzycompute()
                    {
                        .anon._cls9 _lcls9 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            thatSeq = scala.collection.GenSeqViewLike.Zipped.class.thatSeq(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return thatSeq;
                        _lcls9;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public Seq thatSeq()
                    {
                        return bitmap$0 ? thatSeq : thatSeq$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Zipped.class.length(this);
                    }

                    public Tuple2 apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Zipped.class.apply(this, idx);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.Zipped.class.iterator(this);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenIterableViewLike.Zipped.class.viewIdentifier(this);
                    }

                    public GenIterable other()
                    {
                        return other;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Zipped$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Zipped$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public volatile Object apply(int idx)
                    {
                        return apply(idx);
                    }

                    private final GenIterable other;
                    private final StreamViewLike $outer;
                    private final Seq thatSeq;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    other = that$2;
                    super();
                    scala.collection.GenIterableViewLike.Zipped.class.$init$(this);
                    scala.collection.GenSeqViewLike.Zipped.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newZippedAll(StreamViewLike $this, GenIterable that, Object _thisElem, Object _thatElem)
            {
                return $this. new ZippedAll(that, _thisElem, _thatElem) {

                    private Seq thatSeq$lzycompute()
                    {
                        .anon._cls10 _lcls10 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            thatSeq = scala.collection.GenSeqViewLike.ZippedAll.class.thatSeq(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return thatSeq;
                        _lcls10;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public Seq thatSeq()
                    {
                        return bitmap$0 ? thatSeq : thatSeq$lzycompute();
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.ZippedAll.class.length(this);
                    }

                    public Tuple2 apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.ZippedAll.class.apply(this, idx);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenIterableViewLike.ZippedAll.class.viewIdentifier(this);
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenIterableViewLike.ZippedAll.class.iterator(this);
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

                    public GenSeqViewLike scala$collection$GenSeqViewLike$ZippedAll$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$ZippedAll$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public volatile Object apply(int idx)
                    {
                        return apply(idx);
                    }

                    private final GenIterable other;
                    private final Object thisElem;
                    private final Object thatElem;
                    private final StreamViewLike $outer;
                    private final Seq thatSeq;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    other = that$3;
                    thisElem = _thisElem$1;
                    thatElem = _thatElem$1;
                    super();
                    scala.collection.GenIterableViewLike.ZippedAll.class.$init$(this);
                    scala.collection.GenSeqViewLike.ZippedAll.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newReversed(StreamViewLike $this)
            {
                return $this. new Reversed() {

                    public String toString()
                    {
                        return Transformed.class.toString(this);
                    }

                    public Object force(CanBuildFrom bf)
                    {
                        return class.force(this, bf);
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

                    public Transformed newZipped(GenIterable that)
                    {
                        return class.newZipped(this, that);
                    }

                    public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                    {
                        return class.newZippedAll(this, that, _thisElem, _thatElem);
                    }

                    public Transformed newReversed()
                    {
                        return class.newReversed(this);
                    }

                    public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                    {
                        return class.newPatched(this, _from, _patch, _replaced);
                    }

                    public Transformed newPrepended(Object elem)
                    {
                        return class.newPrepended(this, elem);
                    }

                    public String stringPrefix()
                    {
                        return class.stringPrefix(this);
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

                    public void foreach(Function1 f)
                    {
                        scala.collection.IterableViewLike.Transformed.class.foreach(this, f);
                    }

                    public boolean isEmpty()
                    {
                        return scala.collection.GenIterableViewLike.Transformed.class.isEmpty(this);
                    }

                    public Option headOption()
                    {
                        return scala.collection.TraversableViewLike.Transformed.class.headOption(this);
                    }

                    public Option lastOption()
                    {
                        return scala.collection.TraversableViewLike.Transformed.class.lastOption(this);
                    }

                    private Object underlying$lzycompute()
                    {
                        .anon._cls13 _lcls13 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return underlying;
                        _lcls13;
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

                    public scala.collection.SeqViewLike.Transformed newTaken(int n)
                    {
                        return scala.collection.SeqViewLike.class.newTaken(this, n);
                    }

                    public scala.collection.SeqViewLike.Transformed newDropped(int n)
                    {
                        return scala.collection.SeqViewLike.class.newDropped(this, n);
                    }

                    public SeqView reverse()
                    {
                        return scala.collection.SeqViewLike.class.reverse(this);
                    }

                    public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.patch(this, from, patch, replaced, bf);
                    }

                    public Object padTo(int len, Object elem, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.padTo(this, len, elem, bf);
                    }

                    public Object reverseMap(Function1 f, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.reverseMap(this, f, bf);
                    }

                    public Object updated(int index, Object elem, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.updated(this, index, elem, bf);
                    }

                    public Object $plus$colon(Object elem, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.$plus$colon(this, elem, bf);
                    }

                    public Object $colon$plus(Object elem, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.$colon$plus(this, elem, bf);
                    }

                    public Object union(GenSeq that, CanBuildFrom bf)
                    {
                        return scala.collection.SeqViewLike.class.union(this, that, bf);
                    }

                    public SeqView diff(GenSeq that)
                    {
                        return scala.collection.SeqViewLike.class.diff(this, that);
                    }

                    public SeqView intersect(GenSeq that)
                    {
                        return scala.collection.SeqViewLike.class.intersect(this, that);
                    }

                    public SeqView sorted(Ordering ord)
                    {
                        return scala.collection.SeqViewLike.class.sorted(this, ord);
                    }

                    public IterableView drop(int n)
                    {
                        return scala.collection.IterableViewLike.class.drop(this, n);
                    }

                    public IterableView take(int n)
                    {
                        return scala.collection.IterableViewLike.class.take(this, n);
                    }

                    public Object zip(GenIterable that, CanBuildFrom bf)
                    {
                        return scala.collection.IterableViewLike.class.zip(this, that, bf);
                    }

                    public Object zipWithIndex(CanBuildFrom bf)
                    {
                        return scala.collection.IterableViewLike.class.zipWithIndex(this, bf);
                    }

                    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                    {
                        return scala.collection.IterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
                    }

                    public Iterator grouped(int size)
                    {
                        return scala.collection.IterableViewLike.class.grouped(this, size);
                    }

                    public Iterator sliding(int size, int step)
                    {
                        return scala.collection.IterableViewLike.class.sliding(this, size, step);
                    }

                    public Builder newBuilder()
                    {
                        return scala.collection.TraversableViewLike.class.newBuilder(this);
                    }

                    public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.$plus$plus(this, xs, bf);
                    }

                    public Object map(Function1 f, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.map(this, f, bf);
                    }

                    public Object collect(PartialFunction pf, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.collect(this, pf, bf);
                    }

                    public Object flatMap(Function1 f, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.flatMap(this, f, bf);
                    }

                    public scala.collection.TraversableViewLike.Transformed flatten(Function1 asTraversable)
                    {
                        return scala.collection.TraversableViewLike.class.flatten(this, asTraversable);
                    }

                    public TraversableView filter(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.filter(this, p);
                    }

                    public TraversableView withFilter(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.withFilter(this, p);
                    }

                    public Tuple2 partition(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.partition(this, p);
                    }

                    public TraversableView init()
                    {
                        return scala.collection.TraversableViewLike.class.init(this);
                    }

                    public TraversableView slice(int from, int until)
                    {
                        return scala.collection.TraversableViewLike.class.slice(this, from, until);
                    }

                    public TraversableView dropWhile(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.dropWhile(this, p);
                    }

                    public TraversableView takeWhile(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.takeWhile(this, p);
                    }

                    public Tuple2 span(Function1 p)
                    {
                        return scala.collection.TraversableViewLike.class.span(this, p);
                    }

                    public Tuple2 splitAt(int n)
                    {
                        return scala.collection.TraversableViewLike.class.splitAt(this, n);
                    }

                    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.scanLeft(this, z, op, bf);
                    }

                    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableViewLike.class.scanRight(this, z, op, bf);
                    }

                    public Map groupBy(Function1 f)
                    {
                        return scala.collection.TraversableViewLike.class.groupBy(this, f);
                    }

                    public Tuple2 unzip(Function1 asPair)
                    {
                        return scala.collection.TraversableViewLike.class.unzip(this, asPair);
                    }

                    public Tuple3 unzip3(Function1 asTriple)
                    {
                        return scala.collection.TraversableViewLike.class.unzip3(this, asTriple);
                    }

                    public String viewToString()
                    {
                        return scala.collection.GenTraversableViewLike.class.viewToString(this);
                    }

                    public Seq thisSeq()
                    {
                        return scala.collection.ViewMkString.class.thisSeq(this);
                    }

                    public String mkString()
                    {
                        return scala.collection.ViewMkString.class.mkString(this);
                    }

                    public String mkString(String sep)
                    {
                        return scala.collection.ViewMkString.class.mkString(this, sep);
                    }

                    public String mkString(String start, String sep, String end)
                    {
                        return scala.collection.ViewMkString.class.mkString(this, start, sep, end);
                    }

                    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
                    {
                        return scala.collection.ViewMkString.class.addString(this, b, start, sep, end);
                    }

                    public GenericCompanion companion()
                    {
                        return scala.collection.Seq.class.companion(this);
                    }

                    public Seq seq()
                    {
                        return scala.collection.Seq.class.seq(this);
                    }

                    public Seq thisCollection()
                    {
                        return scala.collection.SeqLike.class.thisCollection(this);
                    }

                    public Seq toCollection(Object repr)
                    {
                        return scala.collection.SeqLike.class.toCollection(this, repr);
                    }

                    public Combiner parCombiner()
                    {
                        return scala.collection.SeqLike.class.parCombiner(this);
                    }

                    public int lengthCompare(int len)
                    {
                        return scala.collection.SeqLike.class.lengthCompare(this, len);
                    }

                    public int size()
                    {
                        return scala.collection.SeqLike.class.size(this);
                    }

                    public int segmentLength(Function1 p, int from)
                    {
                        return scala.collection.SeqLike.class.segmentLength(this, p, from);
                    }

                    public int indexWhere(Function1 p, int from)
                    {
                        return scala.collection.SeqLike.class.indexWhere(this, p, from);
                    }

                    public int lastIndexWhere(Function1 p, int end)
                    {
                        return scala.collection.SeqLike.class.lastIndexWhere(this, p, end);
                    }

                    public Iterator permutations()
                    {
                        return scala.collection.SeqLike.class.permutations(this);
                    }

                    public Iterator combinations(int n)
                    {
                        return scala.collection.SeqLike.class.combinations(this, n);
                    }

                    public Iterator reverseIterator()
                    {
                        return scala.collection.SeqLike.class.reverseIterator(this);
                    }

                    public boolean startsWith(GenSeq that, int offset)
                    {
                        return scala.collection.SeqLike.class.startsWith(this, that, offset);
                    }

                    public boolean endsWith(GenSeq that)
                    {
                        return scala.collection.SeqLike.class.endsWith(this, that);
                    }

                    public int indexOfSlice(GenSeq that)
                    {
                        return scala.collection.SeqLike.class.indexOfSlice(this, that);
                    }

                    public int indexOfSlice(GenSeq that, int from)
                    {
                        return scala.collection.SeqLike.class.indexOfSlice(this, that, from);
                    }

                    public int lastIndexOfSlice(GenSeq that)
                    {
                        return scala.collection.SeqLike.class.lastIndexOfSlice(this, that);
                    }

                    public int lastIndexOfSlice(GenSeq that, int end)
                    {
                        return scala.collection.SeqLike.class.lastIndexOfSlice(this, that, end);
                    }

                    public boolean containsSlice(GenSeq that)
                    {
                        return scala.collection.SeqLike.class.containsSlice(this, that);
                    }

                    public boolean contains(Object elem)
                    {
                        return scala.collection.SeqLike.class.contains(this, elem);
                    }

                    public Object distinct()
                    {
                        return scala.collection.SeqLike.class.distinct(this);
                    }

                    public boolean corresponds(GenSeq that, Function2 p)
                    {
                        return scala.collection.SeqLike.class.corresponds(this, that, p);
                    }

                    public Object sortWith(Function2 lt)
                    {
                        return scala.collection.SeqLike.class.sortWith(this, lt);
                    }

                    public Object sortBy(Function1 f, Ordering ord)
                    {
                        return scala.collection.SeqLike.class.sortBy(this, f, ord);
                    }

                    public Seq toSeq()
                    {
                        return scala.collection.SeqLike.class.toSeq(this);
                    }

                    public Range indices()
                    {
                        return scala.collection.SeqLike.class.indices(this);
                    }

                    public SeqView view()
                    {
                        return scala.collection.SeqLike.class.view(this);
                    }

                    public SeqView view(int from, int until)
                    {
                        return scala.collection.SeqLike.class.view(this, from, until);
                    }

                    public boolean isDefinedAt(int idx)
                    {
                        return scala.collection.GenSeqLike.class.isDefinedAt(this, idx);
                    }

                    public int prefixLength(Function1 p)
                    {
                        return scala.collection.GenSeqLike.class.prefixLength(this, p);
                    }

                    public int indexWhere(Function1 p)
                    {
                        return scala.collection.GenSeqLike.class.indexWhere(this, p);
                    }

                    public int indexOf(Object elem)
                    {
                        return scala.collection.GenSeqLike.class.indexOf(this, elem);
                    }

                    public int indexOf(Object elem, int from)
                    {
                        return scala.collection.GenSeqLike.class.indexOf(this, elem, from);
                    }

                    public int lastIndexOf(Object elem)
                    {
                        return scala.collection.GenSeqLike.class.lastIndexOf(this, elem);
                    }

                    public int lastIndexOf(Object elem, int end)
                    {
                        return scala.collection.GenSeqLike.class.lastIndexOf(this, elem, end);
                    }

                    public int lastIndexWhere(Function1 p)
                    {
                        return scala.collection.GenSeqLike.class.lastIndexWhere(this, p);
                    }

                    public boolean startsWith(GenSeq that)
                    {
                        return scala.collection.GenSeqLike.class.startsWith(this, that);
                    }

                    public int hashCode()
                    {
                        return scala.collection.GenSeqLike.class.hashCode(this);
                    }

                    public boolean equals(Object that)
                    {
                        return scala.collection.GenSeqLike.class.equals(this, that);
                    }

                    public boolean forall(Function1 p)
                    {
                        return scala.collection.IterableLike.class.forall(this, p);
                    }

                    public boolean exists(Function1 p)
                    {
                        return scala.collection.IterableLike.class.exists(this, p);
                    }

                    public Option find(Function1 p)
                    {
                        return scala.collection.IterableLike.class.find(this, p);
                    }

                    public Object foldRight(Object z, Function2 op)
                    {
                        return scala.collection.IterableLike.class.foldRight(this, z, op);
                    }

                    public Object reduceRight(Function2 op)
                    {
                        return scala.collection.IterableLike.class.reduceRight(this, op);
                    }

                    public Iterable toIterable()
                    {
                        return scala.collection.IterableLike.class.toIterable(this);
                    }

                    public Iterator toIterator()
                    {
                        return scala.collection.IterableLike.class.toIterator(this);
                    }

                    public Object head()
                    {
                        return scala.collection.IterableLike.class.head(this);
                    }

                    public Iterator sliding(int size)
                    {
                        return scala.collection.IterableLike.class.sliding(this, size);
                    }

                    public Object takeRight(int n)
                    {
                        return scala.collection.IterableLike.class.takeRight(this, n);
                    }

                    public Object dropRight(int n)
                    {
                        return scala.collection.IterableLike.class.dropRight(this, n);
                    }

                    public void copyToArray(Object xs, int start, int len)
                    {
                        scala.collection.IterableLike.class.copyToArray(this, xs, start, len);
                    }

                    public boolean sameElements(GenIterable that)
                    {
                        return scala.collection.IterableLike.class.sameElements(this, that);
                    }

                    public Stream toStream()
                    {
                        return scala.collection.IterableLike.class.toStream(this);
                    }

                    public boolean canEqual(Object that)
                    {
                        return scala.collection.IterableLike.class.canEqual(this, that);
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
                        return scala.collection.TraversableLike.class.repr(this);
                    }

                    public final boolean isTraversableAgain()
                    {
                        return scala.collection.TraversableLike.class.isTraversableAgain(this);
                    }

                    public boolean hasDefiniteSize()
                    {
                        return scala.collection.TraversableLike.class.hasDefiniteSize(this);
                    }

                    public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
                    }

                    public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
                    {
                        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
                    }

                    public Object filterNot(Function1 p)
                    {
                        return scala.collection.TraversableLike.class.filterNot(this, p);
                    }

                    public Object scan(Object z, Function2 op, CanBuildFrom cbf)
                    {
                        return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
                    }

                    public Object tail()
                    {
                        return scala.collection.TraversableLike.class.tail(this);
                    }

                    public Object last()
                    {
                        return scala.collection.TraversableLike.class.last(this);
                    }

                    public Object sliceWithKnownDelta(int from, int until, int delta)
                    {
                        return scala.collection.TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
                    }

                    public Object sliceWithKnownBound(int from, int until)
                    {
                        return scala.collection.TraversableLike.class.sliceWithKnownBound(this, from, until);
                    }

                    public Iterator tails()
                    {
                        return scala.collection.TraversableLike.class.tails(this);
                    }

                    public Iterator inits()
                    {
                        return scala.collection.TraversableLike.class.inits(this);
                    }

                    public Traversable toTraversable()
                    {
                        return scala.collection.TraversableLike.class.toTraversable(this);
                    }

                    public Object to(CanBuildFrom cbf)
                    {
                        return scala.collection.TraversableLike.class.to(this, cbf);
                    }

                    public Parallel par()
                    {
                        return scala.collection.Parallelizable.class.par(this);
                    }

                    public List reversed()
                    {
                        return scala.collection.TraversableOnce.class.reversed(this);
                    }

                    public boolean nonEmpty()
                    {
                        return scala.collection.TraversableOnce.class.nonEmpty(this);
                    }

                    public int count(Function1 p)
                    {
                        return scala.collection.TraversableOnce.class.count(this, p);
                    }

                    public Option collectFirst(PartialFunction pf)
                    {
                        return scala.collection.TraversableOnce.class.collectFirst(this, pf);
                    }

                    public Object $div$colon(Object z, Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.$div$colon(this, z, op);
                    }

                    public Object $colon$bslash(Object z, Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.$colon$bslash(this, z, op);
                    }

                    public Object foldLeft(Object z, Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.foldLeft(this, z, op);
                    }

                    public Object reduceLeft(Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.reduceLeft(this, op);
                    }

                    public Option reduceLeftOption(Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
                    }

                    public Option reduceRightOption(Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
                    }

                    public Object reduce(Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.reduce(this, op);
                    }

                    public Option reduceOption(Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.reduceOption(this, op);
                    }

                    public Object fold(Object z, Function2 op)
                    {
                        return scala.collection.TraversableOnce.class.fold(this, z, op);
                    }

                    public Object aggregate(Object z, Function2 seqop, Function2 combop)
                    {
                        return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
                    }

                    public Object sum(Numeric num)
                    {
                        return scala.collection.TraversableOnce.class.sum(this, num);
                    }

                    public Object product(Numeric num)
                    {
                        return scala.collection.TraversableOnce.class.product(this, num);
                    }

                    public Object min(Ordering cmp)
                    {
                        return scala.collection.TraversableOnce.class.min(this, cmp);
                    }

                    public Object max(Ordering cmp)
                    {
                        return scala.collection.TraversableOnce.class.max(this, cmp);
                    }

                    public Object maxBy(Function1 f, Ordering cmp)
                    {
                        return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
                    }

                    public Object minBy(Function1 f, Ordering cmp)
                    {
                        return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
                    }

                    public void copyToBuffer(Buffer dest)
                    {
                        scala.collection.TraversableOnce.class.copyToBuffer(this, dest);
                    }

                    public void copyToArray(Object xs, int start)
                    {
                        scala.collection.TraversableOnce.class.copyToArray(this, xs, start);
                    }

                    public void copyToArray(Object xs)
                    {
                        scala.collection.TraversableOnce.class.copyToArray(this, xs);
                    }

                    public Object toArray(ClassTag evidence$1)
                    {
                        return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
                    }

                    public List toList()
                    {
                        return scala.collection.TraversableOnce.class.toList(this);
                    }

                    public IndexedSeq toIndexedSeq()
                    {
                        return scala.collection.TraversableOnce.class.toIndexedSeq(this);
                    }

                    public Buffer toBuffer()
                    {
                        return scala.collection.TraversableOnce.class.toBuffer(this);
                    }

                    public Set toSet()
                    {
                        return scala.collection.TraversableOnce.class.toSet(this);
                    }

                    public Vector toVector()
                    {
                        return scala.collection.TraversableOnce.class.toVector(this);
                    }

                    public Map toMap(scala.Predef..less.colon.less ev)
                    {
                        return scala.collection.TraversableOnce.class.toMap(this, ev);
                    }

                    public StringBuilder addString(StringBuilder b, String sep)
                    {
                        return scala.collection.TraversableOnce.class.addString(this, b, sep);
                    }

                    public StringBuilder addString(StringBuilder b)
                    {
                        return scala.collection.TraversableOnce.class.addString(this, b);
                    }

                    /**
                     * @deprecated Method $div$colon$bslash is deprecated
                     */

                    public Object $div$colon$bslash(Object z, Function2 op)
                    {
                        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                    }

                    public PartialFunction orElse(PartialFunction that)
                    {
                        return scala.PartialFunction.class.orElse(this, that);
                    }

                    public PartialFunction andThen(Function1 k)
                    {
                        return scala.PartialFunction.class.andThen(this, k);
                    }

                    public Function1 lift()
                    {
                        return scala.PartialFunction.class.lift(this);
                    }

                    public Object applyOrElse(Object x, Function1 default)
                    {
                        return scala.PartialFunction.class.applyOrElse(this, x, default);
                    }

                    public Function1 runWith(Function1 action)
                    {
                        return scala.PartialFunction.class.runWith(this, action);
                    }

                    public boolean apply$mcZD$sp(double v1)
                    {
                        return scala.Function1.class.apply$mcZD$sp(this, v1);
                    }

                    public double apply$mcDD$sp(double v1)
                    {
                        return scala.Function1.class.apply$mcDD$sp(this, v1);
                    }

                    public float apply$mcFD$sp(double v1)
                    {
                        return scala.Function1.class.apply$mcFD$sp(this, v1);
                    }

                    public int apply$mcID$sp(double v1)
                    {
                        return scala.Function1.class.apply$mcID$sp(this, v1);
                    }

                    public long apply$mcJD$sp(double v1)
                    {
                        return scala.Function1.class.apply$mcJD$sp(this, v1);
                    }

                    public void apply$mcVD$sp(double v1)
                    {
                        scala.Function1.class.apply$mcVD$sp(this, v1);
                    }

                    public boolean apply$mcZF$sp(float v1)
                    {
                        return scala.Function1.class.apply$mcZF$sp(this, v1);
                    }

                    public double apply$mcDF$sp(float v1)
                    {
                        return scala.Function1.class.apply$mcDF$sp(this, v1);
                    }

                    public float apply$mcFF$sp(float v1)
                    {
                        return scala.Function1.class.apply$mcFF$sp(this, v1);
                    }

                    public int apply$mcIF$sp(float v1)
                    {
                        return scala.Function1.class.apply$mcIF$sp(this, v1);
                    }

                    public long apply$mcJF$sp(float v1)
                    {
                        return scala.Function1.class.apply$mcJF$sp(this, v1);
                    }

                    public void apply$mcVF$sp(float v1)
                    {
                        scala.Function1.class.apply$mcVF$sp(this, v1);
                    }

                    public boolean apply$mcZI$sp(int v1)
                    {
                        return scala.Function1.class.apply$mcZI$sp(this, v1);
                    }

                    public double apply$mcDI$sp(int v1)
                    {
                        return scala.Function1.class.apply$mcDI$sp(this, v1);
                    }

                    public float apply$mcFI$sp(int v1)
                    {
                        return scala.Function1.class.apply$mcFI$sp(this, v1);
                    }

                    public int apply$mcII$sp(int v1)
                    {
                        return scala.Function1.class.apply$mcII$sp(this, v1);
                    }

                    public long apply$mcJI$sp(int v1)
                    {
                        return scala.Function1.class.apply$mcJI$sp(this, v1);
                    }

                    public void apply$mcVI$sp(int v1)
                    {
                        scala.Function1.class.apply$mcVI$sp(this, v1);
                    }

                    public boolean apply$mcZJ$sp(long v1)
                    {
                        return scala.Function1.class.apply$mcZJ$sp(this, v1);
                    }

                    public double apply$mcDJ$sp(long v1)
                    {
                        return scala.Function1.class.apply$mcDJ$sp(this, v1);
                    }

                    public float apply$mcFJ$sp(long v1)
                    {
                        return scala.Function1.class.apply$mcFJ$sp(this, v1);
                    }

                    public int apply$mcIJ$sp(long v1)
                    {
                        return scala.Function1.class.apply$mcIJ$sp(this, v1);
                    }

                    public long apply$mcJJ$sp(long v1)
                    {
                        return scala.Function1.class.apply$mcJJ$sp(this, v1);
                    }

                    public void apply$mcVJ$sp(long v1)
                    {
                        scala.Function1.class.apply$mcVJ$sp(this, v1);
                    }

                    public Function1 compose(Function1 g)
                    {
                        return scala.Function1.class.compose(this, g);
                    }

                    public Function1 compose$mcZD$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcZD$sp(this, g);
                    }

                    public Function1 compose$mcDD$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcDD$sp(this, g);
                    }

                    public Function1 compose$mcFD$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcFD$sp(this, g);
                    }

                    public Function1 compose$mcID$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcID$sp(this, g);
                    }

                    public Function1 compose$mcJD$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcJD$sp(this, g);
                    }

                    public Function1 compose$mcVD$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcVD$sp(this, g);
                    }

                    public Function1 compose$mcZF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcZF$sp(this, g);
                    }

                    public Function1 compose$mcDF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcDF$sp(this, g);
                    }

                    public Function1 compose$mcFF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcFF$sp(this, g);
                    }

                    public Function1 compose$mcIF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcIF$sp(this, g);
                    }

                    public Function1 compose$mcJF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcJF$sp(this, g);
                    }

                    public Function1 compose$mcVF$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcVF$sp(this, g);
                    }

                    public Function1 compose$mcZI$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcZI$sp(this, g);
                    }

                    public Function1 compose$mcDI$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcDI$sp(this, g);
                    }

                    public Function1 compose$mcFI$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcFI$sp(this, g);
                    }

                    public Function1 compose$mcII$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcII$sp(this, g);
                    }

                    public Function1 compose$mcJI$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcJI$sp(this, g);
                    }

                    public Function1 compose$mcVI$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcVI$sp(this, g);
                    }

                    public Function1 compose$mcZJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcZJ$sp(this, g);
                    }

                    public Function1 compose$mcDJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcDJ$sp(this, g);
                    }

                    public Function1 compose$mcFJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcFJ$sp(this, g);
                    }

                    public Function1 compose$mcIJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcIJ$sp(this, g);
                    }

                    public Function1 compose$mcJJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcJJ$sp(this, g);
                    }

                    public Function1 compose$mcVJ$sp(Function1 g)
                    {
                        return scala.Function1.class.compose$mcVJ$sp(this, g);
                    }

                    public Function1 andThen$mcZD$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcZD$sp(this, g);
                    }

                    public Function1 andThen$mcDD$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcDD$sp(this, g);
                    }

                    public Function1 andThen$mcFD$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcFD$sp(this, g);
                    }

                    public Function1 andThen$mcID$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcID$sp(this, g);
                    }

                    public Function1 andThen$mcJD$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcJD$sp(this, g);
                    }

                    public Function1 andThen$mcVD$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcVD$sp(this, g);
                    }

                    public Function1 andThen$mcZF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcZF$sp(this, g);
                    }

                    public Function1 andThen$mcDF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcDF$sp(this, g);
                    }

                    public Function1 andThen$mcFF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcFF$sp(this, g);
                    }

                    public Function1 andThen$mcIF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcIF$sp(this, g);
                    }

                    public Function1 andThen$mcJF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcJF$sp(this, g);
                    }

                    public Function1 andThen$mcVF$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcVF$sp(this, g);
                    }

                    public Function1 andThen$mcZI$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcZI$sp(this, g);
                    }

                    public Function1 andThen$mcDI$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcDI$sp(this, g);
                    }

                    public Function1 andThen$mcFI$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcFI$sp(this, g);
                    }

                    public Function1 andThen$mcII$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcII$sp(this, g);
                    }

                    public Function1 andThen$mcJI$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcJI$sp(this, g);
                    }

                    public Function1 andThen$mcVI$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcVI$sp(this, g);
                    }

                    public Function1 andThen$mcZJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcZJ$sp(this, g);
                    }

                    public Function1 andThen$mcDJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcDJ$sp(this, g);
                    }

                    public Function1 andThen$mcFJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcFJ$sp(this, g);
                    }

                    public Function1 andThen$mcIJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcIJ$sp(this, g);
                    }

                    public Function1 andThen$mcJJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcJJ$sp(this, g);
                    }

                    public Function1 andThen$mcVJ$sp(Function1 g)
                    {
                        return scala.Function1.class.andThen$mcVJ$sp(this, g);
                    }

                    public StreamViewLike scala$collection$immutable$StreamViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Reversed$$$outer()
                    {
                        return $outer;
                    }

                    public SeqViewLike scala$collection$SeqViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public IterableViewLike scala$collection$IterableViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public TraversableViewLike scala$collection$TraversableViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Function1 andThen(Function1 g)
                    {
                        return andThen(g);
                    }

                    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
                    {
                        return toMap(ev);
                    }

                    public volatile GenSet toSet()
                    {
                        return toSet();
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

                    public volatile TraversableView view(int from, int until)
                    {
                        return view(from, until);
                    }

                    public volatile IterableView view(int from, int until)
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

                    public volatile GenSeq toSeq()
                    {
                        return toSeq();
                    }

                    public volatile Traversable toCollection(Object repr)
                    {
                        return toCollection(repr);
                    }

                    public volatile Iterable toCollection(Object repr)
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

                    public volatile Object reverse()
                    {
                        return reverse();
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

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newPrepended(Object elem)
                    {
                        return newPrepended(elem);
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                    {
                        return newPatched(_from, _patch, _replaced);
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newReversed()
                    {
                        return newReversed();
                    }

                    public volatile scala.collection.IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                    {
                        return newZippedAll(that, _thisElem, _thatElem);
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                    {
                        return newZippedAll(that, _thisElem, _thatElem);
                    }

                    public volatile scala.collection.IterableViewLike.Transformed newZipped(GenIterable that)
                    {
                        return newZipped(that);
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newZipped(GenIterable that)
                    {
                        return newZipped(that);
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

                    public volatile scala.collection.TraversableViewLike.Transformed newFlatMapped(Function1 f)
                    {
                        return newFlatMapped(f);
                    }

                    public volatile scala.collection.IterableViewLike.Transformed newFlatMapped(Function1 f)
                    {
                        return newFlatMapped(f);
                    }

                    public volatile scala.collection.SeqViewLike.Transformed newFlatMapped(Function1 f)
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

                    public volatile scala.collection.SeqViewLike.Transformed newMapped(Function1 f)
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

                    public volatile scala.collection.SeqViewLike.Transformed newAppended(GenTraversable that)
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

                    public volatile scala.collection.SeqViewLike.Transformed newForced(Function0 xs)
                    {
                        return newForced(xs);
                    }

                    private final StreamViewLike $outer;
                    private final Object underlying;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    super();
                    scala.Function1.class.$init$(this);
                    scala.PartialFunction.class.$init$(this);
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.TraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.TraversableLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.Traversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.IterableLike.class.$init$(this);
                    scala.collection.Iterable.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.SeqLike.class.$init$(this);
                    scala.collection.Seq.class.$init$(this);
                    scala.collection.ViewMkString.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.TraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.IterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.SeqViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.TraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.IterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.SeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Reversed.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newPatched(StreamViewLike $this, int _from, GenSeq _patch, int _replaced)
            {
                return $this. new Patched(_from, _patch, _replaced) {

                    private int scala$collection$GenSeqViewLike$Patched$$plen$lzycompute()
                    {
                        .anon._cls11 _lcls11 = this;
                        JVM INSTR monitorenter ;
                        if(!bitmap$0)
                        {
                            scala$collection$GenSeqViewLike$Patched$$plen = scala.collection.GenSeqViewLike.Patched.class.scala$collection$GenSeqViewLike$Patched$$plen(this);
                            bitmap$0 = true;
                        }
                        this;
                        JVM INSTR monitorexit ;
                        return scala$collection$GenSeqViewLike$Patched$$plen;
                        _lcls11;
                        JVM INSTR monitorexit ;
                        throw ;
                    }

                    public int scala$collection$GenSeqViewLike$Patched$$plen()
                    {
                        return bitmap$0 ? scala$collection$GenSeqViewLike$Patched$$plen : scala$collection$GenSeqViewLike$Patched$$plen$lzycompute();
                    }

                    public Iterator iterator()
                    {
                        return scala.collection.GenSeqViewLike.Patched.class.iterator(this);
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Patched.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Patched.class.apply(this, idx);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenSeqViewLike.Patched.class.viewIdentifier(this);
                    }

                    public int from()
                    {
                        return from;
                    }

                    public GenSeq patch()
                    {
                        return patch;
                    }

                    public int replaced()
                    {
                        return replaced;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Patched$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final int from;
                    private final GenSeq patch;
                    private final int replaced;
                    private final StreamViewLike $outer;
                    private final int scala$collection$GenSeqViewLike$Patched$$plen;
                    private volatile boolean bitmap$0;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    from = _from$1;
                    patch = _patch$1;
                    replaced = _replaced$1;
                    super();
                    scala.collection.GenSeqViewLike.Patched.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static Transformed newPrepended(StreamViewLike $this, Object elem)
            {
                return $this. new Prepended(elem) {

                    public Iterator iterator()
                    {
                        return scala.collection.GenSeqViewLike.Prepended.class.iterator(this);
                    }

                    public int length()
                    {
                        return scala.collection.GenSeqViewLike.Prepended.class.length(this);
                    }

                    public Object apply(int idx)
                    {
                        return scala.collection.GenSeqViewLike.Prepended.class.apply(this, idx);
                    }

                    public final String viewIdentifier()
                    {
                        return scala.collection.GenSeqViewLike.Prepended.class.viewIdentifier(this);
                    }

                    public Object fst()
                    {
                        return fst;
                    }

                    public GenSeqViewLike scala$collection$GenSeqViewLike$Prepended$$$outer()
                    {
                        return $outer;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    private final Object fst;
                    private final StreamViewLike $outer;

            public 
            {
                if(StreamViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamViewLike.this;
                    fst = elem$1;
                    super();
                    scala.collection.GenSeqViewLike.Prepended.class.$init$(this);
                    return;
                }
            }
                }
;
            }

            public static String stringPrefix(StreamViewLike $this)
            {
                return "StreamView";
            }

            public static void $init$(StreamViewLike streamviewlike)
            {
            }
        }


        public String toString()
        {
            return Transformed.class.toString(this);
        }

        public Object force(CanBuildFrom bf)
        {
            return class.force(this, bf);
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

        public Transformed newZipped(GenIterable that)
        {
            return class.newZipped(this, that);
        }

        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public Transformed newReversed()
        {
            return class.newReversed(this);
        }

        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return class.newPatched(this, _from, _patch, _replaced);
        }

        public Transformed newPrepended(Object elem)
        {
            return class.newPrepended(this, elem);
        }

        public String stringPrefix()
        {
            return class.stringPrefix(this);
        }

        public StreamViewLike scala$collection$immutable$StreamViewLike$AbstractTransformed$$$outer()
        {
            return (StreamViewLike)$outer;
        }

        public StreamViewLike scala$collection$immutable$StreamViewLike$Transformed$$$outer()
        {
            return scala$collection$immutable$StreamViewLike$AbstractTransformed$$$outer();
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

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile IterableView view(int from, int until)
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

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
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

        public volatile Object reverse()
        {
            return reverse();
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

        public volatile scala.collection.SeqViewLike.Transformed newPrepended(Object elem)
        {
            return newPrepended(elem);
        }

        public volatile scala.collection.SeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return newPatched(_from, _patch, _replaced);
        }

        public volatile scala.collection.SeqViewLike.Transformed newReversed()
        {
            return newReversed();
        }

        public volatile scala.collection.IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile scala.collection.SeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile scala.collection.IterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile scala.collection.SeqViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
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

        public volatile scala.collection.TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.IterableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.SeqViewLike.Transformed newFlatMapped(Function1 f)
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

        public volatile scala.collection.SeqViewLike.Transformed newMapped(Function1 f)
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

        public volatile scala.collection.SeqViewLike.Transformed newAppended(GenTraversable that)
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

        public volatile scala.collection.SeqViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public AbstractTransformed()
        {
            class..init.(this);
            Transformed.class..init.(this);
        }
    }


    public abstract Object force(CanBuildFrom canbuildfrom);

    public abstract Transformed newForced(Function0 function0);

    public abstract Transformed newAppended(GenTraversable gentraversable);

    public abstract Transformed newMapped(Function1 function1);

    public abstract Transformed newFlatMapped(Function1 function1);

    public abstract Transformed newFiltered(Function1 function1);

    public abstract Transformed newSliced(SliceInterval sliceinterval);

    public abstract Transformed newDroppedWhile(Function1 function1);

    public abstract Transformed newTakenWhile(Function1 function1);

    public abstract Transformed newZipped(GenIterable geniterable);

    public abstract Transformed newZippedAll(GenIterable geniterable, Object obj, Object obj1);

    public abstract Transformed newReversed();

    public abstract Transformed newPatched(int i, GenSeq genseq, int j);

    public abstract Transformed newPrepended(Object obj);

    public abstract String stringPrefix();
}
