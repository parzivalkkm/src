// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.SliceInterval;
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
import scala.math.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            TraversableLike, GenIterableLike, Iterable, Iterator, 
//            GenIterable, IterableView, TraversableOnce, TraversableViewLike, 
//            IterableViewLike, GenTraversable, GenTraversableOnce, TraversableView, 
//            Seq, Traversable, Parallel, GenMap, 
//            GenSet, GenSeq

public interface IterableLike
    extends Equals, TraversableLike, GenIterableLike
{

    public abstract Iterable thisCollection();

    public abstract Iterable toCollection(Object obj);

    public abstract Iterator iterator();

    public abstract void foreach(Function1 function1);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract boolean isEmpty();

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Iterable toIterable();

    public abstract Iterator toIterator();

    public abstract Object head();

    public abstract Object slice(int i, int j);

    public abstract Object take(int i);

    public abstract Object drop(int i);

    public abstract Object takeWhile(Function1 function1);

    public abstract Iterator grouped(int i);

    public abstract Iterator sliding(int i);

    public abstract Iterator sliding(int i, int j);

    public abstract Object takeRight(int i);

    public abstract Object dropRight(int i);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract Stream toStream();

    public abstract boolean canEqual(Object obj);

    public abstract IterableView view();

    public abstract IterableView view(int i, int j);

    // Unreferenced inner class scala/collection/IterableLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements IterableView
    {
            private class class
            {

                public static Iterable thisCollection(IterableLike $this)
                {
                    return (Iterable)$this;
                }

                public static Iterable toCollection(IterableLike $this, Object repr)
                {
                    return (Iterable)repr;
                }

                public static void foreach(IterableLike $this, Function1 f)
                {
                    $this.iterator().foreach(f);
                }

                public static boolean forall(IterableLike $this, Function1 p)
                {
                    return $this.iterator().forall(p);
                }

                public static boolean exists(IterableLike $this, Function1 p)
                {
                    return $this.iterator().exists(p);
                }

                public static Option find(IterableLike $this, Function1 p)
                {
                    return $this.iterator().find(p);
                }

                public static boolean isEmpty(IterableLike $this)
                {
                    return !$this.iterator().hasNext();
                }

                public static Object foldRight(IterableLike $this, Object z, Function2 op)
                {
                    return $this.iterator().foldRight(z, op);
                }

                public static Object reduceRight(IterableLike $this, Function2 op)
                {
                    return $this.iterator().reduceRight(op);
                }

                public static Iterable toIterable(IterableLike $this)
                {
                    return $this.thisCollection();
                }

                public static Iterator toIterator(IterableLike $this)
                {
                    return $this.iterator();
                }

                public static Object head(IterableLike $this)
                {
                    return $this.iterator().next();
                }

                public static Object slice(IterableLike $this, int from, int until)
                {
                    int lo;
                    int elems;
                    Builder b;
                    lo = package$.MODULE$.max(from, 0);
                    elems = until - lo;
                    b = $this.newBuilder();
                    if(elems > 0) goto _L2; else goto _L1
_L1:
                    b.result();
                      goto _L3
_L2:
                    b.sizeHintBounded(elems, $this);
                    int i = 0;
                    for(Iterator it = $this.iterator().drop(lo); i < elems && it.hasNext(); i++)
                        b.$plus$eq(it.next());

                    b.result();
_L3:
                    return;
                }

                public static Object take(IterableLike $this, int n)
                {
                    Builder b = $this.newBuilder();
                    if(n > 0) goto _L2; else goto _L1
_L1:
                    b.result();
                      goto _L3
_L2:
                    b.sizeHintBounded(n, $this);
                    int i = 0;
                    for(Iterator it = $this.iterator(); i < n && it.hasNext(); i++)
                        b.$plus$eq(it.next());

                    b.result();
_L3:
                    return;
                }

                public static Object drop(IterableLike $this, int n)
                {
                    Builder b = $this.newBuilder();
                    int lo = package$.MODULE$.max(0, n);
                    b.sizeHint($this, -lo);
                    int i = 0;
                    Iterator it;
                    for(it = $this.iterator(); i < n && it.hasNext(); i++)
                        it.next();

                    return ((Builder)b.$plus$plus$eq(it)).result();
                }

                public static Object takeWhile(IterableLike $this, Function1 p)
                {
                    Builder b = $this.newBuilder();
                    for(Iterator it = $this.iterator(); it.hasNext();)
                    {
                        Object x = it.next();
                        if(BoxesRunTime.unboxToBoolean(p.apply(x)))
                            b.$plus$eq(x);
                        else
                            return b.result();
                    }

                    return b.result();
                }

                public static Iterator grouped(IterableLike $this, int size)
                {
                    return $this.iterator().grouped(size).map($this. new Serializable() {

                        public final Object apply(Seq xs)
                        {
                            Builder b = $outer.newBuilder();
                            b.$plus$plus$eq(xs);
                            return b.result();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Seq)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final IterableLike $outer;

            public 
            {
                if(IterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableLike.this;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Iterator sliding(IterableLike $this, int size)
                {
                    return $this.sliding(size, 1);
                }

                public static Iterator sliding(IterableLike $this, int size, int step)
                {
                    return $this.iterator().sliding(size, step).map($this. new Serializable() {

                        public final Object apply(Seq xs)
                        {
                            Builder b = $outer.newBuilder();
                            b.$plus$plus$eq(xs);
                            return b.result();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Seq)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final IterableLike $outer;

            public 
            {
                if(IterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableLike.this;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Object takeRight(IterableLike $this, int n)
                {
                    Builder b = $this.newBuilder();
                    b.sizeHintBounded(n, $this);
                    Iterator lead = $this.iterator().drop(n);
                    BooleanRef go = new BooleanRef(false);
                    $this.seq().foreach($this. new Serializable(b, lead, go) {

                        public final Object apply(Object x)
                        {
                            if(!lead$1.hasNext()) goto _L2; else goto _L1
_L1:
                            lead$1.next();
                              goto _L3
_L2:
                            go$1.elem = true;
                            BoxedUnit.UNIT;
_L3:
                            JVM INSTR pop ;
                            return go$1.elem ? b$1.$plus$eq(x) : BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$1;
                        private final Iterator lead$1;
                        private final BooleanRef go$1;

            public 
            {
                this.b$1 = b$1;
                this.lead$1 = lead$1;
                this.go$1 = go$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object dropRight(IterableLike $this, int n)
                {
                    Builder b = $this.newBuilder();
                    if(n >= 0)
                        b.sizeHint($this, -n);
                    Iterator lead = $this.iterator().drop(n);
                    Iterator it = $this.iterator();
                    for(; lead.hasNext(); lead.next())
                        b.$plus$eq(it.next());

                    return b.result();
                }

                public static void copyToArray(IterableLike $this, Object xs, int start, int len)
                {
                    int i = start;
                    int j = start + len;
                    Predef$ predef$ = Predef$.MODULE$;
                    int end = RichInt$.MODULE$.min$extension(j, ScalaRunTime$.MODULE$.array_length(xs));
                    for(Iterator it = $this.iterator(); i < end && it.hasNext(); i++)
                        ScalaRunTime$.MODULE$.array_update(xs, i, it.next());

                }

                public static Object zip(IterableLike $this, GenIterable that, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    Iterator these = $this.iterator();
                    for(Iterator those = that.iterator(); these.hasNext() && those.hasNext(); b.$plus$eq(new Tuple2(these.next(), those.next())));
                    return b.result();
                }

                public static Object zipAll(IterableLike $this, GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    Iterator these = $this.iterator();
                    Iterator those;
                    for(those = that.iterator(); these.hasNext() && those.hasNext(); b.$plus$eq(new Tuple2(these.next(), those.next())));
                    for(; these.hasNext(); b.$plus$eq(new Tuple2(these.next(), thatElem)));
                    for(; those.hasNext(); b.$plus$eq(new Tuple2(thisElem, those.next())));
                    return b.result();
                }

                public static Object zipWithIndex(IterableLike $this, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    IntRef i = new IntRef(0);
                    $this.foreach($this. new Serializable(b, i) {

                        public final void apply(Object x)
                        {
                            b$2.$plus$eq(new Tuple2(x, BoxesRunTime.boxToInteger(i$1.elem)));
                            i$1.elem = i$1.elem + 1;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$2;
                        private final IntRef i$1;

            public 
            {
                this.b$2 = b$2;
                this.i$1 = i$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static boolean sameElements(IterableLike $this, GenIterable that)
                {
                    Iterator these = $this.iterator();
                    Iterator those;
                    Object obj2;
                    for(those = that.iterator(); these.hasNext() && those.hasNext();)
                    {
                        Object obj;
                        Object obj1;
                        obj2 = these.next();
                        obj1 = those.next();
                        obj = obj2;
                        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false)
                            return false;
                    }

                    return !these.hasNext() && !those.hasNext();
                }

                public static Stream toStream(IterableLike $this)
                {
                    return $this.iterator().toStream();
                }

                public static boolean canEqual(IterableLike $this, Object that)
                {
                    return true;
                }

                public static IterableView view(IterableLike $this)
                {
                    return $this. new IterableView()     public class .anon._cls1
        implements IterableView
    {;
                }

                public static IterableView view(IterableLike $this, int from, int until)
                {
                    return (IterableView)$this.view().slice(from, until);
                }

                public static void $init$(IterableLike iterablelike)
                {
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

        public IterableViewLike.Transformed newZipped(GenIterable that)
        {
            return IterableViewLike.class.newZipped(this, that);
        }

        public IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return IterableViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public IterableViewLike.Transformed newForced(Function0 xs)
        {
            return IterableViewLike.class.newForced(this, xs);
        }

        public IterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return IterableViewLike.class.newAppended(this, that);
        }

        public IterableViewLike.Transformed newMapped(Function1 f)
        {
            return IterableViewLike.class.newMapped(this, f);
        }

        public IterableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return IterableViewLike.class.newFlatMapped(this, f);
        }

        public IterableViewLike.Transformed newFiltered(Function1 p)
        {
            return IterableViewLike.class.newFiltered(this, p);
        }

        public IterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return IterableViewLike.class.newSliced(this, _endpoints);
        }

        public IterableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return IterableViewLike.class.newDroppedWhile(this, p);
        }

        public IterableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return IterableViewLike.class.newTakenWhile(this, p);
        }

        public IterableViewLike.Transformed newTaken(int n)
        {
            return IterableViewLike.class.newTaken(this, n);
        }

        public IterableViewLike.Transformed newDropped(int n)
        {
            return IterableViewLike.class.newDropped(this, n);
        }

        public IterableView drop(int n)
        {
            return IterableViewLike.class.drop(this, n);
        }

        public IterableView take(int n)
        {
            return IterableViewLike.class.take(this, n);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return IterableViewLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return IterableViewLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return IterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Iterator grouped(int size)
        {
            return IterableViewLike.class.grouped(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return IterableViewLike.class.sliding(this, size, step);
        }

        public String stringPrefix()
        {
            return IterableViewLike.class.stringPrefix(this);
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
            return Iterable.class.companion(this);
        }

        public Iterable seq()
        {
            return Iterable.class.seq(this);
        }

        public Iterable thisCollection()
        {
            return class.thisCollection(this);
        }

        public Iterable toCollection(Object repr)
        {
            return class.toCollection(this, repr);
        }

        public void foreach(Function1 f)
        {
            class.foreach(this, f);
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

        public boolean isEmpty()
        {
            return class.isEmpty(this);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return class.foldRight(this, z, op);
        }

        public Object reduceRight(Function2 op)
        {
            return class.reduceRight(this, op);
        }

        public Iterable toIterable()
        {
            return class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return class.toIterator(this);
        }

        public Object head()
        {
            return class.head(this);
        }

        public Iterator sliding(int size)
        {
            return class.sliding(this, size);
        }

        public Object takeRight(int n)
        {
            return class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return class.dropRight(this, n);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return class.sameElements(this, that);
        }

        public Stream toStream()
        {
            return class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return class.canEqual(this, that);
        }

        public IterableView view()
        {
            return class.view(this);
        }

        public IterableView view(int from, int until)
        {
            return class.view(this, from, until);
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

        public Option headOption()
        {
            return TraversableLike.class.headOption(this);
        }

        public Object tail()
        {
            return TraversableLike.class.tail(this);
        }

        public Object last()
        {
            return TraversableLike.class.last(this);
        }

        public Option lastOption()
        {
            return TraversableLike.class.lastOption(this);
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

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public Iterator iterator()
        {
            return $outer.iterator();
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

        private Object underlying;
        private final IterableLike $outer;
        private volatile boolean bitmap$0;

            public 
            {
                if(IterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableLike.this;
                    super();
                    GenTraversableOnce.class.$init$(this);
                    TraversableOnce.class.$init$(this);
                    Parallelizable.class.$init$(this);
                    TraversableLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    GenTraversable.class.$init$(this);
                    Traversable.class.$init$(this);
                    GenIterable.class.$init$(this);
                    class..init.(this);
                    Iterable.class.$init$(this);
                    ViewMkString.class.$init$(this);
                    GenTraversableViewLike.class.$init$(this);
                    TraversableViewLike.class.$init$(this);
                    GenIterableViewLike.class.$init$(this);
                    IterableViewLike.class.$init$(this);
                    return;
                }
            }
    }

}
