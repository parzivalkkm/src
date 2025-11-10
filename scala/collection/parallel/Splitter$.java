// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Splitter.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.Nothing$;

// Referenced classes of package scala.collection.parallel:
//            Splitter

public final class Splitter$
{

    public Splitter empty()
    {
        return new Splitter() {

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

            public Iterator take(int n)
            {
                return scala.collection.Iterator.class.take(this, n);
            }

            public Iterator drop(int n)
            {
                return scala.collection.Iterator.class.drop(this, n);
            }

            public Iterator slice(int from, int until)
            {
                return scala.collection.Iterator.class.slice(this, from, until);
            }

            public Iterator map(Function1 f)
            {
                return scala.collection.Iterator.class.map(this, f);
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

            public void copyToArray(Object xs, int start, int len)
            {
                scala.collection.Iterator.class.copyToArray(this, xs, start, len);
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

            public String toString()
            {
                return scala.collection.Iterator.class.toString(this);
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

            public boolean hasNext()
            {
                return false;
            }

            public Nothing$ next()
            {
                return (Nothing$)Iterator$.MODULE$.empty().next();
            }

            public Seq split()
            {
                return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Splitter[] {
                    this
                })));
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

            public volatile Object next()
            {
                throw next();
            }

            public 
            {
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
            }
        }
;
    }

    private Splitter$()
    {
    }

    public static final Splitter$ MODULE$ = this;

    static 
    {
        new Splitter$();
    }
}
