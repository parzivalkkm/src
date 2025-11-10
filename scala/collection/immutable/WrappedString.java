// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedString.scala

package scala.collection.immutable;

import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.util.matching.Regex;

// Referenced classes of package scala.collection.immutable:
//            IndexedSeq, StringLike, WrappedString$, Seq, 
//            Traversable, Iterable

public class WrappedString extends AbstractSeq
    implements scala.collection.immutable.IndexedSeq, StringLike
{

    public static CanBuildFrom canBuildFrom()
    {
        return WrappedString$.MODULE$.canBuildFrom();
    }

    public char apply(int n)
    {
        return StringLike.class.apply(this, n);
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

    public GenericCompanion companion()
    {
        return IndexedSeq.class.companion(this);
    }

    public scala.collection.immutable.IndexedSeq toIndexedSeq()
    {
        return IndexedSeq.class.toIndexedSeq(this);
    }

    public scala.collection.immutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
    }

    public int hashCode()
    {
        return scala.collection.IndexedSeqLike.class.hashCode(this);
    }

    public Iterator iterator()
    {
        return scala.collection.IndexedSeqLike.class.iterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public Combiner parCombiner()
    {
        return Seq.class.parCombiner(this);
    }

    public String self()
    {
        return self;
    }

    public WrappedString thisCollection()
    {
        return this;
    }

    public WrappedString toCollection(WrappedString repr)
    {
        return repr;
    }

    public Builder newBuilder()
    {
        return WrappedString$.MODULE$.newBuilder();
    }

    public WrappedString slice(int from, int until)
    {
        int start = from >= 0 ? from : 0;
        if(until <= start || start >= ((WrappedString)repr()).length())
        {
            return new WrappedString("");
        } else
        {
            int end = until <= length() ? until : length();
            return new WrappedString(Predef$.MODULE$.unwrapString((WrappedString)repr()).substring(start, end));
        }
    }

    public int length()
    {
        return self().length();
    }

    public String toString()
    {
        return self();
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

    public volatile Seq toSeq()
    {
        return toSeq();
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

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Seq seq()
    {
        return seq();
    }

    public volatile IndexedSeq seq()
    {
        return seq();
    }

    public volatile int compare(Object that)
    {
        return compare((String)that);
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToCharacter(apply(BoxesRunTime.unboxToInt(v1)));
    }

    public volatile Object apply(int idx)
    {
        return BoxesRunTime.boxToCharacter(apply(idx));
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((WrappedString)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((WrappedString)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((WrappedString)repr);
    }

    public volatile IndexedSeq toCollection(Object repr)
    {
        return toCollection((WrappedString)repr);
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

    public volatile IndexedSeq thisCollection()
    {
        return thisCollection();
    }

    public WrappedString(String self)
    {
        this.self = self;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeq.class.$init$(this);
        scala.collection.IndexedSeqOptimized.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
        StringLike.class.$init$(this);
    }

    private final String self;

    // Unreferenced inner class scala/collection/immutable/WrappedString$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

        public Builder apply(WrappedString from)
        {
            return WrappedString$.MODULE$.newBuilder();
        }

        public Builder apply()
        {
            return WrappedString$.MODULE$.newBuilder();
        }

        public volatile Builder apply(Object from)
        {
            return apply((WrappedString)from);
        }

    }


    // Unreferenced inner class scala/collection/immutable/WrappedString$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final WrappedString apply(String x)
        {
            return new WrappedString(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
