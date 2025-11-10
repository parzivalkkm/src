// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqLike.scala

package scala.collection;

import java.util.Arrays;
import scala.Array$;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.ArraySeq;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.HashMap$;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.HashSet$;
import scala.collection.mutable.MapLike;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParSeq$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.math.Ordering$;
import scala.math.package$;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.ObjectRef;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection:
//            IterableLike, GenSeqLike, Seq, Iterator, 
//            GenSeq, SeqView, AbstractIterator, Iterator$, 
//            Seq$, IndexedSeq, GenMap, TraversableOnce, 
//            TraversableLike, TraversableViewLike, IterableViewLike, SeqViewLike, 
//            GenTraversable, GenIterable, IterableView, GenTraversableOnce, 
//            TraversableView, Iterable, Traversable, Parallel, 
//            GenSet, SeqLike$, GenSetLike, AbstractSeq, 
//            IndexedSeqLike

public interface SeqLike
    extends IterableLike, GenSeqLike
{
    public class PermutationsItr extends AbstractIterator
    {

        private boolean _hasNext()
        {
            return _hasNext;
        }

        private void _hasNext_$eq(boolean x$1)
        {
            _hasNext = x$1;
        }

        public boolean hasNext()
        {
            return _hasNext();
        }

        public Object next()
        {
            Object _tmp = hasNext() ? BoxedUnit.UNIT : Iterator$.MODULE$.empty().next();
            ArrayBuffer forcedElms = (new ArrayBuffer(elms.size())).$plus$plus$eq(elms);
            Object result = ((Builder)scala$collection$SeqLike$PermutationsItr$$$outer().newBuilder().$plus$plus$eq(forcedElms)).result();
            int i;
            for(i = idxs.length - 2; i >= 0 && idxs[i] >= idxs[i + 1]; i--);
            if(i < 0)
            {
                _hasNext_$eq(false);
            } else
            {
                int j;
                for(j = idxs.length - 1; idxs[j] <= idxs[i]; j--);
                swap(i, j);
                int len = (idxs.length - i) / 2;
                for(int k = 1; k <= len; k++)
                    swap(i + k, idxs.length - k);

            }
            return result;
        }

        private void swap(int i, int j)
        {
            int tmpI = idxs[i];
            idxs[i] = idxs[j];
            idxs[j] = tmpI;
            Object tmpE = elms.apply(i);
            elms.update(i, elms.apply(j));
            elms.update(j, tmpE);
        }

        private Tuple2 init()
        {
            HashMap m = (HashMap)HashMap$.MODULE$.apply(Nil$.MODULE$);
            Tuple2 tuple2_1 = ((GenericTraversableTemplate)((SeqLike)scala$collection$SeqLike$PermutationsItr$$$outer().thisCollection().map(new Serializable(m) {

                public final Tuple2 apply(Object e)
                {
                    return new Tuple2(e, m$1.getOrElseUpdate(e, new Serializable() {

                        public final int apply()
                        {
                            return $outer._fld1.size();
                        }

                        public int apply$mcI$sp()
                        {
                            return $outer._fld1.size();
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToInteger(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun._cls2 $outer;

                        public 
                        {
                            if(.anonfun._cls2.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun._cls2.this;
                                super();
                                return;
                            }
                        }
                    }
));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                public final HashMap m$1;

                public 
                {
                    this.m$1 = m$1;
                    super();
                }
            }
, Seq$.MODULE$.canBuildFrom())).sortBy(new Serializable() {

                public final int apply(Tuple2 x$2)
                {
                    return x$2._2$mcI$sp();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, scala.math.Ordering.Int..MODULE$)).unzip(Predef$.MODULE$.conforms());
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Seq es = (Seq)tuple2._1();
                Seq is = (Seq)tuple2._2();
                return new Tuple2(es.toBuffer(), is.toArray(ClassTag$.MODULE$.Int()));
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public SeqLike scala$collection$SeqLike$PermutationsItr$$$outer()
        {
            return $outer;
        }

        private final Tuple2 x$1;
        private final Buffer elms;
        private final int idxs[];
        private boolean _hasNext;
        public final SeqLike $outer;

        public PermutationsItr()
        {
            Tuple2 tuple2;
label0:
            {
                if(SeqLike.this == null)
                    throw new NullPointerException();
                this.$outer = SeqLike.this;
                super();
                tuple2 = init();
                if(tuple2 == null)
                    break label0;
                x$1 = new Tuple2(tuple2._1(), tuple2._2());
                elms = (Buffer)x$1._1();
                idxs = (int[])x$1._2();
                _hasNext = true;
                return;
            }
            throw new MatchError(tuple2);
        }
    }

    public class CombinationsItr extends AbstractIterator
    {

        public scala.collection.IndexedSeq scala$collection$SeqLike$CombinationsItr$$elms()
        {
            return scala$collection$SeqLike$CombinationsItr$$elms;
        }

        public int[] scala$collection$SeqLike$CombinationsItr$$cnts()
        {
            return scala$collection$SeqLike$CombinationsItr$$cnts;
        }

        public int[] scala$collection$SeqLike$CombinationsItr$$nums()
        {
            return scala$collection$SeqLike$CombinationsItr$$nums;
        }

        public int[] scala$collection$SeqLike$CombinationsItr$$offs()
        {
            return scala$collection$SeqLike$CombinationsItr$$offs;
        }

        private boolean _hasNext()
        {
            return _hasNext;
        }

        private void _hasNext_$eq(boolean x$1)
        {
            _hasNext = x$1;
        }

        public boolean hasNext()
        {
            return _hasNext();
        }

        public Object next()
        {
            Object _tmp = hasNext() ? BoxedUnit.UNIT : Iterator$.MODULE$.empty().next();
            Builder buf = scala$collection$SeqLike$CombinationsItr$$$outer().newBuilder();
            Predef$ predef$ = Predef$.MODULE$;
            int i = scala$collection$SeqLike$CombinationsItr$$nums().length;
            Range$ range$ = Range$.MODULE$;
            Range range;
            Serializable serializable1;
            Range range3 = new Range(0, i, 1);
            serializable1 = new Serializable(buf) {

                public final void apply(int k)
                {
                    apply$mcVI$sp(k);
                }

                public void apply$mcVI$sp(int k)
                {
                    Predef$ predef$7 = Predef$.MODULE$;
                    Range range6;
                    Serializable serializable3;
                    Range range7 = RichInt$.MODULE$.until$extension0(0, $outer.nums()[k]);
                    serializable3 = new .anonfun.apply.mcVI.sp._cls1(this, k);
                    range6 = range7;
                    if(range7.validateRangeBoundaries(serializable3))
                    {
                        int i1 = range6.start();
                        int terminal1 = range6.terminalElement();
                        int step1 = range6.step();
                        for(; i1 != terminal1; i1 += step1)
                        {
                            int l1 = i1;
                            serializable3.apply(l1);
                        }

                    }
                }

                public CombinationsItr scala$collection$SeqLike$CombinationsItr$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final CombinationsItr $outer;
                public final Builder buf$1;

                public 
                {
                    if(CombinationsItr.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CombinationsItr.this;
                        this.buf$1 = buf$1;
                        super();
                        return;
                    }
                }
            }
;
            range = range3;
            Range range4;
            if(range3.validateRangeBoundaries(serializable1))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                {
                    Predef$ predef$1 = Predef$.MODULE$;
                    int j = scala$collection$SeqLike$CombinationsItr$$nums()[i1];
                    Range$ range$1 = Range$.MODULE$;
                    Serializable serializable;
                    Range range1;
                    range4 = new Range(0, j, 1);
                    serializable = new Serializable(serializable1, i1) {

                        public final Builder apply(int j)
                        {
                            return $outer._fld1.$plus$eq($outer.outer.elms().apply($outer.outer.offs()[k$1] + j));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(BoxesRunTime.unboxToInt(v1));
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun.next._cls1 $outer;
                        public final int k$1;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.k$1 = k$1;
                        super();
                        return;
                    }
                }
                    }
;
                    range1 = range4;
                    if(!range4.validateRangeBoundaries(serializable))
                        continue;
                    int i11 = range1.start();
                    int terminal11 = range1.terminalElement();
                    int step11 = range1.step();
                    for(; i11 != terminal11; i11 += step11)
                    {
                        int k = i11;
                        buf.$plus$eq(((.anonfun.next._cls1) (serializable1)).outer.scala$collection$SeqLike$CombinationsItr$$elms().apply(((.anonfun.next._cls1) (serializable1)).outer.scala$collection$SeqLike$CombinationsItr$$offs()[i1] + k));
                    }

                }

            }
            Object res = buf.result();
            int idx;
            for(idx = scala$collection$SeqLike$CombinationsItr$$nums().length - 1; idx >= 0 && scala$collection$SeqLike$CombinationsItr$$nums()[idx] == scala$collection$SeqLike$CombinationsItr$$cnts()[idx]; idx--);
            int ai[] = scala$collection$SeqLike$CombinationsItr$$nums();
            Predef$ predef$2 = Predef$.MODULE$;
            Range range5;
            if((idx = IndexedSeqOptimized.class.lastIndexWhere(new scala.collection.mutable.ArrayOps.ofInt(ai), new Serializable() {

        public final boolean apply(int x$7)
        {
            return apply$mcZI$sp(x$7);
        }

        public boolean apply$mcZI$sp(int x$7)
        {
            return x$7 > 0;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;

    }
, idx - 1)) < 0)
            {
                _hasNext_$eq(false);
            } else
            {
                int ai1[] = scala$collection$SeqLike$CombinationsItr$$nums();
                Predef$ predef$3 = Predef$.MODULE$;
                int ai2[] = (int[])IndexedSeqOptimized.class.slice(new scala.collection.mutable.ArrayOps.ofInt(ai1), idx + 1, scala$collection$SeqLike$CombinationsItr$$nums().length);
                Predef$ predef$4 = Predef$.MODULE$;
                IntRef sum = new IntRef(BoxesRunTime.unboxToInt(TraversableOnce.class.sum(new scala.collection.mutable.ArrayOps.ofInt(ai2), scala.math.Numeric.IntIsIntegral..MODULE$)) + 1);
                scala$collection$SeqLike$CombinationsItr$$nums()[idx] = scala$collection$SeqLike$CombinationsItr$$nums()[idx] - 1;
                int l = idx + 1;
                Predef$ predef$5 = Predef$.MODULE$;
                int j1 = scala$collection$SeqLike$CombinationsItr$$nums().length;
                Range$ range$2 = Range$.MODULE$;
                Serializable serializable2;
                Range range2;
                range5 = new Range(l, j1, 1);
                serializable2 = new Serializable(sum) {

                    public final void apply(int k)
                    {
                        apply$mcVI$sp(k);
                    }

                    public void apply$mcVI$sp(int k)
                    {
                        int l1 = sum$1.elem;
                        Predef$ predef$7 = Predef$.MODULE$;
                        $outer.nums()[k] = RichInt$.MODULE$.min$extension(l1, $outer.cnts()[k]);
                        sum$1.elem = sum$1.elem - $outer.nums()[k];
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(BoxesRunTime.unboxToInt(v1));
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final CombinationsItr $outer;
                    public final IntRef sum$1;

                public 
                {
                    if(CombinationsItr.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CombinationsItr.this;
                        this.sum$1 = sum$1;
                        super();
                        return;
                    }
                }
                }
;
                range2 = range5;
                if(range5.validateRangeBoundaries(serializable2))
                {
                    int i2 = range2.start();
                    int terminal2 = range2.terminalElement();
                    int step2 = range2.step();
                    for(; i2 != terminal2; i2 += step2)
                    {
                        int k1 = sum.elem;
                        Predef$ predef$6 = Predef$.MODULE$;
                        scala$collection$SeqLike$CombinationsItr$$nums()[i2] = RichInt$.MODULE$.min$extension(k1, scala$collection$SeqLike$CombinationsItr$$cnts()[i2]);
                        sum.elem = sum.elem - scala$collection$SeqLike$CombinationsItr$$nums()[i2];
                    }

                }
            }
            return res;
        }

        private Tuple3 init()
        {
            Nil$ nil$ = Nil$.MODULE$;
            HashMap$ hashmap$ = HashMap$.MODULE$;
            HashMap m = (HashMap)(GenMap)((Builder)((Builder)new HashMap()).$plus$plus$eq(nil$)).result();
            Tuple2 tuple2_1 = ((GenericTraversableTemplate)((SeqLike)scala$collection$SeqLike$CombinationsItr$$$outer().thisCollection().map(new Serializable(m) {

                public final Tuple2 apply(Object e)
                {
                    return new Tuple2(e, m$2.getOrElseUpdate(e, new Serializable() {

                        public final int apply()
                        {
                            return $outer._fld2.size();
                        }

                        public int apply$mcI$sp()
                        {
                            return $outer._fld2.size();
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToInteger(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun._cls4 $outer;

                        public 
                        {
                            if(.anonfun._cls4.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun._cls4.this;
                                super();
                                return;
                            }
                        }
                    }
));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                public final HashMap m$2;

                public 
                {
                    this.m$2 = m$2;
                    super();
                }
            }
, Seq$.MODULE$.ReusableCBF())).sortBy(new Serializable() {

                public final int apply(Tuple2 x$8)
                {
                    return x$8._2$mcI$sp();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, scala.math.Ordering.Int..MODULE$)).unzip(Predef$.MODULE$.conforms());
            Range range1;
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Seq es = (Seq)tuple2._1();
                Seq is = (Seq)tuple2._2();
                int cs[] = new int[m.size()];
                is.foreach(new Serializable(cs) {

                    public final void apply(int i)
                    {
                        apply$mcVI$sp(i);
                    }

                    public void apply$mcVI$sp(int i)
                    {
                        cs$1[i] = cs$1[i] + 1;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(BoxesRunTime.unboxToInt(v1));
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final int cs$1[];

                public 
                {
                    this.cs$1 = cs$1;
                    super();
                }
                }
);
                int ns[] = new int[cs.length];
                IntRef r = new IntRef(n);
                Predef$ predef$ = Predef$.MODULE$;
                int i = ns.length;
                Range$ range$ = Range$.MODULE$;
                Range range;
                Serializable serializable;
                range1 = new Range(0, i, 1);
                serializable = new Serializable(cs, ns, r) {

                    public final void apply(int k)
                    {
                        apply$mcVI$sp(k);
                    }

                    public void apply$mcVI$sp(int k)
                    {
                        int l = r$1.elem;
                        Predef$ predef$2 = Predef$.MODULE$;
                        ns$1[k] = RichInt$.MODULE$.min$extension(l, cs$1[k]);
                        r$1.elem = r$1.elem - ns$1[k];
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(BoxesRunTime.unboxToInt(v1));
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final int cs$1[];
                    public final int ns$1[];
                    public final IntRef r$1;

                public 
                {
                    this.cs$1 = cs$1;
                    this.ns$1 = ns$1;
                    this.r$1 = r$1;
                    super();
                }
                }
;
                range = range1;
                if(range1.validateRangeBoundaries(serializable))
                {
                    int i1 = range.start();
                    int terminal1 = range.terminalElement();
                    int step1 = range.step();
                    for(; i1 != terminal1; i1 += step1)
                    {
                        int j = ((.anonfun.init._cls2) (serializable))._fld1.elem;
                        Predef$ predef$1 = Predef$.MODULE$;
                        ((.anonfun.init._cls2) (serializable))._fld1[i1] = RichInt$.MODULE$.min$extension(j, ((.anonfun.init._cls2) (serializable))._fld1[i1]);
                        ((.anonfun.init._cls2) (serializable))._fld1.elem = ((.anonfun.init._cls2) (serializable))._fld1.elem - ((.anonfun.init._cls2) (serializable))._fld1[i1];
                    }

                }
                return new Tuple3(es.toIndexedSeq(), cs, ns);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public SeqLike scala$collection$SeqLike$CombinationsItr$$$outer()
        {
            return $outer;
        }

        private final int n;
        private final Tuple3 x$4;
        private final scala.collection.IndexedSeq scala$collection$SeqLike$CombinationsItr$$elms;
        private final int scala$collection$SeqLike$CombinationsItr$$cnts[];
        private final int scala$collection$SeqLike$CombinationsItr$$nums[];
        private final int scala$collection$SeqLike$CombinationsItr$$offs[];
        private boolean _hasNext;
        public final SeqLike $outer;

        public CombinationsItr(int n)
        {
            Tuple3 tuple3;
label0:
            {
                this.n = n;
                if(SeqLike.this == null)
                    throw new NullPointerException();
                this.$outer = SeqLike.this;
                super();
                tuple3 = init();
                if(tuple3 == null)
                    break label0;
                x$4 = new Tuple3(tuple3._1(), tuple3._2(), tuple3._3());
                scala$collection$SeqLike$CombinationsItr$$elms = (IndexedSeq)x$4._1();
                scala$collection$SeqLike$CombinationsItr$$cnts = (int[])x$4._2();
                scala$collection$SeqLike$CombinationsItr$$nums = (int[])x$4._3();
                scala$collection$SeqLike$CombinationsItr$$offs = (int[])Predef$.MODULE$.intArrayOps(scala$collection$SeqLike$CombinationsItr$$cnts()).scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                    public final int apply(int x$5, int x$6)
                    {
                        return x$5 + x$6;
                    }

                    public int apply$mcIII$sp(int x$5, int x$6)
                    {
                        return x$5 + x$6;
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
                    }

                    public static final long serialVersionUID = 0L;

                }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.Int()));
                _hasNext = true;
                return;
            }
            throw new MatchError(tuple3);
        }
    }


    public abstract Seq thisCollection();

    public abstract Seq toCollection(Object obj);

    public abstract int length();

    public abstract Object apply(int i);

    public abstract Combiner parCombiner();

    public abstract int lengthCompare(int i);

    public abstract boolean isEmpty();

    public abstract int size();

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract Iterator permutations();

    public abstract Iterator combinations(int i);

    public abstract Object reverse();

    public abstract Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Iterator reverseIterator();

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean endsWith(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq, int i);

    public abstract int lastIndexOfSlice(GenSeq genseq);

    public abstract int lastIndexOfSlice(GenSeq genseq, int i);

    public abstract boolean containsSlice(GenSeq genseq);

    public abstract boolean contains(Object obj);

    public abstract Object union(GenSeq genseq, CanBuildFrom canbuildfrom);

    public abstract Object diff(GenSeq genseq);

    public abstract Object intersect(GenSeq genseq);

    public abstract Object distinct();

    public abstract Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom);

    public abstract Object updated(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $plus$colon(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $colon$plus(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object padTo(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    public abstract Object sortWith(Function2 function2);

    public abstract Object sortBy(Function1 function1, Ordering ordering);

    public abstract Object sorted(Ordering ordering);

    public abstract Seq toSeq();

    public abstract Range indices();

    public abstract SeqView view();

    public abstract SeqView view(int i, int j);

    public abstract String toString();

    // Unreferenced inner class scala/collection/SeqLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends HashMap
    {

        public int _mthdefault(Object k)
        {
            return 0;
        }

        public volatile Object _mthdefault(Object key)
        {
            return BoxesRunTime.boxToInteger(_mthdefault(key));
        }

    }


    // Unreferenced inner class scala/collection/SeqLike$$anon$2

/* anonymous class */
    public class .anon._cls2
        implements SeqView
    {
            private class class
            {

                public static Seq thisCollection(SeqLike $this)
                {
                    return (Seq)$this;
                }

                public static Seq toCollection(SeqLike $this, Object repr)
                {
                    return (Seq)repr;
                }

                public static Combiner parCombiner(SeqLike $this)
                {
                    return ParSeq$.MODULE$.newCombiner();
                }

                public static int lengthCompare(SeqLike $this, int len)
                {
                    if(len >= 0) goto _L2; else goto _L1
_L1:
                    1;
                      goto _L3
_L2:
                    int i;
                    i = 0;
                    for(Iterator it = $this.iterator(); it.hasNext();)
                    {
                        if(i == len)
                            return it.hasNext() ? 1 : 0;
                        it.next();
                        i++;
                    }

                    i - len;
_L3:
                    return;
                }

                public static boolean isEmpty(SeqLike $this)
                {
                    return $this.lengthCompare(0) == 0;
                }

                public static int size(SeqLike $this)
                {
                    return $this.length();
                }

                public static int segmentLength(SeqLike $this, Function1 p, int from)
                {
                    int i = 0;
                    for(Iterator it = $this.iterator().drop(from); it.hasNext() && BoxesRunTime.unboxToBoolean(p.apply(it.next()));)
                        i++;

                    return i;
                }

                public static int indexWhere(SeqLike $this, Function1 p, int from)
                {
                    int i = from;
                    for(Iterator it = $this.iterator().drop(from); it.hasNext();)
                    {
                        if(BoxesRunTime.unboxToBoolean(p.apply(it.next())))
                            return i;
                        i++;
                    }

                    return -1;
                }

                public static int lastIndexWhere(SeqLike $this, Function1 p, int end)
                {
                    int i = $this.length() - 1;
                    Iterator it = $this.reverseIterator();
                    do
                    {
                        if(!it.hasNext())
                            break;
                        Object elem = it.next();
                        if(i <= end && BoxesRunTime.unboxToBoolean(p.apply(elem)))
                            break;
                        i--;
                    } while(true);
                    return i;
                }

                public static Iterator permutations(SeqLike $this)
                {
                    return ((Iterator) ($this.isEmpty() ? Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        $this.repr()
                    })))) : $this. new PermutationsItr()));
                }

                public static Iterator combinations(SeqLike $this, int n)
                {
                    return ((Iterator) (n >= 0 && n <= $this.size() ? $this. new CombinationsItr(n) : Iterator$.MODULE$.empty()));
                }

                public static Object reverse(SeqLike $this)
                {
                    ObjectRef xs = new ObjectRef(Nil$.MODULE$);
                    $this.foreach($this. new Serializable(xs) {

                        public final void apply(Object x)
                        {
                            xs$1.elem = ((List)xs$1.elem).$colon$colon(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef xs$1;

            public 
            {
                this.xs$1 = xs$1;
                super();
            }
                    }
);
                    Builder b = $this.newBuilder();
                    b.sizeHint($this);
                    List these1 = (List)xs.elem;
                    do
                    {
                        if(these1.isEmpty())
                            return b.result();
                        Object obj = these1.head();
                        b.$plus$eq(obj);
                        these1 = (List)these1.tail();
                    } while(true);
                }

                public static Object reverseMap(SeqLike $this, Function1 f, CanBuildFrom bf)
                {
                    ObjectRef xs = new ObjectRef(Nil$.MODULE$);
                    $this.seq().foreach($this. new Serializable(xs) {

                        public final void apply(Object x)
                        {
                            xs$2.elem = ((List)xs$2.elem).$colon$colon(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef xs$2;

            public 
            {
                this.xs$2 = xs$2;
                super();
            }
                    }
);
                    Builder b = bf.apply($this.repr());
                    List these1 = (List)xs.elem;
                    do
                    {
                        if(these1.isEmpty())
                            return b.result();
                        Object obj = these1.head();
                        b.$plus$eq(f.apply(obj));
                        these1 = (List)these1.tail();
                    } while(true);
                }

                public static Iterator reverseIterator(SeqLike $this)
                {
                    return $this.toCollection($this.reverse()).iterator();
                }

                public static boolean startsWith(SeqLike $this, GenSeq that, int offset)
                {
                    Iterator i = $this.iterator().drop(offset);
                    Iterator j;
                    Object obj2;
                    for(j = that.iterator(); j.hasNext() && i.hasNext();)
                    {
                        Object obj;
                        Object obj1;
                        obj2 = i.next();
                        obj1 = j.next();
                        obj = obj2;
                        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false)
                            return false;
                    }

                    return !j.hasNext();
                }

                public static boolean endsWith(SeqLike $this, GenSeq that)
                {
                    Iterator i = $this.iterator().drop($this.length() - that.length());
                    Iterator j;
                    Object obj2;
                    for(j = that.iterator(); i.hasNext() && j.hasNext();)
                    {
                        Object obj;
                        Object obj1;
                        obj2 = i.next();
                        obj1 = j.next();
                        obj = obj2;
                        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false)
                            return false;
                    }

                    return !j.hasNext();
                }

                public static int indexOfSlice(SeqLike $this, GenSeq that)
                {
                    return $this.indexOfSlice(that, 0);
                }

                public static int indexOfSlice(SeqLike $this, GenSeq that, int from)
                {
                    if(!$this.hasDefiniteSize() || !that.hasDefiniteSize()) goto _L2; else goto _L1
_L1:
                    int l;
                    int tl;
                    int clippedFrom;
                    l = $this.length();
                    tl = that.length();
                    clippedFrom = package$.MODULE$.max(0, from);
                    from <= l ? tl >= 1 ? l >= tl ? SeqLike$.MODULE$.scala$collection$SeqLike$$kmpSearch($this.thisCollection(), clippedFrom, l, that.seq(), 0, tl, true) : -1 : clippedFrom : -1;
                      goto _L3
_L2:
                    int i;
                    Seq s;
                    i = from;
                    s = (Seq)$this.thisCollection().drop(from);
_L7:
                    if(!s.isEmpty()) goto _L5; else goto _L4
_L4:
                    -1;
_L3:
                    return;
_L5:
                    if(s.startsWith(that))
                        return i;
                    i++;
                    s = (Seq)s.tail();
                    if(true) goto _L7; else goto _L6
_L6:
                }

                public static int lastIndexOfSlice(SeqLike $this, GenSeq that)
                {
                    return $this.lastIndexOfSlice(that, $this.length());
                }

                public static int lastIndexOfSlice(SeqLike $this, GenSeq that, int end)
                {
                    int l = $this.length();
                    int tl = that.length();
                    int clippedL = package$.MODULE$.min(l - tl, end);
                    return end >= 0 ? tl >= 1 ? l >= tl ? SeqLike$.MODULE$.scala$collection$SeqLike$$kmpSearch($this.thisCollection(), 0, clippedL + tl, that.seq(), 0, tl, false) : -1 : clippedL : -1;
                }

                public static boolean containsSlice(SeqLike $this, GenSeq that)
                {
                    return $this.indexOfSlice(that) != -1;
                }

                public static boolean contains(SeqLike $this, Object elem)
                {
                    return $this.exists($this. new Serializable(elem) {

                        public final boolean apply(Object x$12)
                        {
                            Object obj = elem$1;
                            return x$12 != obj ? x$12 != null ? (x$12 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)x$12, obj) : (x$12 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)x$12, obj) : !x$12.equals(obj) : true : false;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply(v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
            }
                    }
);
                }

                public static Object union(SeqLike $this, GenSeq that, CanBuildFrom bf)
                {
                    return $this.$plus$plus(that, bf);
                }

                public static Object diff(SeqLike $this, GenSeq that)
                {
                    scala.collection.mutable.Map occ = occCounts($this, that.seq());
                    Builder b = $this.newBuilder();
                    $this.foreach($this. new Serializable(occ, b) {

                        public final Object apply(Object x)
                        {
                            if(BoxesRunTime.unboxToInt(occ$1.apply(x)) != 0) goto _L2; else goto _L1
_L1:
                            b$3.$plus$eq(x);
                              goto _L3
_L2:
                            occ$1.update(x, BoxesRunTime.boxToInteger(BoxesRunTime.unboxToInt(occ$1.apply(x)) - 1));
                            BoxedUnit.UNIT;
_L3:
                            return;
                        }

                        public static final long serialVersionUID = 0L;
                        private final scala.collection.mutable.Map occ$1;
                        private final Builder b$3;

            public 
            {
                this.occ$1 = occ$1;
                this.b$3 = b$3;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object intersect(SeqLike $this, GenSeq that)
                {
                    scala.collection.mutable.Map occ = occCounts($this, that.seq());
                    Builder b = $this.newBuilder();
                    $this.foreach($this. new Serializable(occ, b) {

                        public final void apply(Object x)
                        {
                            if(BoxesRunTime.unboxToInt(occ$2.apply(x)) > 0)
                            {
                                b$4.$plus$eq(x);
                                occ$2.update(x, BoxesRunTime.boxToInteger(BoxesRunTime.unboxToInt(occ$2.apply(x)) - 1));
                            }
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final scala.collection.mutable.Map occ$2;
                        private final Builder b$4;

            public 
            {
                this.occ$2 = occ$2;
                this.b$4 = b$4;
                super();
            }
                    }
);
                    return b.result();
                }

                private static scala.collection.mutable.Map occCounts(SeqLike $this, Seq sq)
                {
                    HashMap occ = $this. new HashMap()     public class .anon._cls1 extends HashMap
    {

        public int _mthdefault(Object k)
        {
            return 0;
        }

        public volatile Object _mthdefault(Object key)
        {
            return BoxesRunTime.boxToInteger(_mthdefault(key));
        }

    }
;
                    sq.seq().foreach($this. new Serializable(occ) {

                        public final void apply(Object y)
                        {
                            occ$3.update(y, BoxesRunTime.boxToInteger(BoxesRunTime.unboxToInt(occ$3.apply(y)) + 1));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final HashMap occ$3;

            public 
            {
                this.occ$3 = occ$3;
                super();
            }
                    }
);
                    return occ;
                }

                public static Object distinct(SeqLike $this)
                {
                    Builder b = $this.newBuilder();
                    HashSet seen = (HashSet)HashSet$.MODULE$.apply(Nil$.MODULE$);
                    $this.foreach($this. new Serializable(b, seen) {

                        public final Object apply(Object x)
                        {
                            if(!seen$1.apply(x)) goto _L2; else goto _L1
_L1:
                            BoxedUnit.UNIT;
                              goto _L3
_L2:
                            b$5.$plus$eq(x);
                            seen$1.$plus$eq(x);
_L3:
                            return;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$5;
                        private final HashSet seen$1;

            public 
            {
                this.b$5 = b$5;
                this.seen$1 = seen$1;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Object patch(SeqLike $this, int from, GenSeq patch, int replaced, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    Tuple2 tuple2_1 = $this.splitAt(from);
                    if(tuple2_1 != null)
                    {
                        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                        Object prefix = tuple2._1();
                        Object rest = tuple2._2();
                        b.$plus$plus$eq($this.toCollection(prefix));
                        b.$plus$plus$eq(patch.seq());
                        b.$plus$plus$eq($this.toCollection(rest).view().drop(replaced));
                        return b.result();
                    } else
                    {
                        throw new MatchError(tuple2_1);
                    }
                }

                public static Object updated(SeqLike $this, int index, Object elem, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    Tuple2 tuple2_1 = $this.splitAt(index);
                    if(tuple2_1 != null)
                    {
                        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                        Object prefix = tuple2._1();
                        Object rest = tuple2._2();
                        b.$plus$plus$eq($this.toCollection(prefix));
                        b.$plus$eq(elem);
                        b.$plus$plus$eq((TraversableOnce)$this.toCollection(rest).view().tail());
                        return b.result();
                    } else
                    {
                        throw new MatchError(tuple2_1);
                    }
                }

                public static Object $plus$colon(SeqLike $this, Object elem, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    b.$plus$eq(elem);
                    b.$plus$plus$eq($this.thisCollection());
                    return b.result();
                }

                public static Object $colon$plus(SeqLike $this, Object elem, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    b.$plus$plus$eq($this.thisCollection());
                    b.$plus$eq(elem);
                    return b.result();
                }

                public static Object padTo(SeqLike $this, int len, Object elem, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    int i = $this.length();
                    Predef$ predef$ = Predef$.MODULE$;
                    b.sizeHint(RichInt$.MODULE$.max$extension(i, len));
                    int diff = len - $this.length();
                    b.$plus$plus$eq($this.thisCollection());
                    for(; diff > 0; diff--)
                        b.$plus$eq(elem);

                    return b.result();
                }

                public static boolean corresponds(SeqLike $this, GenSeq that, Function2 p)
                {
                    Iterator i = $this.iterator();
                    Iterator j;
                    for(j = that.iterator(); i.hasNext() && j.hasNext();)
                        if(!BoxesRunTime.unboxToBoolean(p.apply(i.next(), j.next())))
                            return false;

                    return !i.hasNext() && !j.hasNext();
                }

                public static Object sortWith(SeqLike $this, Function2 lt)
                {
                    Ordering$ ordering$ = Ordering$.MODULE$;
                    return $this.sorted(new scala.math.Ordering..anon._cls9(lt));
                }

                public static Object sortBy(SeqLike $this, Function1 f, Ordering ord)
                {
                    return $this.sorted(ord.on(f));
                }

                public static Object sorted(SeqLike $this, Ordering ord)
                {
                    int len = $this.length();
                    ArraySeq arr = new ArraySeq(len);
                    IntRef i = new IntRef(0);
                    $this.seq().foreach($this. new Serializable(arr, i) {

                        public final void apply(Object x)
                        {
                            arr$1.update(i$1.elem, x);
                            i$1.elem = i$1.elem + 1;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ArraySeq arr$1;
                        private final IntRef i$1;

            public 
            {
                this.arr$1 = arr$1;
                this.i$1 = i$1;
                super();
            }
                    }
);
                    Arrays.sort(arr.array(), ord);
                    Builder b = $this.newBuilder();
                    b.sizeHint(len);
                    arr.foreach($this. new Serializable(b) {

                        public final Builder apply(Object x)
                        {
                            return b$6.$plus$eq(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$6;

            public 
            {
                this.b$6 = b$6;
                super();
            }
                    }
);
                    return b.result();
                }

                public static Seq toSeq(SeqLike $this)
                {
                    return $this.thisCollection();
                }

                public static Range indices(SeqLike $this)
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    return RichInt$.MODULE$.until$extension0(0, $this.length());
                }

                public static SeqView view(SeqLike $this)
                {
                    return $this. new SeqView()     public class .anon._cls2
        implements SeqView
    {;
                }

                public static SeqView view(SeqLike $this, int from, int until)
                {
                    return (SeqView)$this.view().slice(from, until);
                }

                public static String toString(SeqLike $this)
                {
                    return TraversableLike.class.toString($this);
                }

                public static void $init$(SeqLike seqlike)
                {
                }
            }


        private Object underlying$lzycompute()
        {
            .anon._cls2 _lcls2 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = $outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls2;
            JVM INSTR monitorexit ;
            throw ;
        }

        public SeqViewLike.Transformed newForced(Function0 xs)
        {
            return SeqViewLike.class.newForced(this, xs);
        }

        public SeqViewLike.Transformed newAppended(GenTraversable that)
        {
            return SeqViewLike.class.newAppended(this, that);
        }

        public SeqViewLike.Transformed newMapped(Function1 f)
        {
            return SeqViewLike.class.newMapped(this, f);
        }

        public SeqViewLike.Transformed newFlatMapped(Function1 f)
        {
            return SeqViewLike.class.newFlatMapped(this, f);
        }

        public SeqViewLike.Transformed newFiltered(Function1 p)
        {
            return SeqViewLike.class.newFiltered(this, p);
        }

        public SeqViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return SeqViewLike.class.newSliced(this, _endpoints);
        }

        public SeqViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return SeqViewLike.class.newDroppedWhile(this, p);
        }

        public SeqViewLike.Transformed newTakenWhile(Function1 p)
        {
            return SeqViewLike.class.newTakenWhile(this, p);
        }

        public SeqViewLike.Transformed newZipped(GenIterable that)
        {
            return SeqViewLike.class.newZipped(this, that);
        }

        public SeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return SeqViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public SeqViewLike.Transformed newReversed()
        {
            return SeqViewLike.class.newReversed(this);
        }

        public SeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return SeqViewLike.class.newPatched(this, _from, _patch, _replaced);
        }

        public SeqViewLike.Transformed newPrepended(Object elem)
        {
            return SeqViewLike.class.newPrepended(this, elem);
        }

        public SeqViewLike.Transformed newTaken(int n)
        {
            return SeqViewLike.class.newTaken(this, n);
        }

        public SeqViewLike.Transformed newDropped(int n)
        {
            return SeqViewLike.class.newDropped(this, n);
        }

        public SeqView reverse()
        {
            return SeqViewLike.class.reverse(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return SeqViewLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return SeqViewLike.class.padTo(this, len, elem, bf);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return SeqViewLike.class.reverseMap(this, f, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return SeqViewLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return SeqViewLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return SeqViewLike.class.$colon$plus(this, elem, bf);
        }

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return SeqViewLike.class.union(this, that, bf);
        }

        public SeqView diff(GenSeq that)
        {
            return SeqViewLike.class.diff(this, that);
        }

        public SeqView intersect(GenSeq that)
        {
            return SeqViewLike.class.intersect(this, that);
        }

        public SeqView sorted(Ordering ord)
        {
            return SeqViewLike.class.sorted(this, ord);
        }

        public String stringPrefix()
        {
            return SeqViewLike.class.stringPrefix(this);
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
            return Seq.class.companion(this);
        }

        public Seq seq()
        {
            return Seq.class.seq(this);
        }

        public Seq thisCollection()
        {
            return class.thisCollection(this);
        }

        public Seq toCollection(Object repr)
        {
            return class.toCollection(this, repr);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int lengthCompare(int len)
        {
            return class.lengthCompare(this, len);
        }

        public boolean isEmpty()
        {
            return class.isEmpty(this);
        }

        public int size()
        {
            return class.size(this);
        }

        public int segmentLength(Function1 p, int from)
        {
            return class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return class.lastIndexWhere(this, p, end);
        }

        public Iterator permutations()
        {
            return class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return class.combinations(this, n);
        }

        public Iterator reverseIterator()
        {
            return class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return class.endsWith(this, that);
        }

        public int indexOfSlice(GenSeq that)
        {
            return class.indexOfSlice(this, that);
        }

        public int indexOfSlice(GenSeq that, int from)
        {
            return class.indexOfSlice(this, that, from);
        }

        public int lastIndexOfSlice(GenSeq that)
        {
            return class.lastIndexOfSlice(this, that);
        }

        public int lastIndexOfSlice(GenSeq that, int end)
        {
            return class.lastIndexOfSlice(this, that, end);
        }

        public boolean containsSlice(GenSeq that)
        {
            return class.containsSlice(this, that);
        }

        public boolean contains(Object elem)
        {
            return class.contains(this, elem);
        }

        public Object distinct()
        {
            return class.distinct(this);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return class.corresponds(this, that, p);
        }

        public Object sortWith(Function2 lt)
        {
            return class.sortWith(this, lt);
        }

        public Object sortBy(Function1 f, Ordering ord)
        {
            return class.sortBy(this, f, ord);
        }

        public Seq toSeq()
        {
            return class.toSeq(this);
        }

        public Range indices()
        {
            return class.indices(this);
        }

        public SeqView view()
        {
            return class.view(this);
        }

        public SeqView view(int from, int until)
        {
            return class.view(this, from, until);
        }

        public boolean isDefinedAt(int idx)
        {
            return GenSeqLike.class.isDefinedAt(this, idx);
        }

        public int prefixLength(Function1 p)
        {
            return GenSeqLike.class.prefixLength(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return GenSeqLike.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return GenSeqLike.class.indexOf(this, elem);
        }

        public int indexOf(Object elem, int from)
        {
            return GenSeqLike.class.indexOf(this, elem, from);
        }

        public int lastIndexOf(Object elem)
        {
            return GenSeqLike.class.lastIndexOf(this, elem);
        }

        public int lastIndexOf(Object elem, int end)
        {
            return GenSeqLike.class.lastIndexOf(this, elem, end);
        }

        public int lastIndexWhere(Function1 p)
        {
            return GenSeqLike.class.lastIndexWhere(this, p);
        }

        public boolean startsWith(GenSeq that)
        {
            return GenSeqLike.class.startsWith(this, that);
        }

        public int hashCode()
        {
            return GenSeqLike.class.hashCode(this);
        }

        public boolean equals(Object that)
        {
            return GenSeqLike.class.equals(this, that);
        }

        public void foreach(Function1 f)
        {
            IterableLike.class.foreach(this, f);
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

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public Iterator iterator()
        {
            return $outer.iterator();
        }

        public int length()
        {
            return $outer.length();
        }

        public Object apply(int idx)
        {
            return $outer.apply(idx);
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

        public volatile TraversableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile IterableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile TraversableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile IterableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile IterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile TraversableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile IterableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile TraversableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile IterableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile IterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile TraversableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile IterableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile IterableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile TraversableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile IterableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile TraversableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile IterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile TraversableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile IterableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private Object underlying;
        private final SeqLike $outer;
        private volatile boolean bitmap$0;

            public 
            {
                if(SeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SeqLike.this;
                    super();
                    scala.Function1.class.$init$(this);
                    scala.PartialFunction.class.$init$(this);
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
                    GenSeqLike.class.$init$(this);
                    GenSeq.class.$init$(this);
                    class..init.(this);
                    Seq.class.$init$(this);
                    ViewMkString.class.$init$(this);
                    GenTraversableViewLike.class.$init$(this);
                    TraversableViewLike.class.$init$(this);
                    GenIterableViewLike.class.$init$(this);
                    IterableViewLike.class.$init$(this);
                    GenSeqViewLike.class.$init$(this);
                    SeqViewLike.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/SeqLike$$anon$3

/* anonymous class */
    public static class .anon._cls3 extends AbstractSeq
        implements scala.collection.IndexedSeq
    {

        public GenericCompanion companion()
        {
            return IndexedSeq.class.companion(this);
        }

        public scala.collection.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public int hashCode()
        {
            return IndexedSeqLike.class.hashCode(this);
        }

        public scala.collection.IndexedSeq thisCollection()
        {
            return IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.IndexedSeq toCollection(Object repr)
        {
            return IndexedSeqLike.class.toCollection(this, repr);
        }

        public Iterator iterator()
        {
            return IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return IndexedSeqLike.class.toBuffer(this);
        }

        public int length()
        {
            return length;
        }

        public Object apply(int x)
        {
            return x2$1.apply(n0$1 + x);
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

        public volatile Seq toCollection(Object repr)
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

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final int length;
        private final int n0$1;
        private final scala.collection.IndexedSeq x2$1;

            public 
            {
                this.n0$1 = n0$1;
                this.x2$1 = x2$1;
                super();
                IndexedSeqLike.class.$init$(this);
                IndexedSeq.class.$init$(this);
                length = n1$1 - n0$1;
            }
    }


    // Unreferenced inner class scala/collection/SeqLike$$anon$4

/* anonymous class */
    public static class .anon._cls4 extends AbstractSeq
        implements scala.collection.IndexedSeq
    {

        public GenericCompanion companion()
        {
            return IndexedSeq.class.companion(this);
        }

        public scala.collection.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public int hashCode()
        {
            return IndexedSeqLike.class.hashCode(this);
        }

        public scala.collection.IndexedSeq thisCollection()
        {
            return IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.IndexedSeq toCollection(Object repr)
        {
            return IndexedSeqLike.class.toCollection(this, repr);
        }

        public Iterator iterator()
        {
            return IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return IndexedSeqLike.class.toBuffer(this);
        }

        public int length()
        {
            return n1$1 - n0$1;
        }

        public Object apply(int x)
        {
            return x2$1.apply(n1$1 - 1 - x);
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

        public volatile Seq toCollection(Object repr)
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

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final int n0$1;
        private final int n1$1;
        private final scala.collection.IndexedSeq x2$1;

            public 
            {
                this.n0$1 = n0$1;
                this.n1$1 = n1$1;
                this.x2$1 = x2$1;
                super();
                IndexedSeqLike.class.$init$(this);
                IndexedSeq.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/SeqLike$$anon$5

/* anonymous class */
    public static class .anon._cls5 extends AbstractSeq
        implements scala.collection.IndexedSeq
    {

        public GenericCompanion companion()
        {
            return IndexedSeq.class.companion(this);
        }

        public scala.collection.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public int hashCode()
        {
            return IndexedSeqLike.class.hashCode(this);
        }

        public scala.collection.IndexedSeq thisCollection()
        {
            return IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.IndexedSeq toCollection(Object repr)
        {
            return IndexedSeqLike.class.toCollection(this, repr);
        }

        public Iterator iterator()
        {
            return IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return IndexedSeqLike.class.toBuffer(this);
        }

        public Iterator wit()
        {
            return wit;
        }

        public int i()
        {
            return i;
        }

        public void i_$eq(int x$1)
        {
            i = x$1;
        }

        public int length()
        {
            return length;
        }

        public Object apply(int x)
        {
            return Warr[x];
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

        public volatile Seq toCollection(Object repr)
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

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final Object Warr[];
        private final int delta;
        private final int done;
        private final Iterator wit;
        private int i;
        private final int length;

            public 
            {
                IndexedSeqLike.class.$init$(this);
                IndexedSeq.class.$init$(this);
                Warr = new Object[n1$1 - n0$1];
                delta = forward$1 ? 1 : -1;
                done = forward$1 ? n1$1 - n0$1 : -1;
                wit = W$1.iterator().drop(n0$1);
                i = forward$1 ? 0 : n1$1 - n0$1 - 1;
                for(; i() != done; i_$eq(i() + delta))
                    Warr[i()] = wit().next();

                length = n1$1 - n0$1;
            }
    }

}
