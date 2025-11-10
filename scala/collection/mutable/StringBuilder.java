// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringBuilder.scala

package scala.collection.mutable;

import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.StringLike;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.BoxesRunTime;
import scala.util.matching.Regex;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, IndexedSeq, Builder, GrowingBuilder, 
//            IndexedSeqLike, IndexedSeqView, Buffer, Traversable, 
//            Iterable, Seq

public final class StringBuilder extends AbstractSeq
    implements CharSequence, scala.collection.mutable.IndexedSeq, StringLike, Builder, Serializable
{

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public Object slice(int from, int until)
    {
        return scala.collection.immutable.StringLike.class.slice(this, from, until);
    }

    public String $times(int n)
    {
        return scala.collection.immutable.StringLike.class.$times(this, n);
    }

    public int compare(String other)
    {
        return scala.collection.immutable.StringLike.class.compare(this, other);
    }

    public String stripLineEnd()
    {
        return scala.collection.immutable.StringLike.class.stripLineEnd(this);
    }

    public Iterator linesWithSeparators()
    {
        return scala.collection.immutable.StringLike.class.linesWithSeparators(this);
    }

    public Iterator lines()
    {
        return scala.collection.immutable.StringLike.class.lines(this);
    }

    public Iterator linesIterator()
    {
        return scala.collection.immutable.StringLike.class.linesIterator(this);
    }

    public String capitalize()
    {
        return scala.collection.immutable.StringLike.class.capitalize(this);
    }

    public String stripPrefix(String prefix)
    {
        return scala.collection.immutable.StringLike.class.stripPrefix(this, prefix);
    }

    public String stripSuffix(String suffix)
    {
        return scala.collection.immutable.StringLike.class.stripSuffix(this, suffix);
    }

    public String replaceAllLiterally(String literal, String replacement)
    {
        return scala.collection.immutable.StringLike.class.replaceAllLiterally(this, literal, replacement);
    }

    public String stripMargin(char marginChar)
    {
        return scala.collection.immutable.StringLike.class.stripMargin(this, marginChar);
    }

    public String stripMargin()
    {
        return scala.collection.immutable.StringLike.class.stripMargin(this);
    }

    public String[] split(char separator)
        throws PatternSyntaxException
    {
        return scala.collection.immutable.StringLike.class.split(this, separator);
    }

    public String[] split(char separators[])
        throws PatternSyntaxException
    {
        return scala.collection.immutable.StringLike.class.split(this, separators);
    }

    public Regex r()
    {
        return scala.collection.immutable.StringLike.class.r(this);
    }

    public Regex r(Seq groupNames)
    {
        return scala.collection.immutable.StringLike.class.r(this, groupNames);
    }

    public boolean toBoolean()
    {
        return scala.collection.immutable.StringLike.class.toBoolean(this);
    }

    public byte toByte()
    {
        return scala.collection.immutable.StringLike.class.toByte(this);
    }

    public short toShort()
    {
        return scala.collection.immutable.StringLike.class.toShort(this);
    }

    public int toInt()
    {
        return scala.collection.immutable.StringLike.class.toInt(this);
    }

    public long toLong()
    {
        return scala.collection.immutable.StringLike.class.toLong(this);
    }

    public float toFloat()
    {
        return scala.collection.immutable.StringLike.class.toFloat(this);
    }

    public double toDouble()
    {
        return scala.collection.immutable.StringLike.class.toDouble(this);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.immutable.StringLike.class.toArray(this, evidence$1);
    }

    public String format(Seq args)
    {
        return scala.collection.immutable.StringLike.class.format(this, args);
    }

    public String formatLocal(Locale l, Seq args)
    {
        return scala.collection.immutable.StringLike.class.formatLocal(this, l, args);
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

    public scala.collection.mutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
    }

    public scala.collection.mutable.IndexedSeq toCollection(Object repr)
    {
        return IndexedSeqLike.class.toCollection(this, repr);
    }

    public IndexedSeqView view()
    {
        return IndexedSeqLike.class.view(this);
    }

    public IndexedSeqView view(int from, int until)
    {
        return IndexedSeqLike.class.view(this, from, until);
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

    private StringBuilder underlying()
    {
        return underlying;
    }

    public StringBuilder thisCollection()
    {
        return this;
    }

    public StringBuilder toCollection(StringBuilder repr)
    {
        return repr;
    }

    public GrowingBuilder newBuilder()
    {
        return new GrowingBuilder(new StringBuilder());
    }

    public char[] toArray()
    {
        char arr[] = new char[length()];
        underlying().getChars(0, length(), arr, 0);
        return arr;
    }

    public int length()
    {
        return underlying().length();
    }

    public void length_$eq(int n)
    {
        underlying().setLength(n);
    }

    public void clear()
    {
        setLength(0);
    }

    public void setLength(int len)
    {
        underlying().setLength(len);
    }

    public int capacity()
    {
        return underlying().capacity();
    }

    public void ensureCapacity(int newCapacity)
    {
        underlying().ensureCapacity(newCapacity);
    }

    public char charAt(int index)
    {
        return underlying().charAt(index);
    }

    public char apply(int index)
    {
        return underlying().charAt(index);
    }

    public StringBuilder deleteCharAt(int index)
    {
        underlying().deleteCharAt(index);
        return this;
    }

    public void setCharAt(int index, char ch)
    {
        underlying().setCharAt(index, ch);
    }

    public void update(int i, char c)
    {
        setCharAt(i, c);
    }

    public String substring(int start)
    {
        return substring(start, length());
    }

    public String substring(int start, int end)
    {
        return underlying().substring(start, end);
    }

    public CharSequence subSequence(int start, int end)
    {
        return substring(start, end);
    }

    public StringBuilder $plus$eq(char x)
    {
        append(x);
        return this;
    }

    public StringBuilder $plus$plus$eq(String s)
    {
        underlying().append(s);
        return this;
    }

    public StringBuilder appendAll(String xs)
    {
        underlying().append(xs);
        return this;
    }

    public StringBuilder $plus(char x)
    {
        $plus$eq(x);
        return this;
    }

    public StringBuilder append(Object x)
    {
        underlying().append(String.valueOf(x));
        return this;
    }

    public StringBuilder append(String s)
    {
        underlying().append(s);
        return this;
    }

    public StringBuilder append(StringBuilder sb)
    {
        underlying().append(sb);
        return this;
    }

    public StringBuilder appendAll(TraversableOnce xs)
    {
        return appendAll((char[])xs.toArray(ClassTag$.MODULE$.Char()));
    }

    public StringBuilder appendAll(char xs[])
    {
        underlying().append(xs);
        return this;
    }

    public StringBuilder appendAll(char xs[], int offset, int len)
    {
        underlying().append(xs, offset, len);
        return this;
    }

    public StringBuilder append(boolean x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(byte x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(short x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(int x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(long x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(float x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(double x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder append(char x)
    {
        underlying().append(x);
        return this;
    }

    public StringBuilder delete(int start, int end)
    {
        underlying().delete(start, end);
        return this;
    }

    public StringBuilder replace(int start, int end, String str)
    {
        underlying().replace(start, end, str);
        return this;
    }

    public StringBuilder insertAll(int index, char str[], int offset, int len)
    {
        underlying().insert(index, str, offset, len);
        return this;
    }

    public StringBuilder insert(int index, Object x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, String x)
    {
        underlying().insert(index, x);
        return this;
    }

    public StringBuilder insertAll(int index, TraversableOnce xs)
    {
        return insertAll(index, (char[])xs.toArray(ClassTag$.MODULE$.Char()));
    }

    public StringBuilder insertAll(int index, char xs[])
    {
        underlying().insert(index, xs);
        return this;
    }

    public StringBuilder insert(int index, boolean x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, byte x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, short x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, int x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, long x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, float x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, double x)
    {
        return insert(index, String.valueOf(x));
    }

    public StringBuilder insert(int index, char x)
    {
        return insert(index, String.valueOf(x));
    }

    public int indexOf(String str)
    {
        return underlying().indexOf(str);
    }

    public int indexOf(String str, int fromIndex)
    {
        return underlying().indexOf(str, fromIndex);
    }

    public int lastIndexOf(String str)
    {
        return underlying().lastIndexOf(str);
    }

    public int lastIndexOf(String str, int fromIndex)
    {
        return underlying().lastIndexOf(str, fromIndex);
    }

    public StringBuilder reverse()
    {
        return new StringBuilder((new StringBuilder(underlying())).reverse());
    }

    public StringBuilder clone()
    {
        return new StringBuilder(new StringBuilder(underlying()));
    }

    public StringBuilder reverseContents()
    {
        underlying().reverse();
        return this;
    }

    public String toString()
    {
        return underlying().toString();
    }

    public String mkString()
    {
        return toString();
    }

    public String result()
    {
        return toString();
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

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Seq seq()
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

    public volatile Object result()
    {
        return result();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(BoxesRunTime.unboxToChar(elem));
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(BoxesRunTime.unboxToChar(elem));
    }

    public volatile void update(int idx, Object elem)
    {
        update(idx, BoxesRunTime.unboxToChar(elem));
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToCharacter(apply(BoxesRunTime.unboxToInt(v1)));
    }

    public volatile Object apply(int idx)
    {
        return BoxesRunTime.boxToCharacter(apply(idx));
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((StringBuilder)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((StringBuilder)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((StringBuilder)repr);
    }

    public volatile IndexedSeq toCollection(Object repr)
    {
        return toCollection((StringBuilder)repr);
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

    public volatile scala.collection.mutable.IndexedSeq thisCollection()
    {
        return thisCollection();
    }

    public StringBuilder(StringBuilder underlying)
    {
        this.underlying = underlying;
        super();
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeqLike.class.$init$(this);
        IndexedSeq.class.$init$(this);
        scala.collection.IndexedSeqOptimized.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
        scala.collection.immutable.StringLike.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
    }

    public StringBuilder(int initCapacity, String initValue)
    {
        this((new StringBuilder(initValue.length() + initCapacity)).append(initValue));
    }

    public StringBuilder()
    {
        this(16, "");
    }

    public StringBuilder(int capacity)
    {
        this(capacity, "");
    }

    public StringBuilder(String str)
    {
        this(16, str);
    }

    public static final long serialVersionUID = 0x89afaa01afd6d4f1L;
    private final StringBuilder underlying;
}
