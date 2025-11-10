// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stream.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            Stream, StreamView, StreamViewLike, Map, 
//            Range, List, IndexedSeq, Set, 
//            Vector

public final class Stream$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return new Stream.StreamCanBuildFrom();
    }

    public Builder newBuilder()
    {
        return new Stream.StreamBuilder();
    }

    public Stream empty()
    {
        return Stream.Empty..MODULE$;
    }

    public Stream apply(Seq xs)
    {
        return xs.toStream();
    }

    public Stream.ConsWrapper consWrapper(Function0 stream)
    {
        return new Stream.ConsWrapper(stream);
    }

    public Stream iterate(Object start, Function1 f)
    {
        Serializable serializable = new Serializable(start, f) {

            public final Stream apply()
            {
                return Stream$.MODULE$.iterate(f$6.apply(start$2), f$6);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Object start$2;
            private final Function1 f$6;

            public 
            {
                this.start$2 = start$2;
                this.f$6 = f$6;
                super();
            }
        }
;
        Stream.cons. 1 = Stream.cons..MODULE$;
        return new Stream.Cons(start, serializable);
    }

    public Stream iterate(Object start, int len, Function1 f)
    {
        return iterate(start, f).take(len);
    }

    public Stream from(int start, int step)
    {
        Serializable serializable = new Serializable(start, step) {

            public final Stream apply()
            {
                return Stream$.MODULE$.from(start$1 + step$1, step$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final int start$1;
            private final int step$1;

            public 
            {
                this.start$1 = start$1;
                this.step$1 = step$1;
                super();
            }
        }
;
        Integer integer = BoxesRunTime.boxToInteger(start);
        Stream.cons. 1 = Stream.cons..MODULE$;
        return new Stream.Cons(integer, serializable);
    }

    public Stream from(int start)
    {
        return from(start, 1);
    }

    public Stream continually(Function0 elem)
    {
        Serializable serializable = new Serializable(elem) {

            public final Stream apply()
            {
                return Stream$.MODULE$.continually(elem$3);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Function0 elem$3;

            public 
            {
                this.elem$3 = elem$3;
                super();
            }
        }
;
        Object obj = elem.apply();
        Stream.cons. 1 = Stream.cons..MODULE$;
        return new Stream.Cons(obj, serializable);
    }

    public Stream fill(int n, Function0 elem)
    {
        if(n > 0) goto _L2; else goto _L1
_L1:
        Stream.Empty..MODULE$;
          goto _L3
_L2:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(n, elem) {

            public final Stream apply()
            {
                return Stream$.MODULE$.fill(n$2 - 1, elem$2);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final int n$2;
            private final Function0 elem$2;

            public 
            {
                this.n$2 = n$2;
                this.elem$2 = elem$2;
                super();
            }
        }
;
        obj = elem.apply();
        Stream.cons. 1 = Stream.cons..MODULE$;
        new Stream.Cons(obj, serializable);
_L3:
        return;
    }

    public Stream tabulate(int n, Function1 f)
    {
        return scala$collection$immutable$Stream$$loop$6(0, n, f);
    }

    public Stream range(Object start, Object end, Object step, Integral evidence$1)
    {
        Integral num;
        Predef$ predef$ = Predef$.MODULE$;
        num = (Integral)evidence$1;
        if(num.mkOrderingOps(step).$less(num.zero()) ? !num.mkOrderingOps(start).$less$eq(end) : !num.mkOrderingOps(end).$less$eq(start)) goto _L2; else goto _L1
_L1:
        Stream.Empty..MODULE$;
          goto _L3
_L2:
        Serializable serializable;
        serializable = new Serializable(start, end, step, evidence$1, num) {

            public final Stream apply()
            {
                return Stream$.MODULE$.range(num$1.mkNumericOps(start$3).$plus(step$2), end$2, step$2, evidence$1$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Object start$3;
            private final Object end$2;
            private final Object step$2;
            private final Integral evidence$1$1;
            private final Integral num$1;

            public 
            {
                this.start$3 = start$3;
                this.end$2 = end$2;
                this.step$2 = step$2;
                this.evidence$1$1 = evidence$1$1;
                this.num$1 = num$1;
                super();
            }
        }
;
        Stream.cons. 1 = Stream.cons..MODULE$;
        new Stream.Cons(start, serializable);
_L3:
        return;
    }

    public Stream.Cons filteredTail(Stream stream, Function1 p)
    {
        Serializable serializable = new Serializable(stream, p) {

            public final Stream apply()
            {
                return ((Stream)stream$2.tail()).filter(p$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream stream$2;
            private final Function1 p$1;

            public 
            {
                this.stream$2 = stream$2;
                this.p$1 = p$1;
                super();
            }
        }
;
        Object obj = stream.head();
        Stream.cons. 1 = Stream.cons..MODULE$;
        return new Stream.Cons(obj, serializable);
    }

    public Stream.Cons collectedTail(Stream stream, PartialFunction pf, CanBuildFrom bf)
    {
        Serializable serializable = new Serializable(stream, pf, bf) {

            public final Stream apply()
            {
                return (Stream)((Stream)stream$1.tail()).collect(pf$1, bf$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream stream$1;
            private final PartialFunction pf$1;
            private final CanBuildFrom bf$1;

            public 
            {
                this.stream$1 = stream$1;
                this.pf$1 = pf$1;
                this.bf$1 = bf$1;
                super();
            }
        }
;
        Object obj = pf.apply(stream.head());
        Stream.cons. 1 = Stream.cons..MODULE$;
        return new Stream.Cons(obj, serializable);
    }

    public volatile GenTraversable range(Object start, Object end, Object step, Integral evidence$2)
    {
        return range(start, end, step, evidence$2);
    }

    public volatile GenTraversable tabulate(int n, Function1 f)
    {
        return tabulate(n, f);
    }

    public volatile GenTraversable fill(int n, Function0 elem)
    {
        return fill(n, elem);
    }

    public volatile GenTraversable iterate(Object start, int len, Function1 f)
    {
        return iterate(start, len, f);
    }

    public volatile GenTraversable apply(Seq elems)
    {
        return apply(elems);
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    public final Stream scala$collection$immutable$Stream$$loop$6(int i, int n$3, Function1 f$7)
    {
        if(i < n$3) goto _L2; else goto _L1
_L1:
        Stream.Empty..MODULE$;
          goto _L3
_L2:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(n$3, f$7, i) {

            public final Stream apply()
            {
                return Stream$.MODULE$.scala$collection$immutable$Stream$$loop$6(i$1 + 1, n$3, f$7);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final int n$3;
            private final Function1 f$7;
            private final int i$1;

            public 
            {
                this.n$3 = n$3;
                this.f$7 = f$7;
                this.i$1 = i$1;
                super();
            }
        }
;
        obj = f$7.apply(BoxesRunTime.boxToInteger(i));
        Stream.cons. 1 = Stream.cons..MODULE$;
        new Stream.Cons(obj, serializable);
_L3:
        return;
    }

    private Stream$()
    {
    }

    public static final Stream$ MODULE$ = this;

    static 
    {
        new Stream$();
    }

    // Unreferenced inner class scala/collection/immutable/Stream$$anon$1

/* anonymous class */
    public class anon._cls1
        implements StreamView
    {

        private Stream underlying$lzycompute()
        {
            anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = (Stream)$outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Object force(CanBuildFrom bf)
        {
            return StreamViewLike.class.force(this, bf);
        }

        public StreamViewLike.Transformed newForced(Function0 xs)
        {
            return StreamViewLike.class.newForced(this, xs);
        }

        public StreamViewLike.Transformed newAppended(GenTraversable that)
        {
            return StreamViewLike.class.newAppended(this, that);
        }

        public StreamViewLike.Transformed newMapped(Function1 f)
        {
            return StreamViewLike.class.newMapped(this, f);
        }

        public StreamViewLike.Transformed newFlatMapped(Function1 f)
        {
            return StreamViewLike.class.newFlatMapped(this, f);
        }

        public StreamViewLike.Transformed newFiltered(Function1 p)
        {
            return StreamViewLike.class.newFiltered(this, p);
        }

        public StreamViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return StreamViewLike.class.newSliced(this, _endpoints);
        }

        public StreamViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return StreamViewLike.class.newDroppedWhile(this, p);
        }

        public StreamViewLike.Transformed newTakenWhile(Function1 p)
        {
            return StreamViewLike.class.newTakenWhile(this, p);
        }

        public StreamViewLike.Transformed newZipped(GenIterable that)
        {
            return StreamViewLike.class.newZipped(this, that);
        }

        public StreamViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return StreamViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public StreamViewLike.Transformed newReversed()
        {
            return StreamViewLike.class.newReversed(this);
        }

        public StreamViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return StreamViewLike.class.newPatched(this, _from, _patch, _replaced);
        }

        public StreamViewLike.Transformed newPrepended(Object elem)
        {
            return StreamViewLike.class.newPrepended(this, elem);
        }

        public String stringPrefix()
        {
            return StreamViewLike.class.stringPrefix(this);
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

        public String viewIdentifier()
        {
            return scala.collection.TraversableViewLike.class.viewIdentifier(this);
        }

        public String viewIdString()
        {
            return scala.collection.TraversableViewLike.class.viewIdString(this);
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

        public String toString()
        {
            return scala.collection.TraversableViewLike.class.toString(this);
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

        public boolean isEmpty()
        {
            return scala.collection.SeqLike.class.isEmpty(this);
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

        public void foreach(Function1 f)
        {
            scala.collection.IterableLike.class.foreach(this, f);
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

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Object tail()
        {
            return scala.collection.TraversableLike.class.tail(this);
        }

        public Object last()
        {
            return scala.collection.TraversableLike.class.last(this);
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

        public Stream underlying()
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

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public volatile Object underlying()
        {
            return underlying();
        }

        private Stream underlying;
        private final Stream $outer;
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
                    StreamViewLike.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return (Stream)result$1.elem;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$map$1

/* anonymous class */
    public class anonfun.map._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            Stream stream;
            Function1 function1;
            CanBuildFrom canbuildfrom;
            canbuildfrom = Stream$.MODULE$.canBuildFrom();
            function1 = f$1;
            stream = (Stream)$outer.tail();
            if(!(canbuildfrom.apply(stream.repr()) instanceof Stream.StreamBuilder)) goto _L2; else goto _L1
_L1:
            if(!stream.isEmpty()) goto _L4; else goto _L3
_L3:
            Stream.Empty..MODULE$;
              goto _L5
_L4:
            Object obj;
            anonfun.map._cls1 _lcls1;
            _lcls1 = new anonfun.map._cls1(stream, function1);
            obj = function1.apply(stream.head());
            Stream.cons. 1 = Stream.cons..MODULE$;
            new Stream.Cons(obj, _lcls1);
              goto _L5
_L2:
            scala.collection.TraversableLike.class.map(stream, function1, canbuildfrom);
_L5:
            (Stream);
            return;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Function1 f$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$zip$1

/* anonymous class */
    public class anonfun.zip._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return (Stream)((Stream)$outer.tail()).zip((GenIterable)that$2.tail(), Stream$.MODULE$.canBuildFrom());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final GenIterable that$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.that$2 = that$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$take$1

/* anonymous class */
    public class anonfun.take._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.empty();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$take$2

/* anonymous class */
    public class anonfun.take._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((Stream)$outer.tail()).take(n$1 - 1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final int n$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$init$1

/* anonymous class */
    public class anonfun.init._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((Stream)$outer.tail()).init();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$append$1

/* anonymous class */
    public class anonfun.append._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((Stream)$outer.tail()).append(rest$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Function0 rest$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.rest$1 = rest$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$flatMap$1

/* anonymous class */
    public class anonfun.flatMap._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            Stream stream;
            Function1 function1;
            CanBuildFrom canbuildfrom;
            canbuildfrom = Stream$.MODULE$.canBuildFrom();
            function1 = f$2;
            stream = (Stream)((Stream)nonEmptyPrefix$1.elem).tail();
            if(!(canbuildfrom.apply(stream.repr()) instanceof Stream.StreamBuilder)) goto _L2; else goto _L1
_L1:
            if(!stream.isEmpty()) goto _L4; else goto _L3
_L3:
            Stream.Empty..MODULE$;
              goto _L5
_L4:
            Stream prefix1;
            ObjectRef nonEmptyPrefix1;
            nonEmptyPrefix1 = new ObjectRef(stream);
            prefix1 = ((GenTraversableOnce)function1.apply(((Stream)nonEmptyPrefix1.elem).head())).toStream();
            do
            {
                if(((Stream)nonEmptyPrefix1.elem).isEmpty() || !prefix1.isEmpty())
                    break;
                nonEmptyPrefix1.elem = (Stream)((Stream)nonEmptyPrefix1.elem).tail();
                if(!((Stream)nonEmptyPrefix1.elem).isEmpty())
                    prefix1 = ((GenTraversableOnce)function1.apply(((Stream)nonEmptyPrefix1.elem).head())).toStream();
            } while(true);
            ((Stream)nonEmptyPrefix1.elem).isEmpty() ? Stream$.MODULE$.empty() : prefix1.append(new anonfun.flatMap._cls1(stream, function1, nonEmptyPrefix1));
              goto _L5
_L2:
            scala.collection.TraversableLike.class.flatMap(stream, function1, canbuildfrom);
_L5:
            (Stream);
            return;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Function1 f$2;
        private final ObjectRef nonEmptyPrefix$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$2 = f$2;
                    this.nonEmptyPrefix$1 = nonEmptyPrefix$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scanLeft$1

/* anonymous class */
    public class anonfun.scanLeft._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return (Stream)((Stream)$outer.tail()).scanLeft(op$1.apply(z$1, $outer.head()), op$1, Stream$.MODULE$.canBuildFrom());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Object z$1;
        private final Function2 op$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$partition$1

/* anonymous class */
    public class anonfun.partition._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$1)
        {
            return BoxesRunTime.unboxToBoolean(p$2.apply(x$1));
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


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$partition$2

/* anonymous class */
    public class anonfun.partition._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$2)
        {
            return BoxesRunTime.unboxToBoolean(p$2.apply(x$2));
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


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$takeWhile$1

/* anonymous class */
    public class anonfun.takeWhile._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((Stream)$outer.tail()).takeWhile(p$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Function1 p$3;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$3 = p$3;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$$plus$plus$1

/* anonymous class */
    public class anonfun..plus.plus._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return (Stream)((Stream)$outer.tail()).$plus$plus(that$1, Stream$.MODULE$.canBuildFrom());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final GenTraversableOnce that$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.that$1 = that$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$$plus$colon$1

/* anonymous class */
    public class anonfun..plus.colon._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return $outer;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scala$collection$immutable$Stream$$loop$4$1

/* anonymous class */
    public class anonfun.scala.collection.immutable.Stream..loop._cls4._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return $outer.scala$collection$immutable$Stream$$loop$4((Set)seen$1.$plus(rest$2.head()), (Stream)rest$2.tail());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Set seen$1;
        private final Stream rest$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.seen$1 = seen$1;
                    this.rest$2 = rest$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scala$collection$immutable$Stream$$loop$5$1

/* anonymous class */
    public class anonfun.scala.collection.immutable.Stream..loop._cls5._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return elem$1;
        }

        public static final long serialVersionUID = 0L;
        public final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scala$collection$immutable$Stream$$loop$5$2

/* anonymous class */
    public class anonfun.scala.collection.immutable.Stream..loop._cls5._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return $outer.scala$collection$immutable$Stream$$loop$5(len$1 - 1, (Stream)these$1.tail(), elem$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Object elem$1;
        private final int len$1;
        private final Stream these$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.elem$1 = elem$1;
                    this.len$1 = len$1;
                    this.these$1 = these$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scala$collection$immutable$Stream$$flatten1$1$1

/* anonymous class */
    public class anonfun.scala.collection.immutable.Stream..flatten1._cls1._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return $outer.scala$collection$immutable$Stream$$flatten1$1((Traversable)t$1.tail(), asTraversable$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream $outer;
        private final Function1 asTraversable$1;
        private final Traversable t$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.asTraversable$1 = asTraversable$1;
                    this.t$1 = t$1;
                    super();
                    return;
                }
            }
    }

}
