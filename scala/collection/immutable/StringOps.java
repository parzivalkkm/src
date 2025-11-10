// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringOps.scala

package scala.collection.immutable;

import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;
import scala.util.matching.Regex;

// Referenced classes of package scala.collection.immutable:
//            StringLike, StringOps$, WrappedString, Range, 
//            Stream, Map, List, IndexedSeq, 
//            Set, Vector

public final class StringOps
    implements StringLike
{

    public static boolean equals$extension(String s, Object obj)
    {
        return StringOps$.MODULE$.equals$extension(s, obj);
    }

    public static int hashCode$extension(String s)
    {
        return StringOps$.MODULE$.hashCode$extension(s);
    }

    public static WrappedString seq$extension(String s)
    {
        return StringOps$.MODULE$.seq$extension(s);
    }

    public static int length$extension(String s)
    {
        return StringOps$.MODULE$.length$extension(s);
    }

    public static String toString$extension(String s)
    {
        return StringOps$.MODULE$.toString$extension(s);
    }

    public static String slice$extension(String s, int i, int j)
    {
        return StringOps$.MODULE$.slice$extension(s, i, j);
    }

    public static char apply$extension(String s, int i)
    {
        return StringOps$.MODULE$.apply$extension(s, i);
    }

    public static StringBuilder newBuilder$extension(String s)
    {
        return StringOps$.MODULE$.newBuilder$extension(s);
    }

    public static WrappedString toCollection$extension(String s, String s1)
    {
        return StringOps$.MODULE$.toCollection$extension(s, s1);
    }

    public static WrappedString thisCollection$extension(String s)
    {
        return StringOps$.MODULE$.thisCollection$extension(s);
    }

    public String mkString()
    {
        return StringLike.class.mkString(this);
    }

    public String $times(int n)
    {
        return StringLike.class.$times(this, n);
    }

    public int compare(String other)
    {
        return StringLike.class.compare(this, other);
    }

    public String stripLineEnd()
    {
        return StringLike.class.stripLineEnd(this);
    }

    public Iterator linesWithSeparators()
    {
        return StringLike.class.linesWithSeparators(this);
    }

    public Iterator lines()
    {
        return StringLike.class.lines(this);
    }

    public Iterator linesIterator()
    {
        return StringLike.class.linesIterator(this);
    }

    public String capitalize()
    {
        return StringLike.class.capitalize(this);
    }

    public String stripPrefix(String prefix)
    {
        return StringLike.class.stripPrefix(this, prefix);
    }

    public String stripSuffix(String suffix)
    {
        return StringLike.class.stripSuffix(this, suffix);
    }

    public String replaceAllLiterally(String literal, String replacement)
    {
        return StringLike.class.replaceAllLiterally(this, literal, replacement);
    }

    public String stripMargin(char marginChar)
    {
        return StringLike.class.stripMargin(this, marginChar);
    }

    public String stripMargin()
    {
        return StringLike.class.stripMargin(this);
    }

    public String[] split(char separator)
        throws PatternSyntaxException
    {
        return StringLike.class.split(this, separator);
    }

    public String[] split(char separators[])
        throws PatternSyntaxException
    {
        return StringLike.class.split(this, separators);
    }

    public Regex r()
    {
        return StringLike.class.r(this);
    }

    public Regex r(Seq groupNames)
    {
        return StringLike.class.r(this, groupNames);
    }

    public boolean toBoolean()
    {
        return StringLike.class.toBoolean(this);
    }

    public byte toByte()
    {
        return StringLike.class.toByte(this);
    }

    public short toShort()
    {
        return StringLike.class.toShort(this);
    }

    public int toInt()
    {
        return StringLike.class.toInt(this);
    }

    public long toLong()
    {
        return StringLike.class.toLong(this);
    }

    public float toFloat()
    {
        return StringLike.class.toFloat(this);
    }

    public double toDouble()
    {
        return StringLike.class.toDouble(this);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return StringLike.class.toArray(this, evidence$1);
    }

    public String format(Seq args)
    {
        return StringLike.class.format(this, args);
    }

    public String formatLocal(Locale l, Seq args)
    {
        return StringLike.class.formatLocal(this, l, args);
    }

    public boolean $less(Object that)
    {
        return scala.math.Ordered.class.$less(this, that);
    }

    public boolean $greater(Object that)
    {
        return scala.math.Ordered.class.$greater(this, that);
    }

    public boolean $less$eq(Object that)
    {
        return scala.math.Ordered.class.$less$eq(this, that);
    }

    public boolean $greater$eq(Object that)
    {
        return scala.math.Ordered.class.$greater$eq(this, that);
    }

    public int compareTo(Object that)
    {
        return scala.math.Ordered.class.compareTo(this, that);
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

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.IndexedSeqOptimized.class.copyToArray(this, xs, start, len);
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

    public Iterator iterator()
    {
        return scala.collection.IndexedSeqLike.class.iterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    public Combiner parCombiner()
    {
        return scala.collection.SeqLike.class.parCombiner(this);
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

    public String repr()
    {
        return repr;
    }

    public WrappedString thisCollection()
    {
        return StringOps$.MODULE$.thisCollection$extension(repr());
    }

    public WrappedString toCollection(String repr)
    {
        return StringOps$.MODULE$.toCollection$extension(repr(), repr);
    }

    public StringBuilder newBuilder()
    {
        return StringOps$.MODULE$.newBuilder$extension(repr());
    }

    public char apply(int index)
    {
        return StringOps$.MODULE$.apply$extension(repr(), index);
    }

    public String slice(int from, int until)
    {
        return StringOps$.MODULE$.slice$extension(repr(), from, until);
    }

    public String toString()
    {
        return StringOps$.MODULE$.toString$extension(repr());
    }

    public int length()
    {
        return StringOps$.MODULE$.length$extension(repr());
    }

    public WrappedString seq()
    {
        return StringOps$.MODULE$.seq$extension(repr());
    }

    public int hashCode()
    {
        return StringOps$.MODULE$.hashCode$extension(repr());
    }

    public boolean equals(Object x$1)
    {
        return StringOps$.MODULE$.equals$extension(repr(), x$1);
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

    public volatile int compare(Object that)
    {
        return compare((String)that);
    }

    public volatile TraversableOnce seq()
    {
        return StringOps$.MODULE$.seq$extension(repr());
    }

    public volatile Seq seq()
    {
        return StringOps$.MODULE$.seq$extension(repr());
    }

    public volatile IndexedSeq seq()
    {
        return StringOps$.MODULE$.seq$extension(repr());
    }

    public volatile Object slice(int from, int until)
    {
        return StringOps$.MODULE$.slice$extension(repr(), from, until);
    }

    public volatile Object apply(int idx)
    {
        return BoxesRunTime.boxToCharacter(StringOps$.MODULE$.apply$extension(repr(), idx));
    }

    public volatile Builder newBuilder()
    {
        return StringOps$.MODULE$.newBuilder$extension(repr());
    }

    public volatile Traversable toCollection(Object repr)
    {
        return StringOps$.MODULE$.toCollection$extension(repr(), (String)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return StringOps$.MODULE$.toCollection$extension(repr(), (String)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return StringOps$.MODULE$.toCollection$extension(repr(), (String)repr);
    }

    public volatile IndexedSeq toCollection(Object repr)
    {
        return StringOps$.MODULE$.toCollection$extension(repr(), (String)repr);
    }

    public volatile Traversable thisCollection()
    {
        return StringOps$.MODULE$.thisCollection$extension(repr());
    }

    public volatile Iterable thisCollection()
    {
        return StringOps$.MODULE$.thisCollection$extension(repr());
    }

    public volatile Seq thisCollection()
    {
        return StringOps$.MODULE$.thisCollection$extension(repr());
    }

    public volatile IndexedSeq thisCollection()
    {
        return StringOps$.MODULE$.thisCollection$extension(repr());
    }

    public volatile Object repr()
    {
        return repr();
    }

    public StringOps(String repr)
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
        scala.collection.IndexedSeqOptimized.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
        StringLike.class.$init$(this);
    }

    private final String repr;
}
