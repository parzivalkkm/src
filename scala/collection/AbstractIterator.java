// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterator.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection:
//            Iterator, TraversableOnce, GenTraversableOnce, BufferedIterator, 
//            Traversable, Iterable, Seq, GenMap, 
//            GenSet, GenSeq, GenIterable, GenTraversable

public abstract class AbstractIterator
    implements Iterator
{

    public Iterator seq()
    {
        return Iterator.class.seq(this);
    }

    public boolean isEmpty()
    {
        return Iterator.class.isEmpty(this);
    }

    public boolean isTraversableAgain()
    {
        return Iterator.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return Iterator.class.hasDefiniteSize(this);
    }

    public Iterator take(int n)
    {
        return Iterator.class.take(this, n);
    }

    public Iterator drop(int n)
    {
        return Iterator.class.drop(this, n);
    }

    public Iterator slice(int from, int until)
    {
        return Iterator.class.slice(this, from, until);
    }

    public Iterator map(Function1 f)
    {
        return Iterator.class.map(this, f);
    }

    public Iterator $plus$plus(Function0 that)
    {
        return Iterator.class.$plus$plus(this, that);
    }

    public Iterator flatMap(Function1 f)
    {
        return Iterator.class.flatMap(this, f);
    }

    public Iterator filter(Function1 p)
    {
        return Iterator.class.filter(this, p);
    }

    public boolean corresponds(GenTraversableOnce that, Function2 p)
    {
        return Iterator.class.corresponds(this, that, p);
    }

    public Iterator withFilter(Function1 p)
    {
        return Iterator.class.withFilter(this, p);
    }

    public Iterator filterNot(Function1 p)
    {
        return Iterator.class.filterNot(this, p);
    }

    public Iterator collect(PartialFunction pf)
    {
        return Iterator.class.collect(this, pf);
    }

    public Iterator scanLeft(Object z, Function2 op)
    {
        return Iterator.class.scanLeft(this, z, op);
    }

    public Iterator scanRight(Object z, Function2 op)
    {
        return Iterator.class.scanRight(this, z, op);
    }

    public Iterator takeWhile(Function1 p)
    {
        return Iterator.class.takeWhile(this, p);
    }

    public Tuple2 partition(Function1 p)
    {
        return Iterator.class.partition(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return Iterator.class.span(this, p);
    }

    public Iterator dropWhile(Function1 p)
    {
        return Iterator.class.dropWhile(this, p);
    }

    public Iterator zip(Iterator that)
    {
        return Iterator.class.zip(this, that);
    }

    public Iterator padTo(int len, Object elem)
    {
        return Iterator.class.padTo(this, len, elem);
    }

    public Iterator zipWithIndex()
    {
        return Iterator.class.zipWithIndex(this);
    }

    public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
    {
        return Iterator.class.zipAll(this, that, thisElem, thatElem);
    }

    public void foreach(Function1 f)
    {
        Iterator.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return Iterator.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return Iterator.class.exists(this, p);
    }

    public boolean contains(Object elem)
    {
        return Iterator.class.contains(this, elem);
    }

    public Option find(Function1 p)
    {
        return Iterator.class.find(this, p);
    }

    public int indexWhere(Function1 p)
    {
        return Iterator.class.indexWhere(this, p);
    }

    public int indexOf(Object elem)
    {
        return Iterator.class.indexOf(this, elem);
    }

    public BufferedIterator buffered()
    {
        return Iterator.class.buffered(this);
    }

    public Iterator.GroupedIterator grouped(int size)
    {
        return Iterator.class.grouped(this, size);
    }

    public Iterator.GroupedIterator sliding(int size, int step)
    {
        return Iterator.class.sliding(this, size, step);
    }

    public int length()
    {
        return Iterator.class.length(this);
    }

    public Tuple2 duplicate()
    {
        return Iterator.class.duplicate(this);
    }

    public Iterator patch(int from, Iterator patchElems, int replaced)
    {
        return Iterator.class.patch(this, from, patchElems, replaced);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        Iterator.class.copyToArray(this, xs, start, len);
    }

    public boolean sameElements(Iterator that)
    {
        return Iterator.class.sameElements(this, that);
    }

    public Traversable toTraversable()
    {
        return Iterator.class.toTraversable(this);
    }

    public Iterator toIterator()
    {
        return Iterator.class.toIterator(this);
    }

    public Stream toStream()
    {
        return Iterator.class.toStream(this);
    }

    public String toString()
    {
        return Iterator.class.toString(this);
    }

    public int sliding$default$2()
    {
        return Iterator.class.sliding$default$2(this);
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

    public Object foldRight(Object z, Function2 op)
    {
        return TraversableOnce.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return TraversableOnce.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return TraversableOnce.class.reduceRight(this, op);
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

    public Iterable toIterable()
    {
        return TraversableOnce.class.toIterable(this);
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

    public Object to(CanBuildFrom cbf)
    {
        return TraversableOnce.class.to(this, cbf);
    }

    public Map toMap(scala.Predef..less.colon.less ev)
    {
        return TraversableOnce.class.toMap(this, ev);
    }

    public String mkString(String start, String sep, String end)
    {
        return TraversableOnce.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return TraversableOnce.class.mkString(this, sep);
    }

    public String mkString()
    {
        return TraversableOnce.class.mkString(this);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        return TraversableOnce.class.addString(this, b, start, sep, end);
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

    public AbstractIterator()
    {
        GenTraversableOnce.class.$init$(this);
        TraversableOnce.class.$init$(this);
        Iterator.class.$init$(this);
    }
}
