// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqLike.scala

package scala.collection;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Serializable;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Range;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArraySeq;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.math.package$;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.ObjectRef;

// Referenced classes of package scala.collection:
//            IndexedSeq, Seq, SeqView, Iterator, 
//            TraversableView, SeqLike, AbstractSeq, TraversableLike, 
//            IterableLike, GenSeqLike, IndexedSeqLike, GenTraversable, 
//            GenMap, GenIterable, IterableView, GenSeq, 
//            Traversable, Iterable, TraversableOnce, TraversableViewLike, 
//            IterableViewLike, SeqViewLike, GenTraversableOnce, Parallel, 
//            GenSet, GenSetLike

public final class SeqLike$
{

    private scala.collection.IndexedSeq kmpOptimizeWord(final Seq W, final int n0, final int n1, final boolean forward)
    {
        scala.collection.IndexedSeq indexedseq1;
        if(W instanceof scala.collection.IndexedSeq)
        {
            scala.collection.IndexedSeq indexedseq = (scala.collection.IndexedSeq)W;
            indexedseq1 = !forward || n0 != 0 || n1 != W.length() ? forward ? new scala.collection.IndexedSeq(n0, n1, indexedseq) {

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
 : new scala.collection.IndexedSeq(n0, n1, indexedseq) {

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
 : indexedseq;
        } else
        {
            indexedseq1 = new scala.collection.IndexedSeq() {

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
;
        }
        return indexedseq1;
    }

    private int[] kmpJumpTable(scala.collection.IndexedSeq Wopt, int wlen)
    {
        int arr[] = new int[wlen];
        int pos = 2;
        int cnd = 0;
        arr[0] = -1;
        arr[1] = 0;
        Object obj2;
        while(pos < wlen) 
        {
            Object obj;
            Object obj1;
            obj2 = Wopt.apply(pos - 1);
            obj1 = Wopt.apply(cnd);
            obj = obj2;
            if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
            {
                arr[pos] = cnd + 1;
                pos++;
                cnd++;
            } else
            if(cnd > 0)
            {
                cnd = arr[cnd];
            } else
            {
                arr[pos] = 0;
                pos++;
            }
        }
        return arr;
    }

    public int scala$collection$SeqLike$$kmpSearch(Seq S, int m0, int m1, Seq W, int n0, int n1, boolean forward)
    {
        if(n1 != n0 + 1) goto _L2; else goto _L1
_L1:
        forward ? clipR$1(S.indexOf(W.apply(n0), m0), m1) : clipL$1(S.lastIndexOf(W.apply(n0), m1 - 1), m0 - 1);
          goto _L3
_L2:
        if(m1 - m0 != n1 - n0) goto _L5; else goto _L4
_L4:
        TraversableView traversableview;
        TraversableView traversableview1 = S.view().slice(m0, m1);
        traversableview1;
        traversableview1;
        traversableview = W.view().slice(n0, n1);
        JVM INSTR ifnonnull 121;
           goto _L6 _L7
_L6:
        JVM INSTR pop ;
        if(traversableview == null) goto _L9; else goto _L8
_L7:
        traversableview;
        equals();
        JVM INSTR ifeq 133;
           goto _L9 _L8
_L9:
        m0;
          goto _L3
_L8:
        -1;
          goto _L3
_L5:
        int j;
        Object obj4;
        Object obj5;
        if(S instanceof scala.collection.IndexedSeq)
        {
            scala.collection.IndexedSeq Wopt = kmpOptimizeWord(W, n0, n1, forward);
            int T[] = kmpJumpTable(Wopt, n1 - n0);
            int i = 0;
            int m = 0;
            int zero = forward ? m0 : m1 - 1;
            int delta = forward ? 1 : -1;
            do
            {
                if(i + m >= m1 - m0)
                    break;
                Object obj;
                Object obj1;
                obj4 = Wopt.apply(i);
                obj1 = S.apply(zero + delta * (i + m));
                obj = obj4;
                if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
                {
                    if(++i == n1 - n0)
                        return forward ? m + m0 : m1 - m - i;
                } else
                {
                    int ti = T[i];
                    m += i - ti;
                    if(i > 0)
                        i = ti;
                }
            } while(true);
            j = -1;
        } else
        {
            Iterator iter = S.iterator().drop(m0);
            scala.collection.IndexedSeq Wopt = kmpOptimizeWord(W, n0, n1, true);
            int T[] = kmpJumpTable(Wopt, n1 - n0);
            Object cache[] = new Object[n1 - n0];
            int largest = 0;
            int i = 0;
            int m = 0;
            int answer = -1;
            do
            {
                if((m + m0 + n1) - n0 > m1)
                    break;
                for(; i + m >= largest; largest++)
                    cache[largest % (n1 - n0)] = iter.next();

                Object obj2;
                Object obj3;
                obj5 = Wopt.apply(i);
                obj3 = cache[(i + m) % (n1 - n0)];
                obj2 = obj5;
                if(obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj2, obj3) : obj2.equals(obj3) : false : true)
                {
                    if(++i == n1 - n0)
                    {
                        if(forward)
                            return m + m0;
                        i--;
                        answer = m + m0;
                        int ti = T[i];
                        m += i - ti;
                        if(i > 0)
                            i = ti;
                    }
                } else
                {
                    int ti = T[i];
                    m += i - ti;
                    if(i > 0)
                        i = ti;
                }
            } while(true);
            j = answer;
        }
        j;
_L3:
        return;
    }

    public int indexOf(Seq source, int sourceOffset, int sourceCount, Seq target, int targetOffset, int targetCount, int fromIndex)
    {
        int slen = source.length();
        int clippedFrom = package$.MODULE$.max(0, fromIndex);
        int s0 = package$.MODULE$.min(slen, sourceOffset + clippedFrom);
        int s1 = package$.MODULE$.min(slen, s0 + sourceCount);
        int tlen = target.length();
        int t0 = package$.MODULE$.min(tlen, targetOffset);
        int t1 = package$.MODULE$.min(tlen, t0 + targetCount);
        int ans;
        return clippedFrom <= slen - sourceOffset ? t1 - t0 >= 1 ? s1 - s0 >= t1 - t0 ? (ans = scala$collection$SeqLike$$kmpSearch(source, s0, s1, target, t0, t1, true)) >= 0 ? ans - package$.MODULE$.min(slen, sourceOffset) : ans : -1 : s0 : -1;
    }

    public int lastIndexOf(Seq source, int sourceOffset, int sourceCount, Seq target, int targetOffset, int targetCount, int fromIndex)
    {
        int slen = source.length();
        int tlen = target.length();
        int s0 = package$.MODULE$.min(slen, sourceOffset);
        int s1 = package$.MODULE$.min(slen, s0 + sourceCount);
        int clippedFrom = package$.MODULE$.min(s1 - s0, fromIndex);
        int t0 = package$.MODULE$.min(tlen, targetOffset);
        int t1 = package$.MODULE$.min(tlen, t0 + targetCount);
        int fixed_s1 = package$.MODULE$.min(s1, (s0 + clippedFrom + (t1 - t0)) - 1);
        int ans;
        return clippedFrom >= 0 ? t1 - t0 >= 1 ? fixed_s1 - s0 >= t1 - t0 ? (ans = scala$collection$SeqLike$$kmpSearch(source, s0, fixed_s1, target, t0, t1, false)) >= 0 ? ans - s0 : ans : -1 : s0 + clippedFrom : -1;
    }

    private final int clipR$1(int x, int y)
    {
        return x >= y ? -1 : x;
    }

    private final int clipL$1(int x, int y)
    {
        return x <= y ? -1 : x;
    }

    private SeqLike$()
    {
    }

    public static final SeqLike$ MODULE$ = this;

    static 
    {
        new SeqLike$();
    }

    // Unreferenced inner class scala/collection/SeqLike$$anon$1

/* anonymous class */
    public class anon._cls1 extends HashMap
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
    public class anon._cls2
        implements SeqView
    {

        private Object underlying$lzycompute()
        {
            anon._cls2 _lcls2 = this;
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
            return SeqLike.class.thisCollection(this);
        }

        public Seq toCollection(Object repr)
        {
            return SeqLike.class.toCollection(this, repr);
        }

        public Combiner parCombiner()
        {
            return SeqLike.class.parCombiner(this);
        }

        public int lengthCompare(int len)
        {
            return SeqLike.class.lengthCompare(this, len);
        }

        public boolean isEmpty()
        {
            return SeqLike.class.isEmpty(this);
        }

        public int size()
        {
            return SeqLike.class.size(this);
        }

        public int segmentLength(Function1 p, int from)
        {
            return SeqLike.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return SeqLike.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return SeqLike.class.lastIndexWhere(this, p, end);
        }

        public Iterator permutations()
        {
            return SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return SeqLike.class.combinations(this, n);
        }

        public Iterator reverseIterator()
        {
            return SeqLike.class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return SeqLike.class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return SeqLike.class.endsWith(this, that);
        }

        public int indexOfSlice(GenSeq that)
        {
            return SeqLike.class.indexOfSlice(this, that);
        }

        public int indexOfSlice(GenSeq that, int from)
        {
            return SeqLike.class.indexOfSlice(this, that, from);
        }

        public int lastIndexOfSlice(GenSeq that)
        {
            return SeqLike.class.lastIndexOfSlice(this, that);
        }

        public int lastIndexOfSlice(GenSeq that, int end)
        {
            return SeqLike.class.lastIndexOfSlice(this, that, end);
        }

        public boolean containsSlice(GenSeq that)
        {
            return SeqLike.class.containsSlice(this, that);
        }

        public boolean contains(Object elem)
        {
            return SeqLike.class.contains(this, elem);
        }

        public Object distinct()
        {
            return SeqLike.class.distinct(this);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return SeqLike.class.corresponds(this, that, p);
        }

        public Object sortWith(Function2 lt)
        {
            return SeqLike.class.sortWith(this, lt);
        }

        public Object sortBy(Function1 f, Ordering ord)
        {
            return SeqLike.class.sortBy(this, f, ord);
        }

        public Seq toSeq()
        {
            return SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return SeqLike.class.indices(this);
        }

        public SeqView view()
        {
            return SeqLike.class.view(this);
        }

        public SeqView view(int from, int until)
        {
            return SeqLike.class.view(this, from, until);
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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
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
                    SeqLike.class.$init$(this);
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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$diff$1

/* anonymous class */
    public class anonfun.diff._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$sorted$1

/* anonymous class */
    public class anonfun.sorted._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$sorted$2

/* anonymous class */
    public class anonfun.sorted._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$reverse$1

/* anonymous class */
    public class anonfun.reverse._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$contains$1

/* anonymous class */
    public class anonfun.contains._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$distinct$1

/* anonymous class */
    public class anonfun.distinct._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$intersect$1

/* anonymous class */
    public class anonfun.intersect._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$occCounts$1

/* anonymous class */
    public class anonfun.occCounts._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/collection/SeqLike$$anonfun$reverseMap$1

/* anonymous class */
    public class anonfun.reverseMap._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
