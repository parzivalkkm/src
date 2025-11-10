// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkupParser.scala

package scala.xml.parsing;

import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.io.Source;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;
import scala.xml.*;
import scala.xml.dtd.DTD;
import scala.xml.dtd.ExternalID;

// Referenced classes of package scala.xml.parsing:
//            MarkupParserCommon, MarkupHandler

public interface MarkupParser
    extends MarkupParserCommon
{
    public class WithLookAhead extends Source
    {

        public Queue scala$xml$parsing$MarkupParser$WithLookAhead$$queue()
        {
            return scala$xml$parsing$MarkupParser$WithLookAhead$$queue;
        }

        public BufferedIterator lookahead()
        {
            Iterator iter = scala$xml$parsing$MarkupParser$WithLookAhead$$queue().iterator().$plus$plus(new Serializable() {

                public final .anon._cls3 apply()
                {
                    return new Iterator() {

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
                            return $outer.outer.underlying.hasNext();
                        }

                        public char next()
                        {
                            char x = $outer.outer.underlying.next();
                            $outer.outer.queue().$plus$eq(BoxesRunTime.boxToCharacter(x));
                            return x;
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
                            return BoxesRunTime.boxToCharacter(next());
                        }

                        private final .anonfun._cls3 $outer;

                        public 
                        {
                            if(.anonfun._cls3.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun._cls3.this;
                                super();
                                scala.collection.GenTraversableOnce.class.$init$(this);
                                scala.collection.TraversableOnce.class.$init$(this);
                                scala.collection.Iterator.class.$init$(this);
                                return;
                            }
                        }
                    }
;
                }

                public WithLookAhead scala$xml$parsing$MarkupParser$WithLookAhead$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                public final WithLookAhead $outer;

                public 
                {
                    if(WithLookAhead.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithLookAhead.this;
                        super();
                        return;
                    }
                }
            }
);
            return iter.buffered();
        }

        public Iterator iter()
        {
            return iter;
        }

        public MarkupHandler scala$xml$parsing$MarkupParser$WithLookAhead$$$outer()
        {
            return $outer;
        }

        public final Source scala$xml$parsing$MarkupParser$WithLookAhead$$underlying;
        private final Queue scala$xml$parsing$MarkupParser$WithLookAhead$$queue;
        private final Iterator iter;
        public final MarkupHandler $outer;

        public WithLookAhead(MarkupHandler $outer, Source underlying)
        {
            scala$xml$parsing$MarkupParser$WithLookAhead$$underlying = underlying;
            if($outer == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = $outer;
                super();
                scala$xml$parsing$MarkupParser$WithLookAhead$$queue = (Queue)Queue$.MODULE$.apply(Nil$.MODULE$);
                iter = new Iterator() {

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
                        return $outer.underlying.hasNext() || !$outer.queue().isEmpty();
                    }

                    public char next()
                    {
                        return $outer.queue().isEmpty() ? $outer.underlying.next() : BoxesRunTime.unboxToChar($outer.queue().dequeue());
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
                        return BoxesRunTime.boxToCharacter(next());
                    }

                    private final WithLookAhead $outer;

                public 
                {
                    if(WithLookAhead.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithLookAhead.this;
                        super();
                        scala.collection.GenTraversableOnce.class.$init$(this);
                        scala.collection.TraversableOnce.class.$init$(this);
                        scala.collection.Iterator.class.$init$(this);
                        return;
                    }
                }
                }
;
                return;
            }
        }
    }


    public abstract void scala$xml$parsing$MarkupParser$_setter_$scala$xml$parsing$MarkupParser$$handle_$eq(MarkupHandler markuphandler);

    public abstract void scala$xml$parsing$MarkupParser$_setter_$cbuf_$eq(StringBuilder stringbuilder);

    public abstract Nothing$ truncatedError(String s);

    public abstract Nothing$ errorNoEnd(String s);

    public abstract void xHandleError(char c, String s);

    public abstract Source input();

    public abstract boolean preserveWS();

    public abstract Source externalSource(String s);

    public abstract Source curInput();

    public abstract void curInput_$eq(Source source);

    public abstract BufferedIterator lookahead();

    public abstract MarkupHandler scala$xml$parsing$MarkupParser$$handle();

    public abstract List inpStack();

    public abstract void inpStack_$eq(List list);

    public abstract int pos();

    public abstract void pos_$eq(int i);

    public abstract int extIndex();

    public abstract void extIndex_$eq(int i);

    public abstract int tmppos();

    public abstract void tmppos_$eq(int i);

    public abstract boolean nextChNeeded();

    public abstract void nextChNeeded_$eq(boolean flag);

    public abstract boolean reachedEof();

    public abstract void reachedEof_$eq(boolean flag);

    public abstract char lastChRead();

    public abstract void lastChRead_$eq(char c);

    public abstract char ch();

    public abstract StringBuilder cbuf();

    public abstract DTD dtd();

    public abstract void dtd_$eq(DTD dtd1);

    public abstract Document doc();

    public abstract void doc_$eq(Document document1);

    public abstract boolean eof();

    public abstract MetaData xmlProcInstr();

    public abstract Tuple3 prolog();

    public abstract Tuple2 textDecl();

    public abstract Document document();

    public abstract StringBuilder putChar(char c);

    public abstract MarkupHandler initialize();

    public abstract char ch_returning_nextch();

    public abstract Tuple2 mkAttributes(String s, NamespaceBinding namespacebinding);

    public abstract NodeSeq mkProcInstr(int i, String s, String s1);

    public abstract void nextch();

    public abstract Tuple2 xAttributes(NamespaceBinding namespacebinding);

    public abstract String xEntityValue();

    public abstract NodeSeq xCharData();

    public abstract NodeSeq xComment();

    public abstract void appendText(int i, NodeBuffer nodebuffer, String s);

    public abstract void content1(NamespaceBinding namespacebinding, NodeBuffer nodebuffer);

    public abstract NodeSeq content(NamespaceBinding namespacebinding);

    public abstract ExternalID externalID();

    public abstract void parseDTD();

    public abstract NodeSeq element(NamespaceBinding namespacebinding);

    public abstract NodeSeq element1(NamespaceBinding namespacebinding);

    public abstract String systemLiteral();

    public abstract String pubidLiteral();

    public abstract void extSubset();

    public abstract Object markupDecl1();

    public abstract void markupDecl();

    public abstract void intSubset();

    public abstract void elementDecl();

    public abstract void attrDecl();

    public abstract void entityDecl();

    public abstract void notationDecl();

    public abstract void reportSyntaxError(int i, String s);

    public abstract void reportSyntaxError(String s);

    public abstract void reportValidationError(int i, String s);

    public abstract void push(String s);

    public abstract void pushExternal(String s);

    public abstract void pop();

    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anon$1

/* anonymous class */
    public class .anon._cls1 extends NodeSeq
    {

        public List theSeq()
        {
            return theSeq;
        }

        public volatile Seq theSeq()
        {
            return theSeq();
        }

        private final List theSeq;

            public 
            {
                theSeq = ((NodeBuffer)ts$1.elem).toList();
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anon$4

/* anonymous class */
    public class .anon._cls4 extends DTD
    {

            public 
            {
                externalID_$eq((ExternalID)extID$1.elem);
                decls_$eq(((MarkupParser)$outer).scala$xml$parsing$MarkupParser$$handle().decls().reverse());
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

        public final char apply()
        {
            return ((MarkupParser)$outer).ch();
        }

        public char apply$mcC$sp()
        {
            return ((MarkupParser)$outer).ch();
        }

        public final volatile Object apply()
        {
            return BoxesRunTime.boxToCharacter(apply());
        }

        public static final long serialVersionUID = 0L;
        public final MarkupHandler $outer;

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


    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anonfun$2

/* anonymous class */
    public class .anonfun._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            ((MarkupParser)$outer).nextch();
        }

        public void apply$mcV$sp()
        {
            ((MarkupParser)$outer).nextch();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final MarkupHandler $outer;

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


    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anonfun$document$1

/* anonymous class */
    public class .anonfun.document._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Node c)
        {
label0:
            {
                if(!(c instanceof ProcInstr) && !(c instanceof Comment))
                    if(c instanceof EntityRef)
                        ((MarkupParser)$outer).reportSyntaxError("no entity references allowed here");
                    else
                    if(c instanceof SpecialNode)
                    {
                        SpecialNode specialnode = (SpecialNode)c;
                        if(specialnode.toString().trim().length() > 0)
                            elemCount$1.elem = elemCount$1.elem + 2;
                    } else
                    {
                        if(c == null)
                            break label0;
                        elemCount$1.elem = elemCount$1.elem + 1;
                        theNode$1.elem = c;
                    }
                return;
            }
            throw new MatchError(c);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Node)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MarkupHandler $outer;
        private final IntRef elemCount$1;
        private final ObjectRef theNode$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.elemCount$1 = elemCount$1;
                    this.theNode$1 = theNode$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParser$$anonfun$xCharData$2

/* anonymous class */
    public class .anonfun.xCharData._cls2 extends AbstractFunction2
        implements Serializable
    {

        public final NodeSeq apply(int pos, String s)
        {
            return class.mkResult._mth1($outer, pos, s);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply(BoxesRunTime.unboxToInt(v1), (String)v2);
        }

        public static final long serialVersionUID = 0L;
        private final MarkupHandler $outer;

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

        private class class
        {

            public static Nothing$ truncatedError(MarkupHandler $this, String msg)
            {
                throw new FatalError(msg);
            }

            public static Nothing$ errorNoEnd(MarkupHandler $this, String tag)
            {
                throw new FatalError((new StringBuilder()).append("expected closing tag of ").append(tag).toString());
            }

            public static void xHandleError(MarkupHandler $this, char that, String msg)
            {
                ((MarkupParser)$this).reportSyntaxError(msg);
            }

            public static BufferedIterator lookahead(MarkupHandler $this)
            {
                Source source = ((MarkupParser)$this).curInput();
                BufferedIterator bufferediterator;
                if(source instanceof WithLookAhead)
                {
                    WithLookAhead withlookahead = (WithLookAhead)source;
                    bufferediterator = withlookahead.lookahead();
                } else
                {
                    WithLookAhead newInput = new WithLookAhead($this, ((MarkupParser)$this).curInput());
                    ((MarkupParser)$this).curInput_$eq(newInput);
                    bufferediterator = newInput.lookahead();
                }
                return bufferediterator;
            }

            public static char ch(MarkupHandler $this)
            {
                if(((MarkupParser)$this).nextChNeeded())
                {
                    if(((MarkupParser)$this).curInput().hasNext())
                    {
                        ((MarkupParser)$this).lastChRead_$eq(((MarkupParser)$this).curInput().next());
                        ((MarkupParser)$this).pos_$eq(((MarkupParser)$this).curInput().pos());
                    } else
                    {
                        int ilen = ((MarkupParser)$this).inpStack().length();
                        if(ilen != ((MarkupParser)$this).extIndex() && ilen > 0)
                        {
                            ((MarkupParser)$this).pop();
                        } else
                        {
                            ((MarkupParser)$this).reachedEof_$eq(true);
                            ((MarkupParser)$this).lastChRead_$eq((char)0);
                        }
                    }
                    ((MarkupParser)$this).nextChNeeded_$eq(false);
                }
                return ((MarkupParser)$this).lastChRead();
            }

            public static boolean eof(MarkupHandler $this)
            {
                ((MarkupParser)$this).ch();
                return ((MarkupParser)$this).reachedEof();
            }

            public static MetaData xmlProcInstr(MarkupHandler $this)
            {
                NamespaceBinding scp;
                MetaData md;
                Tuple2 tuple2_1;
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("xml"));
                ((MarkupParserCommon)$this).xSpace();
                tuple2_1 = ((MarkupParser)$this).xAttributes(TopScope$.MODULE$);
                if(tuple2_1 == null)
                    break MISSING_BLOCK_LABEL_140;
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                md = (MetaData)tuple2._1();
                scp = (NamespaceBinding)tuple2._2();
                scp;
                TopScope$ topscope$;
                topscope$ = TopScope$.MODULE$;
                if(scp != null)
                    break MISSING_BLOCK_LABEL_97;
                JVM INSTR pop ;
                if(topscope$ == null)
                    break MISSING_BLOCK_LABEL_115;
                break MISSING_BLOCK_LABEL_104;
                topscope$;
                equals();
                JVM INSTR ifne 115;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_104;
_L2:
                break MISSING_BLOCK_LABEL_115;
                ((MarkupParser)$this).reportSyntaxError("no xmlns definitions here, please.");
                ((MarkupParserCommon)$this).xToken('?');
                ((MarkupParserCommon)$this).xToken('>');
                return md;
                throw new MatchError(tuple2_1);
            }

            private static Tuple3 prologOrTextDecl(MarkupHandler $this, boolean isProlog)
            {
                Option option;
                MetaData m;
                int n;
                Option info_ver;
                Option info_enc;
                Option info_stdl;
                info_ver = None$.MODULE$;
                info_enc = None$.MODULE$;
                info_stdl = None$.MODULE$;
                m = ((MarkupParser)$this).xmlProcInstr();
                n = 0;
                if(isProlog)
                    ((MarkupParserCommon)$this).xSpaceOpt();
                Seq seq = m.apply("version");
                if(seq == null)
                    break MISSING_BLOCK_LABEL_128;
                option = Text$.MODULE$.unapply(seq);
                if(option.isEmpty())
                    break MISSING_BLOCK_LABEL_117;
                "1.0";
                Object obj;
                obj = option.get();
                if("1.0" != null)
                    break MISSING_BLOCK_LABEL_90;
                JVM INSTR pop ;
                if(obj != null)
                    break MISSING_BLOCK_LABEL_117;
                break MISSING_BLOCK_LABEL_98;
                obj;
                equals();
                JVM INSTR ifeq 117;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_98;
_L2:
                break MISSING_BLOCK_LABEL_117;
                info_ver = new Some("1.0");
                n = 0 + 1;
                break MISSING_BLOCK_LABEL_128;
                ((MarkupParser)$this).reportSyntaxError("cannot deal with versions != 1.0");
                Option option2;
                Seq seq2;
                Seq seq1 = m.apply("encoding");
                if(seq1 != null)
                {
                    Option option1 = Text$.MODULE$.unapply(seq1);
                    if(option1.isEmpty())
                        throw new MatchError(seq1);
                    if(((TokenTests)$this).isValidIANAEncoding(Predef$.MODULE$.wrapString((String)option1.get())))
                    {
                        info_enc = new Some(option1.get());
                        n++;
                    } else
                    {
                        ((MarkupParser)$this).reportSyntaxError((new StringBuilder()).append("\"").append(option1.get()).append("\" is not a valid encoding").toString());
                    }
                }
                if(!isProlog)
                    break MISSING_BLOCK_LABEL_428;
                seq2 = m.apply("standalone");
                if(seq2 == null)
                    break MISSING_BLOCK_LABEL_428;
                option2 = Text$.MODULE$.unapply(seq2);
                if(option2.isEmpty())
                    break MISSING_BLOCK_LABEL_345;
                "yes";
                Object obj1;
                obj1 = option2.get();
                if("yes" != null)
                    break MISSING_BLOCK_LABEL_315;
                JVM INSTR pop ;
                if(obj1 != null)
                    break MISSING_BLOCK_LABEL_345;
                break MISSING_BLOCK_LABEL_323;
                obj1;
                equals();
                JVM INSTR ifeq 345;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_323;
_L4:
                break MISSING_BLOCK_LABEL_345;
                info_stdl = new Some(BoxesRunTime.boxToBoolean(true));
                n++;
                break MISSING_BLOCK_LABEL_428;
                Option option3;
                option3 = Text$.MODULE$.unapply(seq2);
                if(option3.isEmpty())
                    break MISSING_BLOCK_LABEL_416;
                "no";
                Object obj2;
                obj2 = option3.get();
                if("no" != null)
                    break MISSING_BLOCK_LABEL_386;
                JVM INSTR pop ;
                if(obj2 != null)
                    break MISSING_BLOCK_LABEL_416;
                break MISSING_BLOCK_LABEL_394;
                obj2;
                equals();
                JVM INSTR ifeq 416;
                   goto _L5 _L6
_L5:
                break MISSING_BLOCK_LABEL_394;
_L6:
                break MISSING_BLOCK_LABEL_416;
                info_stdl = new Some(BoxesRunTime.boxToBoolean(false));
                n++;
                break MISSING_BLOCK_LABEL_428;
                ((MarkupParser)$this).reportSyntaxError("either 'yes' or 'no' expected");
                if(m.length() - n != 0)
                {
                    String s = isProlog ? "SDDecl? " : "";
                    Predef$ predef$ = Predef$.MODULE$;
                    ((MarkupParser)$this).reportSyntaxError((new StringOps("VersionInfo EncodingDecl? %sor '?>' expected!")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        s
                    })))));
                }
                return new Tuple3(info_ver, info_enc, info_stdl);
            }

            public static Tuple3 prolog(MarkupHandler $this)
            {
                return prologOrTextDecl((MarkupHandler)(MarkupParser)$this, true);
            }

            public static Tuple2 textDecl(MarkupHandler $this)
            {
                Tuple3 tuple3 = prologOrTextDecl((MarkupHandler)(MarkupParser)$this, false);
                if(tuple3 != null)
                    return new Tuple2(tuple3._1(), tuple3._2());
                else
                    throw new MatchError(tuple3);
            }

            public static Document document(MarkupHandler $this)
            {
                ((MarkupParser)$this).doc_$eq(new Document());
                ((MarkupParser)$this).dtd_$eq(null);
                new Tuple3(None$.MODULE$, None$.MODULE$, None$.MODULE$);
                if('<' != ((MarkupParser)$this).ch())
                {
                    ((MarkupParser)$this).reportSyntaxError("< expected");
                    return null;
                }
                ((MarkupParser)$this).nextch();
                NodeSeq children;
                if('?' == ((MarkupParser)$this).ch())
                {
                    ((MarkupParser)$this).nextch();
                    Tuple3 info_prolog = ((MarkupParser)$this).prolog();
                    ((MarkupParser)$this).doc().version_$eq((Option)info_prolog._1());
                    ((MarkupParser)$this).doc().encoding_$eq((Option)info_prolog._2());
                    ((MarkupParser)$this).doc().standAlone_$eq((Option)info_prolog._3());
                    children = ((MarkupParser)$this).content(TopScope$.MODULE$);
                } else
                {
                    NodeBuffer ts = new NodeBuffer();
                    ((MarkupParser)$this).content1(TopScope$.MODULE$, ts);
                    ts.$amp$plus(((MarkupParser)$this).content(TopScope$.MODULE$));
                    children = NodeSeq$.MODULE$.fromSeq(ts);
                }
                IntRef elemCount = new IntRef(0);
                ObjectRef theNode = new ObjectRef(null);
                children.foreach(new Serializable($this, elemCount, theNode)     public class .anonfun.document._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Node c)
        {
label0:
            {
                if(!(c instanceof ProcInstr) && !(c instanceof Comment))
                    if(c instanceof EntityRef)
                        ((MarkupParser)$outer).reportSyntaxError("no entity references allowed here");
                    else
                    if(c instanceof SpecialNode)
                    {
                        SpecialNode specialnode = (SpecialNode)c;
                        if(specialnode.toString().trim().length() > 0)
                            elemCount$1.elem = elemCount$1.elem + 2;
                    } else
                    {
                        if(c == null)
                            break label0;
                        elemCount$1.elem = elemCount$1.elem + 1;
                        theNode$1.elem = c;
                    }
                return;
            }
            throw new MatchError(c);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Node)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MarkupHandler $outer;
        private final IntRef elemCount$1;
        private final ObjectRef theNode$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.elemCount$1 = elemCount$1;
                    this.theNode$1 = theNode$1;
                    super();
                    return;
                }
            }
    }
);
                if(1 != elemCount.elem)
                {
                    ((MarkupParser)$this).reportSyntaxError("document must contain exactly one element");
                    Console$.MODULE$.println(children.toList());
                }
                ((MarkupParser)$this).doc().children_$eq(children);
                ((MarkupParser)$this).doc().docElem_$eq((Node)theNode.elem);
                return ((MarkupParser)$this).doc();
            }

            public static StringBuilder putChar(MarkupHandler $this, char c)
            {
                return ((MarkupParser)$this).cbuf().append(c);
            }

            public static MarkupHandler initialize(MarkupHandler $this)
            {
                ((MarkupParser)$this).nextch();
                return $this;
            }

            public static char ch_returning_nextch(MarkupHandler $this)
            {
                char res = ((MarkupParser)$this).ch();
                ((MarkupParser)$this).nextch();
                return res;
            }

            public static Tuple2 mkAttributes(MarkupHandler $this, String name, NamespaceBinding pscope)
            {
                return ((TokenTests)$this).isNameStart(((MarkupParser)$this).ch()) ? ((MarkupParser)$this).xAttributes(pscope) : new Tuple2(Null$.MODULE$, pscope);
            }

            public static NodeSeq mkProcInstr(MarkupHandler $this, int position, String name, String text)
            {
                return ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().procInstr(position, name, text);
            }

            public static void nextch(MarkupHandler $this)
            {
                ((MarkupParser)$this).ch();
                ((MarkupParser)$this).nextChNeeded_$eq(true);
            }

            public static Tuple2 xAttributes(MarkupHandler $this, NamespaceBinding pscope)
            {
                MetaData aMap;
                NamespaceBinding scope;
                scope = pscope;
                aMap = Null$.MODULE$;
_L6:
                boolean flag;
                Some some;
                String qname;
                String value;
                if(!((TokenTests)$this).isNameStart(((MarkupParser)$this).ch()))
                    break; /* Loop/switch isn't completed */
                ((MarkupParser)$this).pos();
                qname = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xEQ();
                value = ((MarkupParserCommon)$this).xAttributeValue();
                flag = false;
                some = null;
                Option option = Utility$.MODULE$.prefix(qname);
                if(!(option instanceof Some))
                    break MISSING_BLOCK_LABEL_161;
                flag = true;
                some = (Some)option;
                "xmlns";
                Object obj;
                obj = some.x();
                if("xmlns" != null)
                    break MISSING_BLOCK_LABEL_122;
                JVM INSTR pop ;
                if(obj != null)
                    break MISSING_BLOCK_LABEL_161;
                break MISSING_BLOCK_LABEL_129;
                obj;
                equals();
                JVM INSTR ifeq 161;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_129;
_L2:
                break MISSING_BLOCK_LABEL_161;
                String prefix = qname.substring(6, qname.length());
                scope = new NamespaceBinding(prefix, value, scope);
                break MISSING_BLOCK_LABEL_286;
                if(flag)
                {
                    String key = qname.substring(((String)some.x()).length() + 1, qname.length());
                    aMap = new PrefixedAttribute((String)some.x(), key, Text$.MODULE$.apply(value), aMap);
                    break MISSING_BLOCK_LABEL_286;
                }
                qname;
                if(qname != null)
                    break MISSING_BLOCK_LABEL_239;
                JVM INSTR pop ;
                if("xmlns" != null)
                    break MISSING_BLOCK_LABEL_265;
                break MISSING_BLOCK_LABEL_248;
                "xmlns";
                equals();
                JVM INSTR ifeq 265;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_248;
_L4:
                break MISSING_BLOCK_LABEL_265;
                scope = new NamespaceBinding(null, value, scope);
                break MISSING_BLOCK_LABEL_286;
                aMap = new UnprefixedAttribute(qname, Text$.MODULE$.apply(value), aMap);
                if(((MarkupParser)$this).ch() != '/' && ((MarkupParser)$this).ch() != '>' && '?' != ((MarkupParser)$this).ch())
                    ((MarkupParserCommon)$this).xSpace();
                if(true) goto _L6; else goto _L5
_L5:
                if(!aMap.wellformed(scope))
                    ((MarkupParser)$this).reportSyntaxError("double attribute");
                return new Tuple2(aMap, scope);
            }

            public static String xEntityValue(MarkupHandler $this)
            {
                char endch = ((MarkupParser)$this).ch();
                ((MarkupParser)$this).nextch();
                for(; ((MarkupParser)$this).ch() != endch && !((MarkupParser)$this).eof(); ((MarkupParser)$this).nextch())
                    ((MarkupParser)$this).putChar(((MarkupParser)$this).ch());

                ((MarkupParser)$this).nextch();
                String str = ((MarkupParser)$this).cbuf().toString();
                ((MarkupParser)$this).cbuf().length_$eq(0);
                return str;
            }

            public static NodeSeq xCharData(MarkupHandler $this)
            {
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("[CDATA["));
                return (NodeSeq)((MarkupParserCommon)$this).xTakeUntil(new Serializable($this)     public class .anonfun.xCharData._cls2 extends AbstractFunction2
        implements Serializable
    {

        public final NodeSeq apply(int pos, String s)
        {
            return class.mkResult._mth1($outer, pos, s);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply(BoxesRunTime.unboxToInt(v1), (String)v2);
        }

        public static final long serialVersionUID = 0L;
        private final MarkupHandler $outer;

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
, new Serializable($this) {

                    public final int apply()
                    {
                        return ((MarkupParser)$outer).pos();
                    }

                    public int apply$mcI$sp()
                    {
                        return ((MarkupParser)$outer).pos();
                    }

                    public final volatile Object apply()
                    {
                        return BoxesRunTime.boxToInteger(apply());
                    }

                    public static final long serialVersionUID = 0L;
                    public final MarkupHandler $outer;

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
, "]]>");
            }

            public static NodeSeq xComment(MarkupHandler $this)
            {
                StringBuilder sb = new StringBuilder();
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("--"));
                do
                {
                    if(((MarkupParser)$this).ch() == '-')
                    {
                        sb.append(((MarkupParser)$this).ch());
                        ((MarkupParser)$this).nextch();
                        if(((MarkupParser)$this).ch() == '-')
                        {
                            sb.length_$eq(sb.length() - 1);
                            ((MarkupParser)$this).nextch();
                            ((MarkupParserCommon)$this).xToken('>');
                            return ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().comment(((MarkupParser)$this).pos(), sb.toString());
                        }
                    }
                    sb.append(((MarkupParser)$this).ch());
                    ((MarkupParser)$this).nextch();
                } while(true);
            }

            public static void appendText(MarkupHandler $this, int pos, NodeBuffer ts, String txt)
            {
                if(((MarkupParser)$this).preserveWS())
                    ts.$amp$plus(((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().text(pos, txt));
                else
                    TextBuffer$.MODULE$.fromString(txt).toText().foreach(new Serializable($this, pos, ts) {

                        public final NodeBuffer apply(Text t)
                        {
                            return ts$2.$amp$plus(((MarkupParser)$outer).scala$xml$parsing$MarkupParser$$handle().text(pos$1, t.text()));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Text)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final MarkupHandler $outer;
                        private final int pos$1;
                        private final NodeBuffer ts$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.pos$1 = pos$1;
                    this.ts$2 = ts$2;
                    super();
                    return;
                }
            }
                    }
);
            }

            public static void content1(MarkupHandler $this, NamespaceBinding pscope, NodeBuffer ts)
            {
                char c = ((MarkupParser)$this).ch();
                switch(c)
                {
                default:
                    ts.$amp$plus(((MarkupParser)$this).element1(pscope));
                    break;

                case 63: // '?'
                    ((MarkupParser)$this).nextch();
                    ts.$amp$plus(((MarkupParserCommon)$this).xProcInstr());
                    break;

                case 33: // '!'
                    ((MarkupParser)$this).nextch();
                    if('[' == ((MarkupParser)$this).ch())
                    {
                        ts.$amp$plus(((MarkupParser)$this).xCharData());
                        break;
                    }
                    if('D' == ((MarkupParser)$this).ch())
                        ((MarkupParser)$this).parseDTD();
                    else
                        ts.$amp$plus(((MarkupParser)$this).xComment());
                    break;
                }
            }

            public static NodeSeq content(MarkupHandler $this, NamespaceBinding pscope)
            {
                ObjectRef ts;
                boolean exit;
                ts = new ObjectRef(new NodeBuffer());
                exit = ((MarkupParser)$this).eof();
_L9:
                char c;
                if(exit)
                    return done$1($this, ts);
                ((MarkupParser)$this).tmppos_$eq(((MarkupParser)$this).pos());
                exit = ((MarkupParser)$this).eof();
                if(((MarkupParser)$this).eof())
                    return done$1($this, ts);
                c = ((MarkupParser)$this).ch();
                c;
                JVM INSTR lookupswitch 2: default 120
            //                           38: 161
            //                           60: 388;
                   goto _L1 _L2 _L3
_L1:
                ((MarkupParser)$this).appendText(((MarkupParser)$this).tmppos(), (NodeBuffer)ts.elem, xText((MarkupHandler)(MarkupParser)$this));
                BoxedUnit.UNIT;
                  goto _L4
_L2:
                char c2;
                ((MarkupParser)$this).nextch();
                c2 = ((MarkupParser)$this).ch();
                c2;
                JVM INSTR tableswitch 35 35: default 200
            //                           35 305;
                   goto _L5 _L6
_L5:
                String n;
                n = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xToken(';');
                if(!scala.xml.Utility.Escapes..MODULE$.pairs().contains(n)) goto _L8; else goto _L7
_L7:
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().entityRef(((MarkupParser)$this).tmppos(), n);
                ((NodeBuffer)ts.elem).$amp$plus(scala.xml.Utility.Escapes..MODULE$.pairs().apply(n));
                  goto _L4
_L8:
                ((MarkupParser)$this).push(n);
                BoxedUnit.UNIT;
                  goto _L4
_L6:
                NodeSeq theChar;
                ((MarkupParser)$this).nextch();
                theChar = ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().text(((MarkupParser)$this).tmppos(), ((MarkupParserCommon)$this).xCharRef(new Serializable($this)     public class .anonfun._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

        public final char apply()
        {
            return ((MarkupParser)$outer).ch();
        }

        public char apply$mcC$sp()
        {
            return ((MarkupParser)$outer).ch();
        }

        public final volatile Object apply()
        {
            return BoxesRunTime.boxToCharacter(apply());
        }

        public static final long serialVersionUID = 0L;
        public final MarkupHandler $outer;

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
, new Serializable($this)     public class .anonfun._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            ((MarkupParser)$outer).nextch();
        }

        public void apply$mcV$sp()
        {
            ((MarkupParser)$outer).nextch();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final MarkupHandler $outer;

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
));
                ((MarkupParserCommon)$this).xToken(';');
                ((NodeBuffer)ts.elem).$amp$plus(theChar);
                  goto _L4
_L3:
                ((MarkupParser)$this).nextch();
                char c1 = ((MarkupParser)$this).ch();
                switch(c1)
                {
                default:
                    ((MarkupParser)$this).content1(pscope, (NodeBuffer)ts.elem);
                    break;

                case 47: // '/'
                    exit = true;
                    break;
                }
                BoxedUnit.UNIT;
_L4:
                JVM INSTR pop ;
                  goto _L9
            }

            public static ExternalID externalID(MarkupHandler $this)
            {
                char c = ((MarkupParser)$this).ch();
                c;
                JVM INSTR lookupswitch 2: default 36
            //                           80: 48
            //                           83: 125;
                   goto _L1 _L2 _L3
_L1:
                throw new MatchError(BoxesRunTime.boxToCharacter(c));
_L2:
                String pubID;
                String sysID;
                ((MarkupParser)$this).nextch();
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("UBLIC"));
                ((MarkupParserCommon)$this).xSpace();
                pubID = ((MarkupParser)$this).pubidLiteral();
                ((MarkupParserCommon)$this).xSpace();
                sysID = ((MarkupParser)$this).systemLiteral();
                new PublicID(pubID, sysID);
                  goto _L4
_L3:
                String sysID;
                ((MarkupParser)$this).nextch();
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("YSTEM"));
                ((MarkupParserCommon)$this).xSpace();
                sysID = ((MarkupParser)$this).systemLiteral();
                new SystemID(sysID);
_L4:
                return;
            }

            public static void parseDTD(final MarkupHandler $this)
            {
                final ObjectRef extID = new ObjectRef(null);
                if(((MarkupParser)$this).dtd() != null)
                    ((MarkupParser)$this).reportSyntaxError("unexpected character (DOCTYPE already defined");
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("DOCTYPE"));
                ((MarkupParserCommon)$this).xSpace();
                String n = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpace();
                if('S' == ((MarkupParser)$this).ch() || 'P' == ((MarkupParser)$this).ch())
                {
                    extID.elem = ((MarkupParser)$this).externalID();
                    ((MarkupParserCommon)$this).xSpaceOpt();
                }
                if((ExternalID)extID.elem != null && $this.isValidating())
                {
                    ((MarkupParser)$this).pushExternal(((ExternalID)extID.elem).systemId());
                    ((MarkupParser)$this).extIndex_$eq(((MarkupParser)$this).inpStack().length());
                    ((MarkupParser)$this).extSubset();
                    ((MarkupParser)$this).pop();
                    ((MarkupParser)$this).extIndex_$eq(-1);
                }
                if('[' == ((MarkupParser)$this).ch())
                {
                    ((MarkupParser)$this).nextch();
                    ((MarkupParser)$this).intSubset();
                    ((MarkupParserCommon)$this).xToken(']');
                    ((MarkupParserCommon)$this).xSpaceOpt();
                }
                ((MarkupParserCommon)$this).xToken('>');
                ((MarkupParser)$this).dtd_$eq(new DTD()     public class .anon._cls4 extends DTD
    {

            public 
            {
                externalID_$eq((ExternalID)extID$1.elem);
                decls_$eq(((MarkupParser)$outer).scala$xml$parsing$MarkupParser$$handle().decls().reverse());
            }
    }
);
                if(((MarkupParser)$this).doc() != null)
                    ((MarkupParser)$this).doc().dtd_$eq(((MarkupParser)$this).dtd());
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().endDTD(n);
            }

            public static NodeSeq element(MarkupHandler $this, NamespaceBinding pscope)
            {
                ((MarkupParserCommon)$this).xToken('<');
                return ((MarkupParser)$this).element1(pscope);
            }

            public static NodeSeq element1(MarkupHandler $this, NamespaceBinding pscope)
            {
                MetaData aMap;
                NamespaceBinding scope;
                NodeSeq ts;
                int pos;
                String pre;
                String local;
                Tuple2 tuple2_1;
                Tuple2 tuple2_2;
                pos = ((MarkupParser)$this).pos();
                tuple2_2 = ((MarkupParserCommon)$this).xTag(pscope);
                if(tuple2_2 == null || tuple2_2._2() == null)
                    break MISSING_BLOCK_LABEL_442;
                Tuple3 tuple3 = new Tuple3(tuple2_2._1(), ((Tuple2)tuple2_2._2())._1(), ((Tuple2)tuple2_2._2())._2());
                String qname = (String)tuple3._1();
                aMap = (MetaData)tuple3._2();
                scope = (NamespaceBinding)tuple3._3();
                Option option = Utility$.MODULE$.prefix(qname);
                if(option instanceof Some)
                {
                    Some some = (Some)option;
                    Predef$ predef$ = Predef$.MODULE$;
                    tuple2_1 = new Tuple2(some.x(), (new StringOps(qname)).drop(((String)some.x()).length() + 1));
                } else
                {
                    tuple2_1 = new Tuple2(null, qname);
                }
                if(tuple2_1 == null)
                    break MISSING_BLOCK_LABEL_432;
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                pre = (String)tuple2._1();
                local = (String)tuple2._2();
                if(((MarkupParser)$this).ch() == '/')
                {
                    ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("/>"));
                    ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().elemStart(pos, pre, local, aMap, scope);
                    ts = NodeSeq$.MODULE$.Empty();
                } else
                {
                    ((MarkupParserCommon)$this).xToken('>');
                    ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().elemStart(pos, pre, local, aMap, scope);
                    NodeSeq tmp = ((MarkupParser)$this).content(scope);
                    ((MarkupParserCommon)$this).xEndTag(qname);
                    ts = tmp;
                }
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle();
                pos;
                pre;
                local;
                aMap;
                scope;
                ts;
                NodeSeq nodeseq = NodeSeq$.MODULE$.Empty();
                if(ts != null) goto _L2; else goto _L1
_L1:
                JVM INSTR pop ;
                if(nodeseq == null) goto _L4; else goto _L3
_L2:
                nodeseq;
                equals();
                JVM INSTR ifeq 403;
                   goto _L4 _L3
_L4:
                true;
                  goto _L5
_L3:
                false;
_L5:
                ts;
                elem();
                NodeSeq res;
                res;
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().elemEnd(pos, pre, local);
                return res;
                throw new MatchError(tuple2_1);
                throw new MatchError(tuple2_2);
            }

            private static String xText(MarkupHandler $this)
            {
                boolean exit = false;
                do
                {
                    if(exit)
                    {
                        String str = ((MarkupParser)$this).cbuf().toString();
                        ((MarkupParser)$this).cbuf().length_$eq(0);
                        return str;
                    }
                    ((MarkupParser)$this).putChar(((MarkupParser)$this).ch());
                    ((MarkupParser)$this).pos();
                    ((MarkupParser)$this).nextch();
                    exit = ((MarkupParser)$this).eof() || ((MarkupParser)$this).ch() == '<' || ((MarkupParser)$this).ch() == '&';
                } while(true);
            }

            public static String systemLiteral(MarkupHandler $this)
            {
                char endch = ((MarkupParser)$this).ch();
                if(((MarkupParser)$this).ch() != '\'' && ((MarkupParser)$this).ch() != '"')
                    ((MarkupParser)$this).reportSyntaxError("quote ' or \" expected");
                ((MarkupParser)$this).nextch();
                for(; ((MarkupParser)$this).ch() != endch && !((MarkupParser)$this).eof(); ((MarkupParser)$this).nextch())
                    ((MarkupParser)$this).putChar(((MarkupParser)$this).ch());

                ((MarkupParser)$this).nextch();
                String str = ((MarkupParser)$this).cbuf().toString();
                ((MarkupParser)$this).cbuf().length_$eq(0);
                return str;
            }

            public static String pubidLiteral(MarkupHandler $this)
            {
                char endch = ((MarkupParser)$this).ch();
                if(((MarkupParser)$this).ch() != '\'' && ((MarkupParser)$this).ch() != '"')
                    ((MarkupParser)$this).reportSyntaxError("quote ' or \" expected");
                ((MarkupParser)$this).nextch();
                for(; ((MarkupParser)$this).ch() != endch && !((MarkupParser)$this).eof(); ((MarkupParser)$this).nextch())
                {
                    ((MarkupParser)$this).putChar(((MarkupParser)$this).ch());
                    if(!((TokenTests)$this).isPubIDChar(((MarkupParser)$this).ch()))
                        ((MarkupParser)$this).reportSyntaxError((new StringBuilder()).append("char '").append(BoxesRunTime.boxToCharacter(((MarkupParser)$this).ch())).append("' is not allowed in public id").toString());
                }

                ((MarkupParser)$this).nextch();
                String str = ((MarkupParser)$this).cbuf().toString();
                ((MarkupParser)$this).cbuf().length_$eq(0);
                return str;
            }

            public static void extSubset(MarkupHandler $this)
            {
                if(((MarkupParser)$this).ch() != '<') goto _L2; else goto _L1
_L1:
                ((MarkupParser)$this).nextch();
                if(((MarkupParser)$this).ch() != '?') goto _L4; else goto _L3
_L3:
                ((MarkupParser)$this).nextch();
                ((MarkupParser)$this).textDecl();
                BoxedUnit.UNIT;
                  goto _L5
_L4:
                ((MarkupParser)$this).markupDecl1();
                  goto _L5
_L2:
                BoxedUnit.UNIT;
_L5:
                JVM INSTR pop ;
                do
                {
                    if(((MarkupParser)$this).eof())
                        return;
                    ((MarkupParser)$this).markupDecl();
                } while(true);
            }

            public static Object markupDecl1(MarkupHandler $this)
            {
                if('?' != ((MarkupParser)$this).ch()) goto _L2; else goto _L1
_L1:
                ((MarkupParser)$this).nextch();
                ((MarkupParserCommon)$this).xProcInstr();
                  goto _L3
_L2:
                char c;
                ((MarkupParserCommon)$this).xToken('!');
                c = ((MarkupParser)$this).ch();
                c;
                JVM INSTR lookupswitch 5: default 514
            //                           45: 735
            //                           65: 649
            //                           69: 673
            //                           78: 625
            //                           91: 108;
                   goto _L4 _L5 _L6 _L7 _L8 _L9
_L9:
                if(((MarkupParser)$this).inpStack().length() < ((MarkupParser)$this).extIndex()) goto _L4; else goto _L10
_L10:
                char c1;
                ((MarkupParser)$this).nextch();
                ((MarkupParserCommon)$this).xSpaceOpt();
                c1 = ((MarkupParser)$this).ch();
                c1;
                JVM INSTR lookupswitch 2: default 188
            //                           37: 337
            //                           73: 200;
                   goto _L11 _L12 _L13
_L11:
                throw new MatchError(BoxesRunTime.boxToCharacter(c1));
_L13:
                ((MarkupParser)$this).nextch();
                char c2 = ((MarkupParser)$this).ch();
                switch(c2)
                {
                default:
                    throw new MatchError(BoxesRunTime.boxToCharacter(c2));

                case 78: // 'N'
                    ((MarkupParser)$this).nextch();
                    ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("NCLUDE"));
                    doInclude$1($this);
                    break;

                case 71: // 'G'
                    ((MarkupParser)$this).nextch();
                    ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("NORE"));
                    ((MarkupParserCommon)$this).xSpaceOpt();
                    doIgnore$1($this);
                    break;
                }
                break; /* Loop/switch isn't completed */
_L12:
                String stmt;
                ((MarkupParser)$this).nextch();
                String ent = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xToken(';');
                ((MarkupParserCommon)$this).xSpaceOpt();
                ((MarkupParser)$this).push(ent);
                ((MarkupParserCommon)$this).xSpaceOpt();
                stmt = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpaceOpt();
                "INCLUDE";
                if("INCLUDE" != null) goto _L15; else goto _L14
_L14:
                JVM INSTR pop ;
                if(stmt == null) goto _L17; else goto _L16
_L15:
                stmt;
                equals();
                JVM INSTR ifeq 448;
                   goto _L17 _L16
_L17:
                doInclude$1($this);
                break; /* Loop/switch isn't completed */
_L16:
                "IGNORE";
                if("IGNORE" != null) goto _L19; else goto _L18
_L18:
                JVM INSTR pop ;
                if(stmt == null) goto _L21; else goto _L20
_L19:
                stmt;
                equals();
                JVM INSTR ifeq 504;
                   goto _L21 _L20
_L21:
                doIgnore$1($this);
                ((MarkupParserCommon)$this).xToken(']');
                ((MarkupParserCommon)$this).xToken('>');
                BoxedUnit.UNIT;
                  goto _L3
_L20:
                throw new MatchError(stmt);
_L4:
                Source qual$1 = ((MarkupParser)$this).curInput();
                int x$6 = ((MarkupParser)$this).pos();
                String x$7 = (new StringBuilder()).append("unexpected character '").append(BoxesRunTime.boxToCharacter(((MarkupParser)$this).ch())).append("', expected some markupdecl").toString();
                PrintStream x$8 = qual$1.reportError$default$3();
                qual$1.reportError(x$6, x$7, x$8);
                for(; ((MarkupParser)$this).ch() != '>'; ((MarkupParser)$this).nextch());
                BoxedUnit.UNIT;
                  goto _L3
_L8:
                ((MarkupParser)$this).nextch();
                ((MarkupParser)$this).notationDecl();
                BoxedUnit.UNIT;
                  goto _L3
_L6:
                ((MarkupParser)$this).nextch();
                ((MarkupParser)$this).attrDecl();
                BoxedUnit.UNIT;
                  goto _L3
_L7:
                ((MarkupParser)$this).nextch();
                if('L' != ((MarkupParser)$this).ch()) goto _L23; else goto _L22
_L22:
                ((MarkupParser)$this).nextch();
                ((MarkupParser)$this).elementDecl();
                BoxedUnit.UNIT;
                  goto _L3
_L23:
                ((MarkupParser)$this).entityDecl();
                BoxedUnit.UNIT;
                  goto _L3
_L5:
                ((MarkupParser)$this).xComment();
_L3:
                return;
            }

            public static void markupDecl(MarkupHandler $this)
            {
                char c = ((MarkupParser)$this).ch();
                switch(c)
                {
                default:
                    if(((TokenTests)$this).isSpace(((MarkupParser)$this).ch()))
                    {
                        ((MarkupParserCommon)$this).xSpace();
                    } else
                    {
                        ((MarkupParser)$this).reportSyntaxError((new StringBuilder()).append("markupdecl: unexpected character '").append(BoxesRunTime.boxToCharacter(((MarkupParser)$this).ch())).append("' #").append(BoxesRunTime.boxToInteger(((MarkupParser)$this).ch())).toString());
                        ((MarkupParser)$this).nextch();
                    }
                    break;

                case 60: // '<'
                    ((MarkupParser)$this).nextch();
                    ((MarkupParser)$this).markupDecl1();
                    break;

                case 37: // '%'
                    ((MarkupParser)$this).nextch();
                    String ent = ((MarkupParserCommon)$this).xName();
                    ((MarkupParserCommon)$this).xToken(';');
                    if($this.isValidating())
                        ((MarkupParser)$this).push(ent);
                    else
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().peReference(ent);
                    break;
                }
            }

            public static void intSubset(MarkupHandler $this)
            {
                ((MarkupParserCommon)$this).xSpace();
                for(; ']' != ((MarkupParser)$this).ch(); ((MarkupParser)$this).markupDecl());
            }

            public static void elementDecl(MarkupHandler $this)
            {
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("EMENT"));
                ((MarkupParserCommon)$this).xSpace();
                String n = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpace();
                for(; '>' != ((MarkupParser)$this).ch(); ((MarkupParser)$this).nextch())
                    ((MarkupParser)$this).putChar(((MarkupParser)$this).ch());

                ((MarkupParser)$this).nextch();
                String cmstr = ((MarkupParser)$this).cbuf().toString();
                ((MarkupParser)$this).cbuf().length_$eq(0);
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().elemDecl(n, cmstr);
            }

            public static void attrDecl(MarkupHandler $this)
            {
                String n;
                List attList;
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("TTLIST"));
                ((MarkupParserCommon)$this).xSpace();
                n = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpace();
                attList = Nil$.MODULE$;
_L19:
                char c;
                String aname;
                String atpe;
                if('>' == ((MarkupParser)$this).ch())
                    break; /* Loop/switch isn't completed */
                aname = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpace();
                for(; '"' != ((MarkupParser)$this).ch() && '\'' != ((MarkupParser)$this).ch() && '#' != ((MarkupParser)$this).ch() && '<' != ((MarkupParser)$this).ch(); ((MarkupParser)$this).nextch())
                {
                    ((TokenTests)$this).isSpace(((MarkupParser)$this).ch()) ? BoxedUnit.UNIT : ((MarkupParser)$this).cbuf().append(((MarkupParser)$this).ch());
                }

                atpe = ((MarkupParser)$this).cbuf().toString();
                ((MarkupParser)$this).cbuf().length_$eq(0);
                c = ((MarkupParser)$this).ch();
                c;
                JVM INSTR lookupswitch 3: default 276
            //                           34: 419
            //                           35: 280
            //                           39: 419;
                   goto _L1 _L2 _L3 _L2
_L1:
                null;
                  goto _L4
_L3:
                String s;
                ((MarkupParser)$this).nextch();
                s = ((MarkupParserCommon)$this).xName();
                "FIXED";
                if("FIXED" != null) goto _L6; else goto _L5
_L5:
                JVM INSTR pop ;
                if(s == null) goto _L8; else goto _L7
_L6:
                s;
                equals();
                JVM INSTR ifeq 351;
                   goto _L8 _L7
_L8:
                Object obj;
                ((MarkupParserCommon)$this).xSpace();
                obj = new DEFAULT(true, ((MarkupParserCommon)$this).xAttributeValue());
                  goto _L9
_L7:
                "IMPLIED";
                if("IMPLIED" != null) goto _L11; else goto _L10
_L10:
                JVM INSTR pop ;
                if(s == null) goto _L13; else goto _L12
_L11:
                s;
                equals();
                JVM INSTR ifeq 380;
                   goto _L13 _L12
_L13:
                obj = IMPLIED$.MODULE$;
                  goto _L9
_L12:
                "REQUIRED";
                if("REQUIRED" != null) goto _L15; else goto _L14
_L14:
                JVM INSTR pop ;
                if(s == null) goto _L17; else goto _L16
_L15:
                s;
                equals();
                JVM INSTR ifeq 410;
                   goto _L17 _L16
_L17:
                obj = REQUIRED$.MODULE$;
_L9:
                obj;
                  goto _L4
_L16:
                throw new MatchError(s);
_L2:
                new DEFAULT(false, ((MarkupParserCommon)$this).xAttributeValue());
_L4:
                DefaultDecl defdecl;
                defdecl;
                ((MarkupParserCommon)$this).xSpaceOpt();
                attList = attList.$colon$colon(new AttrDecl(aname, atpe, defdecl));
                ((MarkupParser)$this).cbuf().length_$eq(0);
                if(true) goto _L19; else goto _L18
_L18:
                ((MarkupParser)$this).nextch();
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().attListDecl(n, attList.reverse());
                return;
            }

            public static void entityDecl(MarkupHandler $this)
            {
                boolean isParameterEntity = false;
                ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("NTITY"));
                ((MarkupParserCommon)$this).xSpace();
                if('%' == ((MarkupParser)$this).ch())
                {
                    ((MarkupParser)$this).nextch();
                    isParameterEntity = true;
                    ((MarkupParserCommon)$this).xSpace();
                }
                String n = ((MarkupParserCommon)$this).xName();
                ((MarkupParserCommon)$this).xSpace();
                char c = ((MarkupParser)$this).ch();
                switch(c)
                {
                default:
                    throw new MatchError(BoxesRunTime.boxToCharacter(c));

                case 34: // '"'
                case 39: // '\''
                    String av = ((MarkupParser)$this).xEntityValue();
                    ((MarkupParserCommon)$this).xSpaceOpt();
                    ((MarkupParserCommon)$this).xToken('>');
                    if(isParameterEntity)
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().parameterEntityDecl(n, new IntDef(av));
                    else
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().parsedEntityDecl(n, new IntDef(av));
                    break;

                case 80: // 'P'
                case 83: // 'S'
                    ExternalID extID = ((MarkupParser)$this).externalID();
                    if(isParameterEntity)
                    {
                        ((MarkupParserCommon)$this).xSpaceOpt();
                        ((MarkupParserCommon)$this).xToken('>');
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().parameterEntityDecl(n, new ExtDef(extID));
                        break;
                    }
                    ((MarkupParserCommon)$this).xSpace();
                    if('>' != ((MarkupParser)$this).ch())
                    {
                        ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("NDATA"));
                        ((MarkupParserCommon)$this).xSpace();
                        String notat = ((MarkupParserCommon)$this).xName();
                        ((MarkupParserCommon)$this).xSpaceOpt();
                        ((MarkupParserCommon)$this).xToken('>');
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().unparsedEntityDecl(n, extID, notat);
                    } else
                    {
                        ((MarkupParser)$this).nextch();
                        ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().parsedEntityDecl(n, new ExtDef(extID));
                    }
                    break;
                }
            }

            public static void notationDecl(MarkupHandler $this)
            {
label0:
                {
                    ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("OTATION"));
                    ((MarkupParserCommon)$this).xSpace();
                    String notat = ((MarkupParserCommon)$this).xName();
                    ((MarkupParserCommon)$this).xSpace();
                    ExternalID extID;
                    if(((MarkupParser)$this).ch() == 'S')
                    {
                        extID = ((MarkupParser)$this).externalID();
                    } else
                    {
                        if(((MarkupParser)$this).ch() != 'P')
                            break label0;
                        ((MarkupParser)$this).nextch();
                        ((MarkupParserCommon)$this).xToken(Predef$.MODULE$.wrapString("UBLIC"));
                        ((MarkupParserCommon)$this).xSpace();
                        String pubID = ((MarkupParser)$this).pubidLiteral();
                        ((MarkupParserCommon)$this).xSpaceOpt();
                        String sysID = ((MarkupParser)$this).ch() == '>' ? null : ((MarkupParser)$this).systemLiteral();
                        extID = new PublicID(pubID, sysID);
                    }
                    ((MarkupParserCommon)$this).xSpaceOpt();
                    ((MarkupParserCommon)$this).xToken('>');
                    ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().notationDecl(notat, extID);
                    return;
                }
                ((MarkupParser)$this).reportSyntaxError("PUBLIC or SYSTEM expected");
                throw package$.MODULE$.error("died parsing notationdecl");
            }

            public static void reportSyntaxError(MarkupHandler $this, int pos, String str)
            {
                Source qual$2 = ((MarkupParser)$this).curInput();
                PrintStream x$11 = qual$2.reportError$default$3();
                qual$2.reportError(pos, str, x$11);
            }

            public static void reportSyntaxError(MarkupHandler $this, String str)
            {
                ((MarkupParser)$this).reportSyntaxError(((MarkupParser)$this).pos(), str);
            }

            public static void reportValidationError(MarkupHandler $this, int pos, String str)
            {
                ((MarkupParser)$this).reportSyntaxError(pos, str);
            }

            public static void push(MarkupHandler $this, String entityName)
            {
                Source source;
                if(!((MarkupParser)$this).eof())
                    ((MarkupParser)$this).inpStack_$eq(((MarkupParser)$this).inpStack().$colon$colon(source = ((MarkupParser)$this).curInput()));
                ((MarkupParser)$this).ch();
                ((MarkupParser)$this).curInput_$eq($this.replacementText(entityName));
                ((MarkupParser)$this).nextch();
            }

            public static void pushExternal(MarkupHandler $this, String systemId)
            {
                Source source;
                if(!((MarkupParser)$this).eof())
                    ((MarkupParser)$this).inpStack_$eq(((MarkupParser)$this).inpStack().$colon$colon(source = ((MarkupParser)$this).curInput()));
                ((MarkupParser)$this).ch();
                ((MarkupParser)$this).curInput_$eq(((MarkupParser)$this).externalSource(systemId));
                ((MarkupParser)$this).nextch();
            }

            public static void pop(MarkupHandler $this)
            {
                ((MarkupParser)$this).curInput_$eq((Source)((MarkupParser)$this).inpStack().head());
                ((MarkupParser)$this).inpStack_$eq((List)((MarkupParser)$this).inpStack().tail());
                ((MarkupParser)$this).lastChRead_$eq(((MarkupParser)$this).curInput().ch());
                ((MarkupParser)$this).nextChNeeded_$eq(false);
                ((MarkupParser)$this).pos_$eq(((MarkupParser)$this).curInput().pos());
                ((MarkupParser)$this).reachedEof_$eq(false);
            }

            public static final NodeSeq mkResult$1(MarkupHandler $this, int pos, String s)
            {
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$$handle().text(pos, s);
                return PCData$.MODULE$.apply(s);
            }

            private static final NodeSeq done$1(final MarkupHandler $this, final ObjectRef ts$1)
            {
                return new NodeSeq()     public class .anon._cls1 extends NodeSeq
    {

        public List theSeq()
        {
            return theSeq;
        }

        public volatile Seq theSeq()
        {
            return theSeq();
        }

        private final List theSeq;

            public 
            {
                theSeq = ((NodeBuffer)ts$1.elem).toList();
            }
    }
;
            }

            private static final void doInclude$1(MarkupHandler $this)
            {
                ((MarkupParserCommon)$this).xToken('[');
                for(; ']' != ((MarkupParser)$this).ch(); ((MarkupParser)$this).markupDecl());
                ((MarkupParser)$this).nextch();
            }

            private static final void doIgnore$1(MarkupHandler $this)
            {
                ((MarkupParserCommon)$this).xToken('[');
                for(; ']' != ((MarkupParser)$this).ch(); ((MarkupParser)$this).nextch());
                ((MarkupParser)$this).nextch();
            }

            public static void $init$(MarkupHandler $this)
            {
                ((MarkupParser)$this).curInput_$eq(((MarkupParser)$this).input());
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$_setter_$scala$xml$parsing$MarkupParser$$handle_$eq($this);
                ((MarkupParser)$this).inpStack_$eq(Nil$.MODULE$);
                ((MarkupParser)$this).extIndex_$eq(-1);
                ((MarkupParser)$this).nextChNeeded_$eq(false);
                ((MarkupParser)$this).reachedEof_$eq(false);
                ((MarkupParser)$this).scala$xml$parsing$MarkupParser$_setter_$cbuf_$eq(new StringBuilder());
                ((MarkupParser)$this).dtd_$eq(null);
                ((MarkupParser)$this).doc_$eq(null);
            }
        }

    }

}
