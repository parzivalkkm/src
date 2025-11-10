// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.immutable;

import java.util.concurrent.atomic.AtomicInteger;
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
import scala.collection.BufferedIterator;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Signalling;
import scala.collection.immutable.HashMap;
import scala.collection.immutable.HashMap$;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.TrieIterator;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.CombinerFactory;
import scala.collection.parallel.IterableSplitter;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.ParIterableLike;
import scala.collection.parallel.ParIterableView;
import scala.collection.parallel.ParMap;
import scala.collection.parallel.ParMapLike;
import scala.collection.parallel.ParSeq;
import scala.collection.parallel.ParSet;
import scala.collection.parallel.RemainsIterator;
import scala.collection.parallel.SeqSplitter;
import scala.collection.parallel.Splitter;
import scala.collection.parallel.TaskSupport;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParMap, ParHashMap$, HashMapCombiner$, ParIterable, 
//            ParSeq, ParSet, HashMapCombiner

public class ParHashMap
    implements scala.collection.parallel.immutable.ParMap, Serializable
{
    public class ParHashMapIterator
        implements IterableSplitter
    {

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public Seq splitWithSignalling()
        {
            return scala.collection.parallel.IterableSplitter.class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return scala.collection.parallel.IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return scala.collection.parallel.IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return scala.collection.parallel.IterableSplitter.class.debugInformation(this);
        }

        public scala.collection.parallel.IterableSplitter.Taken newTaken(int until)
        {
            return scala.collection.parallel.IterableSplitter.class.newTaken(this, until);
        }

        public scala.collection.parallel.IterableSplitter.Taken newSliceInternal(scala.collection.parallel.IterableSplitter.Taken it, int from1)
        {
            return scala.collection.parallel.IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return scala.collection.parallel.IterableSplitter.class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return scala.collection.parallel.IterableSplitter.class.slice(this, from1, until1);
        }

        public scala.collection.parallel.IterableSplitter.Mapped map(Function1 f)
        {
            return scala.collection.parallel.IterableSplitter.class.map(this, f);
        }

        public scala.collection.parallel.IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return scala.collection.parallel.IterableSplitter.class.appendParIterable(this, that);
        }

        public scala.collection.parallel.IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return scala.collection.parallel.IterableSplitter.class.zipParSeq(this, that);
        }

        public scala.collection.parallel.IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return scala.collection.parallel.IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public int count(Function1 p)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            scala.collection.parallel.AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            scala.collection.parallel.AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return scala.collection.parallel.RemainsIterator.class.isRemainingCheap(this);
        }

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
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

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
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

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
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

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
        }

        public scala.collection.immutable.Map toMap(scala.Predef..less.colon.less ev)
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

        public Iterator triter()
        {
            return triter;
        }

        public void triter_$eq(Iterator x$1)
        {
            triter = x$1;
        }

        public int sz()
        {
            return sz;
        }

        public int i()
        {
            return i;
        }

        public void i_$eq(int x$1)
        {
            i = x$1;
        }

        public IterableSplitter dup()
        {
            Iterator iterator1 = triter();
            ParHashMapIterator parhashmapiterator;
            if(iterator1 instanceof TrieIterator)
            {
                TrieIterator trieiterator = (TrieIterator)iterator1;
                parhashmapiterator = dupFromIterator(trieiterator.dupIterator());
            } else
            {
                Buffer buff = triter().toBuffer();
                triter_$eq(buff.iterator());
                parhashmapiterator = dupFromIterator(buff.iterator());
            }
            return parhashmapiterator;
        }

        private ParHashMapIterator dupFromIterator(Iterator it)
        {
            ParHashMapIterator phit = scala$collection$parallel$immutable$ParHashMap$ParHashMapIterator$$$outer(). new ParHashMapIterator(it, sz());
            phit.i_$eq(i());
            return phit;
        }

        public Seq split()
        {
            if(remaining() >= 2) goto _L2; else goto _L1
_L1:
            (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ParHashMapIterator[] {
                this
            })));
              goto _L3
_L2:
            Iterator iterator1 = triter();
            if(!(iterator1 instanceof TrieIterator)) goto _L5; else goto _L4
_L4:
            Seq seq1;
            TrieIterator trieiterator = (TrieIterator)iterator1;
            int previousRemaining = remaining();
            Tuple2 tuple2 = trieiterator.split();
            if(tuple2 != null && tuple2._1() != null)
            {
                Tuple3 tuple3 = new Tuple3(((Tuple2)tuple2._1())._1(), BoxesRunTime.boxToInteger(((Tuple2)tuple2._1())._2$mcI$sp()), tuple2._2());
                Iterator fst = (Iterator)tuple3._1();
                int fstlength = BoxesRunTime.unboxToInt(tuple3._2());
                Iterator snd = (Iterator)tuple3._3();
                int sndlength = previousRemaining - fstlength;
                seq1 = (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ParHashMapIterator[] {
                    scala$collection$parallel$immutable$ParHashMap$ParHashMapIterator$$$outer(). new ParHashMapIterator(fst, fstlength), scala$collection$parallel$immutable$ParHashMap$ParHashMapIterator$$$outer(). new ParHashMapIterator(snd, sndlength)
                })));
            } else
            {
                throw new MatchError(tuple2);
            }
              goto _L6
_L5:
            Tuple2 tuple2_2;
            Buffer buff = triter().toBuffer();
            tuple2_2 = buff.splitAt(buff.length() / 2);
            if(tuple2_2 == null) goto _L8; else goto _L7
_L7:
            Tuple2 tuple2_1 = new Tuple2(tuple2_2._1(), tuple2_2._2());
            Buffer fp = (Buffer)tuple2_1._1();
            Buffer sp = (Buffer)tuple2_1._2();
            seq1 = (Seq)((TraversableLike)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Buffer[] {
                fp, sp
            })))).map(new Serializable() {

                public final ParHashMapIterator apply(Buffer b)
                {
                    return $outer.outer(). new ParHashMapIterator(b.iterator(), b.length());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Buffer)v1);
                }

                public static final long serialVersionUID = 0L;
                private final ParHashMapIterator $outer;

                public 
                {
                    if(ParHashMapIterator.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = ParHashMapIterator.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
_L6:
            seq1;
_L3:
            return;
_L8:
            throw new MatchError(tuple2_2);
        }

        public Tuple2 next()
        {
            i_$eq(i() + 1);
            Tuple2 r = (Tuple2)triter().next();
            return r;
        }

        public boolean hasNext()
        {
            return i() < sz();
        }

        public int remaining()
        {
            return sz() - i();
        }

        public String toString()
        {
            return (new StringBuilder()).append("HashTrieIterator(").append(BoxesRunTime.boxToInteger(sz())).append(")").toString();
        }

        public ParHashMap scala$collection$parallel$immutable$ParHashMap$ParHashMapIterator$$$outer()
        {
            return $outer;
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

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile Iterator slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Iterator take(int n)
        {
            return take(n);
        }

        public volatile Object next()
        {
            return next();
        }

        private Iterator triter;
        private final int sz;
        private int i;
        public final ParHashMap $outer;
        private Signalling signalDelegate;

        public ParHashMapIterator(Iterator triter, int sz)
        {
            this.triter = triter;
            this.sz = sz;
            if(ParHashMap.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParHashMap.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                scala.collection.parallel.RemainsIterator.class.$init$(this);
                scala.collection.parallel.AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                scala.collection.parallel.IterableSplitter.class.$init$(this);
                i = 0;
                return;
            }
        }
    }


    public static void totalcombines_$eq(AtomicInteger atomicinteger)
    {
        ParHashMap$.MODULE$.totalcombines_$eq(atomicinteger);
    }

    public static AtomicInteger totalcombines()
    {
        return ParHashMap$.MODULE$.totalcombines();
    }

    public static ParHashMap fromTrie(HashMap hashmap)
    {
        return ParHashMap$.MODULE$.fromTrie(hashmap);
    }

    public static CanCombineFrom canBuildFrom()
    {
        return ParHashMap$.MODULE$.canBuildFrom();
    }

    public String stringPrefix()
    {
        return ParMap.class.stringPrefix(this);
    }

    public scala.collection.parallel.immutable.ParMap toMap(scala.Predef..less.colon.less ev)
    {
        return ParMap.class.toMap(this, ev);
    }

    public scala.collection.parallel.immutable.ParMap updated(Object key, Object value)
    {
        return ParMap.class.updated(this, key, value);
    }

    public scala.collection.parallel.immutable.ParMap withDefault(Function1 d)
    {
        return ParMap.class.withDefault(this, d);
    }

    public scala.collection.parallel.immutable.ParMap withDefaultValue(Object d)
    {
        return ParMap.class.withDefaultValue(this, d);
    }

    public GenericCompanion companion()
    {
        return ParIterable.class.companion(this);
    }

    public scala.collection.parallel.immutable.ParIterable toIterable()
    {
        return ParIterable.class.toIterable(this);
    }

    public scala.collection.parallel.immutable.ParSeq toSeq()
    {
        return ParIterable.class.toSeq(this);
    }

    public Object _mthdefault(Object key)
    {
        return scala.collection.parallel.ParMapLike.class._mthdefault(this, key);
    }

    public Object apply(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.apply(this, key);
    }

    public Object getOrElse(Object key, Function0 default)
    {
        return scala.collection.parallel.ParMapLike.class.getOrElse(this, key, default);
    }

    public boolean contains(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.contains(this, key);
    }

    public boolean isDefinedAt(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.isDefinedAt(this, key);
    }

    public IterableSplitter keysIterator()
    {
        return scala.collection.parallel.ParMapLike.class.keysIterator(this);
    }

    public IterableSplitter valuesIterator()
    {
        return scala.collection.parallel.ParMapLike.class.valuesIterator(this);
    }

    public ParSet keySet()
    {
        return scala.collection.parallel.ParMapLike.class.keySet(this);
    }

    public ParIterable keys()
    {
        return scala.collection.parallel.ParMapLike.class.keys(this);
    }

    public ParIterable values()
    {
        return scala.collection.parallel.ParMapLike.class.values(this);
    }

    public ParMap filterKeys(Function1 p)
    {
        return scala.collection.parallel.ParMapLike.class.filterKeys(this, p);
    }

    public ParMap mapValues(Function1 f)
    {
        return scala.collection.parallel.ParMapLike.class.mapValues(this, f);
    }

    public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
    {
        return scala$collection$parallel$ParIterableLike$$_tasksupport;
    }

    public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
    {
        scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
    }

    private scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$lzycompute()
    {
        ParHashMap parhashmap = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        parhashmap;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParHashMap parhashmap = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        parhashmap;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf()
    {
        return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
    }

    public void initTaskSupport()
    {
        scala.collection.parallel.ParIterableLike.class.initTaskSupport(this);
    }

    public TaskSupport tasksupport()
    {
        return scala.collection.parallel.ParIterableLike.class.tasksupport(this);
    }

    public void tasksupport_$eq(TaskSupport ts)
    {
        scala.collection.parallel.ParIterableLike.class.tasksupport_$eq(this, ts);
    }

    public ParIterable repr()
    {
        return scala.collection.parallel.ParIterableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return scala.collection.parallel.ParIterableLike.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.parallel.ParIterableLike.class.hasDefiniteSize(this);
    }

    public boolean isEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.isEmpty(this);
    }

    public boolean nonEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.nonEmpty(this);
    }

    public Object head()
    {
        return scala.collection.parallel.ParIterableLike.class.head(this);
    }

    public Option headOption()
    {
        return scala.collection.parallel.ParIterableLike.class.headOption(this);
    }

    public ParIterable tail()
    {
        return scala.collection.parallel.ParIterableLike.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.parallel.ParIterableLike.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.parallel.ParIterableLike.class.lastOption(this);
    }

    public ParIterable init()
    {
        return scala.collection.parallel.ParIterableLike.class.init(this);
    }

    public Splitter iterator()
    {
        return scala.collection.parallel.ParIterableLike.class.iterator(this);
    }

    public ParIterable par()
    {
        return scala.collection.parallel.ParIterableLike.class.par(this);
    }

    public boolean isStrictSplitterCollection()
    {
        return scala.collection.parallel.ParIterableLike.class.isStrictSplitterCollection(this);
    }

    public scala.collection.parallel.ParIterableLike.TaskOps task2ops(scala.collection.parallel.ParIterableLike.StrictSplitterCheckTask tsk)
    {
        return scala.collection.parallel.ParIterableLike.class.task2ops(this, tsk);
    }

    public scala.collection.parallel.ParIterableLike.NonDivisible wrap(Function0 body)
    {
        return scala.collection.parallel.ParIterableLike.class.wrap(this, body);
    }

    public scala.collection.parallel.ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
    {
        return scala.collection.parallel.ParIterableLike.class.delegatedSignalling2ops(this, it);
    }

    public scala.collection.parallel.ParIterableLike.BuilderOps builder2ops(Builder cb)
    {
        return scala.collection.parallel.ParIterableLike.class.builder2ops(this, cb);
    }

    public CanBuildFrom bf2seq(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.bf2seq(this, bf);
    }

    public ParIterable sequentially(Function1 b)
    {
        return scala.collection.parallel.ParIterableLike.class.sequentially(this, b);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this);
    }

    public String toString()
    {
        return scala.collection.parallel.ParIterableLike.class.toString(this);
    }

    public boolean canEqual(Object other)
    {
        return scala.collection.parallel.ParIterableLike.class.canEqual(this, other);
    }

    public Object reduce(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduce(this, op);
    }

    public Option reduceOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceOption(this, op);
    }

    public Object fold(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.fold(this, z, op);
    }

    public Object aggregate(Object z, Function2 seqop, Function2 combop)
    {
        return scala.collection.parallel.ParIterableLike.class.aggregate(this, z, seqop, combop);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldLeft(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRight(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRightOption(this, op);
    }

    public void foreach(Function1 f)
    {
        scala.collection.parallel.ParIterableLike.class.foreach(this, f);
    }

    public int count(Function1 p)
    {
        return scala.collection.parallel.ParIterableLike.class.count(this, p);
    }

    public Object sum(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.product(this, num);
    }

    public Object min(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.min(this, ord);
    }

    public Object max(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.max(this, ord);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.minBy(this, f, cmp);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.map(this, f, bf);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.collect(this, pf, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.flatMap(this, f, bf);
    }

    public boolean forall(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.forall(this, pred);
    }

    public boolean exists(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.exists(this, pred);
    }

    public Option find(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.find(this, pred);
    }

    public CombinerFactory combinerFactory()
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this);
    }

    public CombinerFactory combinerFactory(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this, cbf);
    }

    public ParIterable filter(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filter(this, pred);
    }

    public ParIterable filterNot(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filterNot(this, pred);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.$plus$plus(this, that, bf);
    }

    public Tuple2 partition(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.partition(this, pred);
    }

    public scala.collection.parallel.immutable.ParMap groupBy(Function1 f)
    {
        return scala.collection.parallel.ParIterableLike.class.groupBy(this, f);
    }

    public ParIterable take(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.take(this, n);
    }

    public ParIterable drop(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.drop(this, n);
    }

    public ParIterable slice(int unc_from, int unc_until)
    {
        return scala.collection.parallel.ParIterableLike.class.slice(this, unc_from, unc_until);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.splitAt(this, n);
    }

    public Object scan(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scan(this, z, op, bf);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanRight(this, z, op, bf);
    }

    public ParIterable takeWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.takeWhile(this, pred);
    }

    public Tuple2 span(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.span(this, pred);
    }

    public ParIterable dropWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.dropWhile(this, pred);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start, len);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.parallel.ParIterableLike.class.sameElements(this, that);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zip(this, that, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipWithIndex(this, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object toParCollection(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.toParCollection(this, cbf);
    }

    public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toParMap(this, cbf, ev);
    }

    public ParIterableView view()
    {
        return scala.collection.parallel.ParIterableLike.class.view(this);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.parallel.ParIterableLike.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return scala.collection.parallel.ParIterableLike.class.toList(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.parallel.ParIterableLike.class.toIndexedSeq(this);
    }

    public Stream toStream()
    {
        return scala.collection.parallel.ParIterableLike.class.toStream(this);
    }

    public Iterator toIterator()
    {
        return scala.collection.parallel.ParIterableLike.class.toIterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.toBuffer(this);
    }

    public GenTraversable toTraversable()
    {
        return scala.collection.parallel.ParIterableLike.class.toTraversable(this);
    }

    public scala.collection.parallel.immutable.ParSet toSet()
    {
        return scala.collection.parallel.ParIterableLike.class.toSet(this);
    }

    public Vector toVector()
    {
        return scala.collection.parallel.ParIterableLike.class.toVector(this);
    }

    public Object to(CanBuildFrom cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.to(this, cbf);
    }

    public int scanBlockSize()
    {
        return scala.collection.parallel.ParIterableLike.class.scanBlockSize(this);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$colon$bslash(this, z, op);
    }

    public String debugInformation()
    {
        return scala.collection.parallel.ParIterableLike.class.debugInformation(this);
    }

    public Seq brokenInvariants()
    {
        return scala.collection.parallel.ParIterableLike.class.brokenInvariants(this);
    }

    public ArrayBuffer debugBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.debugBuffer(this);
    }

    public void debugclear()
    {
        scala.collection.parallel.ParIterableLike.class.debugclear(this);
    }

    public ArrayBuffer debuglog(String s)
    {
        return scala.collection.parallel.ParIterableLike.class.debuglog(this, s);
    }

    public void printDebugBuffer()
    {
        scala.collection.parallel.ParIterableLike.class.printDebugBuffer(this);
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public Combiner genericMapCombiner()
    {
        return scala.collection.generic.GenericParMapTemplate.class.genericMapCombiner(this);
    }

    public Builder newBuilder()
    {
        return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
    }

    public Combiner genericBuilder()
    {
        return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
    }

    public Combiner genericCombiner()
    {
        return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
    }

    public Tuple2 unzip(Function1 asPair)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
    }

    public Tuple3 unzip3(Function1 asTriple)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
    }

    public GenTraversable flatten(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
    }

    public GenTraversable transpose(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
    }

    public int hashCode()
    {
        return scala.collection.GenMapLike.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenMapLike.class.equals(this, that);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
    }

    public GenericParMapCompanion mapCompanion()
    {
        return ParHashMap$.MODULE$;
    }

    public ParHashMap empty()
    {
        return new ParHashMap();
    }

    public HashMapCombiner newCombiner()
    {
        return HashMapCombiner$.MODULE$.apply();
    }

    public IterableSplitter splitter()
    {
        return new ParHashMapIterator(trie.iterator(), trie.size());
    }

    public HashMap seq()
    {
        return trie;
    }

    public ParHashMap $minus(Object k)
    {
        return new ParHashMap(trie.$minus(k));
    }

    public ParHashMap $plus(Tuple2 kv)
    {
        return new ParHashMap(trie.$plus(kv));
    }

    public Option get(Object k)
    {
        return trie.get(k);
    }

    public int size()
    {
        return trie.size();
    }

    public Combiner reuse(Option oldc, Combiner newc)
    {
        Combiner combiner;
        if(oldc instanceof Some)
        {
            Some some = (Some)oldc;
            combiner = (Combiner)some.x();
            break MISSING_BLOCK_LABEL_49;
        }
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_39;
        JVM INSTR pop ;
        if(oldc != null)
            break MISSING_BLOCK_LABEL_52;
        break MISSING_BLOCK_LABEL_46;
        oldc;
        equals();
        JVM INSTR ifeq 52;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_46;
_L2:
        break MISSING_BLOCK_LABEL_52;
        combiner = newc;
        return combiner;
        throw new MatchError(oldc);
    }

    public void printDebugInfo()
    {
        Predef$.MODULE$.println("Parallel hash trie");
        Predef$.MODULE$.println((new StringBuilder()).append("Top level inner trie type: ").append(trie.getClass()).toString());
        HashMap hashmap = trie;
        if(hashmap instanceof scala.collection.immutable.HashMap.HashMap1)
        {
            scala.collection.immutable.HashMap.HashMap1 hashmap1 = (scala.collection.immutable.HashMap.HashMap1)hashmap;
            Predef$.MODULE$.println("single node type");
            Predef$.MODULE$.println((new StringBuilder()).append("key stored: ").append(hashmap1.getKey()).toString());
            Predef$.MODULE$.println((new StringBuilder()).append("hash of key: ").append(BoxesRunTime.boxToInteger(hashmap1.getHash())).toString());
            Predef$.MODULE$.println((new StringBuilder()).append("computed hash of ").append(hashmap1.getKey()).append(": ").append(BoxesRunTime.boxToInteger(hashmap1.computeHashFor(hashmap1.getKey()))).toString());
            Predef$.MODULE$.println((new StringBuilder()).append("trie.get(key): ").append(hashmap1.get(hashmap1.getKey())).toString());
        } else
        {
            Predef$.MODULE$.println("other kind of node");
        }
    }

    public volatile Builder genericBuilder()
    {
        return genericBuilder();
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Object dropWhile(Function1 pred)
    {
        return dropWhile(pred);
    }

    public volatile Object takeWhile(Function1 pred)
    {
        return takeWhile(pred);
    }

    public volatile Object slice(int unc_from, int unc_until)
    {
        return slice(unc_from, unc_until);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Object filterNot(Function1 pred)
    {
        return filterNot(pred);
    }

    public volatile Object filter(Function1 pred)
    {
        return filter(pred);
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile Object init()
    {
        return init();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object repr()
    {
        return repr();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Iterator valuesIterator()
    {
        return valuesIterator();
    }

    public volatile Iterator keysIterator()
    {
        return keysIterator();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile ParSeq toSeq()
    {
        return toSeq();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile ParIterable toIterable()
    {
        return toIterable();
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile ParMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile ParMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile scala.collection.parallel.immutable.ParMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Combiner newCombiner()
    {
        return newCombiner();
    }

    public volatile ParMap empty()
    {
        return empty();
    }

    public volatile scala.collection.parallel.immutable.ParMap empty()
    {
        return empty();
    }

    public ParHashMap(HashMap trie)
    {
        this.trie = trie;
        super();
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.GenMapLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.generic.GenericParTemplate.class.$init$(this);
        scala.collection.generic.GenericParMapTemplate.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        scala.collection.parallel.ParIterableLike.class.$init$(this);
        scala.collection.parallel.ParIterable.class.$init$(this);
        scala.collection.parallel.ParMapLike.class.$init$(this);
        scala.collection.parallel.ParMap.class.$init$(this);
        ParIterable.class.$init$(this);
        ParMap.class.$init$(this);
    }

    public ParHashMap()
    {
        this(HashMap$.MODULE$.empty());
    }

    public static final long serialVersionUID = 1L;
    private final HashMap trie;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;
}
