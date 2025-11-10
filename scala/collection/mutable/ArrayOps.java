// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayOps.scala

package scala.collection.mutable;

import scala.Array$;
import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.CustomParallelizable;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.IndexedSeq;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.SeqView;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.Growable;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Range;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.math.package$;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.RichInt$;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.mutable:
//            ArrayLike, IndexedSeq, IndexedSeqLike, ArrayBuilder, 
//            IndexedSeqView, Buffer, StringBuilder, WrappedArray, 
//            Builder

public interface ArrayOps
    extends ArrayLike, CustomParallelizable
{
    public static class ofRef
        implements ArrayOps
    {
        private class class
        {

            private static Class elementClass(ArrayOps $this)
            {
                return ScalaRunTime$.MODULE$.arrayElementClass($this.repr().getClass());
            }

            public static void copyToArray(ArrayOps $this, Object xs, int start, int len)
            {
                int l = package$.MODULE$.min(len, ScalaRunTime$.MODULE$.array_length($this.repr()));
                if(ScalaRunTime$.MODULE$.array_length(xs) - start < l)
                {
                    int i = ScalaRunTime$.MODULE$.array_length(xs) - start;
                    Predef$ predef$ = Predef$.MODULE$;
                    l = RichInt$.MODULE$.max$extension(i, 0);
                }
                Array$.MODULE$.copy($this.repr(), 0, xs, start, l);
            }

            public static Object toArray(ArrayOps $this, ClassTag evidence$1)
            {
                Predef$ predef$ = Predef$.MODULE$;
                Class thatElementClass = ScalaRunTime$.MODULE$.arrayElementClass(evidence$1);
                return elementClass($this) != thatElementClass ? $this.scala$collection$mutable$ArrayOps$$super$toArray(evidence$1) : $this.repr();
            }

            public static ParArray par(ArrayOps $this)
            {
                return ParArray$.MODULE$.handoff($this.repr());
            }

            public static Object flatten(ArrayOps $this, Function1 asTrav, ClassTag m)
            {
                ArrayBuilder b = Array$.MODULE$.newBuilder(m);
                b.sizeHint(BoxesRunTime.unboxToInt(Predef$.MODULE$.intArrayOps((int[])$this.map($this. new Serializable() {

                    public final int apply(Object x0$1)
                    {
                        int i;
                        if(x0$1 instanceof IndexedSeq)
                            i = ((SeqLike)x0$1).size();
                        else
                            i = 0;
                        return i;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToInteger(apply(v1));
                    }

                    public static final long serialVersionUID = 0L;

                }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.Int()))).sum(scala.math.Numeric.IntIsIntegral..MODULE$)));
                $this.foreach($this. new Serializable(b, asTrav) {

                    public final ArrayBuilder apply(Object xs)
                    {
                        return (ArrayBuilder)b$1.$plus$plus$eq((TraversableOnce)asTrav$1.apply(xs));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final ArrayBuilder b$1;
                    private final Function1 asTrav$1;

            public 
            {
                this.b$1 = b$1;
                this.asTrav$1 = asTrav$1;
                super();
            }
                }
);
                return b.result();
            }

            public static Object[] transpose(ArrayOps $this, Function1 asArray)
            {
                ArrayBuilder bs[] = (ArrayBuilder[])Predef$.MODULE$.genericArrayOps(asArray.apply($this.head())).map($this. new Serializable() {

                    public final ArrayBuilder apply(Object x$1)
                    {
                        return class.mkRowBuilder._mth1($outer);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final ArrayOps $outer;

            public 
            {
                if(ArrayOps.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ArrayOps.this;
                    super();
                    return;
                }
            }
                }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/collection/mutable/ArrayBuilder)));
                $this.foreach($this. new Serializable(bs, asArray) {

                    public final void apply(Object xs)
                    {
                        IntRef i = new IntRef(0);
                        Predef$.MODULE$.genericArrayOps(asArray$1.apply(xs)).foreach(new Serializable(i) {

                            public final void apply(Object x)
                            {
                                $outer._fld1[i$1.elem].$plus$eq(x);
                                i$1.elem = i$1.elem + 1;
                            }

                            public final volatile Object apply(Object v1)
                            {
                                apply(v1);
                                return BoxedUnit.UNIT;
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.transpose._cls1 $outer;
                            private final IntRef i$1;

                    public 
                    {
                        if(.anonfun.transpose._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.transpose._cls1.this;
                            this.i$1 = i$1;
                            super();
                            return;
                        }
                    }
                        }
);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final ArrayBuilder bs$1[];
                    private final Function1 asArray$1;

            public 
            {
                this.bs$1 = bs$1;
                this.asArray$1 = asArray$1;
                super();
            }
                }
);
                Builder bb = Array$.MODULE$.newBuilder(ClassTag$.MODULE$.apply(elementClass($this)));
                Predef$.MODULE$.refArrayOps((Object[])bs).foreach($this. new Serializable(bb) {

                    public final Builder apply(ArrayBuilder b)
                    {
                        return bb$1.$plus$eq(b.result());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((ArrayBuilder)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Builder bb$1;

            public 
            {
                this.bb$1 = bb$1;
                super();
            }
                }
);
                return (Object[])bb.result();
            }

            public static scala.collection.mutable.IndexedSeq seq(ArrayOps $this)
            {
                return $this.thisCollection();
            }

            public static final ArrayBuilder mkRowBuilder$1(ArrayOps $this)
            {
                return Array$.MODULE$.newBuilder(ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayElementClass(elementClass($this))));
            }

            public static void $init$(ArrayOps arrayops)
            {
            }
        }


        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public Object[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(Object repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofRef newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public Object apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, Object elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (Object[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (Object[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (Object[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (Object[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (Object[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return ((Object) (repr()));
        }

        private final Object repr[];

        public ofRef(Object repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofInt
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public int[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(int repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofInt newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public int apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, int elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToInt(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToInteger(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (int[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (int[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (int[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (int[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (int[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final int repr[];

        public ofInt(int repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofInt.
    {

        public final WrappedArray thisCollection$extension(int $this[])
        {
            return new WrappedArray.ofInt($this);
        }

        public final WrappedArray toCollection$extension(int $this[], int repr[])
        {
            return new WrappedArray.ofInt(repr);
        }

        public final ArrayBuilder.ofInt newBuilder$extension(int $this[])
        {
            return new ArrayBuilder.ofInt();
        }

        public final int length$extension(int $this[])
        {
            return $this.length;
        }

        public final int apply$extension(int $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(int $this[], int index, int elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(int $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(int $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofInt)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            int ai[] = x$1 != null ? ((ofInt)x$1).repr() : null;
            if($this != ai) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofInt. MODULE$ = this;

        static 
        {
            new ofInt.();
        }

        public ofInt.()
        {
        }
    }

    public static class ofRef.
    {

        public final WrappedArray thisCollection$extension(Object $this[])
        {
            return new WrappedArray.ofRef($this);
        }

        public final WrappedArray toCollection$extension(Object $this[], Object repr[])
        {
            return new WrappedArray.ofRef(repr);
        }

        public final ArrayBuilder.ofRef newBuilder$extension(Object $this[])
        {
            return new ArrayBuilder.ofRef(ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayElementClass(((Object) ($this)).getClass())));
        }

        public final int length$extension(Object $this[])
        {
            return $this.length;
        }

        public final Object apply$extension(Object $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(Object $this[], int index, Object elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(Object $this[])
        {
            return ((Object) ($this)).hashCode();
        }

        public final boolean equals$extension(Object $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofRef)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            Object aobj[] = x$1 != null ? ((ofRef)x$1).repr() : null;
            if($this != aobj) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofRef. MODULE$ = this;

        static 
        {
            new ofRef.();
        }

        public ofRef.()
        {
        }
    }

    public static class ofByte
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public byte[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(byte repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofByte newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public byte apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, byte elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToByte(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToByte(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (byte[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (byte[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (byte[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (byte[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (byte[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final byte repr[];

        public ofByte(byte repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofChar
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public char[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(char repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofChar newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public char apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, char elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToChar(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToCharacter(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (char[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (char[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (char[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (char[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (char[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final char repr[];

        public ofChar(char repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofLong
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public long[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(long repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofLong newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public long apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, long elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToLong(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToLong(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (long[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (long[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (long[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (long[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (long[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final long repr[];

        public ofLong(long repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofUnit
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public BoxedUnit[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(BoxedUnit repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofUnit newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public void apply(int index)
        {
            .MODULE..extension(repr(), index);
        }

        public void update(int index, BoxedUnit elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, (BoxedUnit)elem);
        }

        public volatile Object apply(int idx)
        {
            .MODULE..extension(repr(), idx);
            return BoxedUnit.UNIT;
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (BoxedUnit[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (BoxedUnit[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (BoxedUnit[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (BoxedUnit[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (BoxedUnit[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final BoxedUnit repr[];

        public ofUnit(BoxedUnit repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofByte.
    {

        public final WrappedArray thisCollection$extension(byte $this[])
        {
            return new WrappedArray.ofByte($this);
        }

        public final WrappedArray toCollection$extension(byte $this[], byte repr[])
        {
            return new WrappedArray.ofByte(repr);
        }

        public final ArrayBuilder.ofByte newBuilder$extension(byte $this[])
        {
            return new ArrayBuilder.ofByte();
        }

        public final int length$extension(byte $this[])
        {
            return $this.length;
        }

        public final byte apply$extension(byte $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(byte $this[], int index, byte elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(byte $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(byte $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofByte)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            byte abyte0[] = x$1 != null ? ((ofByte)x$1).repr() : null;
            if($this != abyte0) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofByte. MODULE$ = this;

        static 
        {
            new ofByte.();
        }

        public ofByte.()
        {
        }
    }

    public static class ofChar.
    {

        public final WrappedArray thisCollection$extension(char $this[])
        {
            return new WrappedArray.ofChar($this);
        }

        public final WrappedArray toCollection$extension(char $this[], char repr[])
        {
            return new WrappedArray.ofChar(repr);
        }

        public final ArrayBuilder.ofChar newBuilder$extension(char $this[])
        {
            return new ArrayBuilder.ofChar();
        }

        public final int length$extension(char $this[])
        {
            return $this.length;
        }

        public final char apply$extension(char $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(char $this[], int index, char elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(char $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(char $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofChar)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            char ac[] = x$1 != null ? ((ofChar)x$1).repr() : null;
            if($this != ac) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofChar. MODULE$ = this;

        static 
        {
            new ofChar.();
        }

        public ofChar.()
        {
        }
    }

    public static class ofLong.
    {

        public final WrappedArray thisCollection$extension(long $this[])
        {
            return new WrappedArray.ofLong($this);
        }

        public final WrappedArray toCollection$extension(long $this[], long repr[])
        {
            return new WrappedArray.ofLong(repr);
        }

        public final ArrayBuilder.ofLong newBuilder$extension(long $this[])
        {
            return new ArrayBuilder.ofLong();
        }

        public final int length$extension(long $this[])
        {
            return $this.length;
        }

        public final long apply$extension(long $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(long $this[], int index, long elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(long $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(long $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofLong)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            long al[] = x$1 != null ? ((ofLong)x$1).repr() : null;
            if($this != al) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofLong. MODULE$ = this;

        static 
        {
            new ofLong.();
        }

        public ofLong.()
        {
        }
    }

    public static class ofUnit.
    {

        public final WrappedArray thisCollection$extension(BoxedUnit $this[])
        {
            return new WrappedArray.ofUnit($this);
        }

        public final WrappedArray toCollection$extension(BoxedUnit $this[], BoxedUnit repr[])
        {
            return new WrappedArray.ofUnit(repr);
        }

        public final ArrayBuilder.ofUnit newBuilder$extension(BoxedUnit $this[])
        {
            return new ArrayBuilder.ofUnit();
        }

        public final int length$extension(BoxedUnit $this[])
        {
            return $this.length;
        }

        public final void apply$extension(BoxedUnit $this[], int index)
        {
            BoxedUnit _tmp = $this[index];
        }

        public final void update$extension(BoxedUnit $this[], int index, BoxedUnit elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(BoxedUnit $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(BoxedUnit $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofUnit)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            BoxedUnit aboxedunit[] = x$1 != null ? ((ofUnit)x$1).repr() : null;
            if($this != aboxedunit) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofUnit. MODULE$ = this;

        static 
        {
            new ofUnit.();
        }

        public ofUnit.()
        {
        }
    }

    public static class ofShort
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public short[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(short repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofShort newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public short apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, short elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToShort(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToShort(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (short[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (short[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (short[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (short[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (short[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final short repr[];

        public ofShort(short repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofFloat
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public float[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(float repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofFloat newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public float apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, float elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToFloat(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToFloat(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (float[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (float[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (float[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (float[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (float[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final float repr[];

        public ofFloat(float repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofFloat.
    {

        public final WrappedArray thisCollection$extension(float $this[])
        {
            return new WrappedArray.ofFloat($this);
        }

        public final WrappedArray toCollection$extension(float $this[], float repr[])
        {
            return new WrappedArray.ofFloat(repr);
        }

        public final ArrayBuilder.ofFloat newBuilder$extension(float $this[])
        {
            return new ArrayBuilder.ofFloat();
        }

        public final int length$extension(float $this[])
        {
            return $this.length;
        }

        public final float apply$extension(float $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(float $this[], int index, float elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(float $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(float $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofFloat)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            float af[] = x$1 != null ? ((ofFloat)x$1).repr() : null;
            if($this != af) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofFloat. MODULE$ = this;

        static 
        {
            new ofFloat.();
        }

        public ofFloat.()
        {
        }
    }

    public static class ofShort.
    {

        public final WrappedArray thisCollection$extension(short $this[])
        {
            return new WrappedArray.ofShort($this);
        }

        public final WrappedArray toCollection$extension(short $this[], short repr[])
        {
            return new WrappedArray.ofShort(repr);
        }

        public final ArrayBuilder.ofShort newBuilder$extension(short $this[])
        {
            return new ArrayBuilder.ofShort();
        }

        public final int length$extension(short $this[])
        {
            return $this.length;
        }

        public final short apply$extension(short $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(short $this[], int index, short elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(short $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(short $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofShort)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            short aword0[] = x$1 != null ? ((ofShort)x$1).repr() : null;
            if($this != aword0) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofShort. MODULE$ = this;

        static 
        {
            new ofShort.();
        }

        public ofShort.()
        {
        }
    }

    public static class ofDouble
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public double[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(double repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofDouble newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public double apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, double elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToDouble(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToDouble(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (double[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (double[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (double[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (double[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (double[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final double repr[];

        public ofDouble(double repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofDouble.
    {

        public final WrappedArray thisCollection$extension(double $this[])
        {
            return new WrappedArray.ofDouble($this);
        }

        public final WrappedArray toCollection$extension(double $this[], double repr[])
        {
            return new WrappedArray.ofDouble(repr);
        }

        public final ArrayBuilder.ofDouble newBuilder$extension(double $this[])
        {
            return new ArrayBuilder.ofDouble();
        }

        public final int length$extension(double $this[])
        {
            return $this.length;
        }

        public final double apply$extension(double $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(double $this[], int index, double elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(double $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(double $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofDouble)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            double ad[] = x$1 != null ? ((ofDouble)x$1).repr() : null;
            if($this != ad) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofDouble. MODULE$ = this;

        static 
        {
            new ofDouble.();
        }

        public ofDouble.()
        {
        }
    }

    public static class ofBoolean
        implements ArrayOps
    {

        public Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public ParArray par()
        {
            return class.par(this);
        }

        public Object flatten(Function1 asTrav, ClassTag m)
        {
            return class.flatten(this, asTrav, m);
        }

        public Object[] transpose(Function1 asArray)
        {
            return class.transpose(this, asArray);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public IndexedSeq deep()
        {
            return ArrayLike.class.deep(this);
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
            return scala.collection.IterableLike.class.zip(this, that, bf);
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
            return scala.collection.TraversableLike.class.init(this);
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

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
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

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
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

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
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

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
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

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public String toString()
        {
            return scala.collection.SeqLike.class.toString(this);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableLike.class.sliding(this, size, step);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.flatMap(this, f, bf);
        }

        public Object filter(Function1 p)
        {
            return scala.collection.TraversableLike.class.filter(this, p);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableLike.class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public String stringPrefix()
        {
            return scala.collection.TraversableLike.class.stringPrefix(this);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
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

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public scala.collection.immutable.IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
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

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public boolean[] repr()
        {
            return repr;
        }

        public WrappedArray thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public WrappedArray toCollection(boolean repr[])
        {
            return .MODULE..extension(repr(), repr);
        }

        public ArrayBuilder.ofBoolean newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public int length()
        {
            return .MODULE..extension(repr());
        }

        public boolean apply(int index)
        {
            return .MODULE..extension(repr(), index);
        }

        public void update(int index, boolean elem)
        {
            .MODULE..extension(repr(), index, elem);
        }

        public int hashCode()
        {
            return .MODULE..extension(repr());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(repr(), x$1);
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile void update(int idx, Object elem)
        {
            .MODULE..extension(repr(), idx, BoxesRunTime.unboxToBoolean(elem));
        }

        public volatile Object apply(int idx)
        {
            return BoxesRunTime.boxToBoolean(.MODULE..extension(repr(), idx));
        }

        public volatile Builder newBuilder()
        {
            return .MODULE..extension(repr());
        }

        public volatile Traversable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (boolean[])repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (boolean[])repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (boolean[])repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (boolean[])repr);
        }

        public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return .MODULE..extension(repr(), (boolean[])repr);
        }

        public volatile Traversable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Iterable thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Seq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile scala.collection.mutable.IndexedSeq thisCollection()
        {
            return .MODULE..extension(repr());
        }

        public volatile Object repr()
        {
            return repr();
        }

        private final boolean repr[];

        public ofBoolean(boolean repr[])
        {
            this.repr = repr;
            super();
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Parallelizable.class.$init$(this);
            scala.collection.TraversableLike.class.$init$(this);
            scala.collection.IterableLike.class.$init$(this);
            scala.collection.GenSeqLike.class.$init$(this);
            scala.collection.SeqLike.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            IndexedSeqLike.class.$init$(this);
            scala.collection.IndexedSeqOptimized.class.$init$(this);
            ArrayLike.class.$init$(this);
            scala.collection.CustomParallelizable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class ofBoolean.
    {

        public final WrappedArray thisCollection$extension(boolean $this[])
        {
            return new WrappedArray.ofBoolean($this);
        }

        public final WrappedArray toCollection$extension(boolean $this[], boolean repr[])
        {
            return new WrappedArray.ofBoolean(repr);
        }

        public final ArrayBuilder.ofBoolean newBuilder$extension(boolean $this[])
        {
            return new ArrayBuilder.ofBoolean();
        }

        public final int length$extension(boolean $this[])
        {
            return $this.length;
        }

        public final boolean apply$extension(boolean $this[], int index)
        {
            return $this[index];
        }

        public final void update$extension(boolean $this[], int index, boolean elem)
        {
            $this[index] = elem;
        }

        public final int hashCode$extension(boolean $this[])
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(boolean $this[], Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ofBoolean)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            boolean aflag[] = x$1 != null ? ((ofBoolean)x$1).repr() : null;
            if($this != aflag) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ofBoolean. MODULE$ = this;

        static 
        {
            new ofBoolean.();
        }

        public ofBoolean.()
        {
        }
    }


    public abstract Object scala$collection$mutable$ArrayOps$$super$toArray(ClassTag classtag);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract Object toArray(ClassTag classtag);

    public abstract ParArray par();

    public abstract Object flatten(Function1 function1, ClassTag classtag);

    public abstract Object[] transpose(Function1 function1);

    public abstract scala.collection.mutable.IndexedSeq seq();
}
