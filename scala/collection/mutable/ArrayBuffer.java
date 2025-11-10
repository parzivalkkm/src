// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBuffer.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.compat.Platform$;
import scala.math.Integral;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractBuffer, Builder, ResizableArray, ArrayBuffer$, 
//            StringBuilder, BufferLike, IndexedSeqLike, IndexedSeq, 
//            IndexedSeqView, Buffer, Traversable, Iterable, 
//            Seq

public class ArrayBuffer extends AbstractBuffer
    implements Builder, ResizableArray, CustomParallelizable, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return ArrayBuffer$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return ArrayBuffer$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return ArrayBuffer$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return ArrayBuffer$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return ArrayBuffer$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return ArrayBuffer$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return ArrayBuffer$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return ArrayBuffer$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return ArrayBuffer$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return ArrayBuffer$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return ArrayBuffer$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return ArrayBuffer$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return ArrayBuffer$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return ArrayBuffer$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return ArrayBuffer$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return ArrayBuffer$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return ArrayBuffer$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return ArrayBuffer$.MODULE$.empty();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public Object[] array()
    {
        return array;
    }

    public void array_$eq(Object x$1[])
    {
        array = x$1;
    }

    public int size0()
    {
        return size0;
    }

    public void size0_$eq(int x$1)
    {
        size0 = x$1;
    }

    public int length()
    {
        return ResizableArray.class.length(this);
    }

    public Object apply(int idx)
    {
        return ResizableArray.class.apply(this, idx);
    }

    public void update(int idx, Object elem)
    {
        ResizableArray.class.update(this, idx, elem);
    }

    public void foreach(Function1 f)
    {
        ResizableArray.class.foreach(this, f);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        ResizableArray.class.copyToArray(this, xs, start, len);
    }

    public void reduceToSize(int sz)
    {
        ResizableArray.class.reduceToSize(this, sz);
    }

    public void ensureSize(int n)
    {
        ResizableArray.class.ensureSize(this, n);
    }

    public void swap(int a, int b)
    {
        ResizableArray.class.swap(this, a, b);
    }

    public void copy(int m, int n, int len)
    {
        ResizableArray.class.copy(this, m, n, len);
    }

    public scala.collection.mutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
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

    public Object slice(int from, int until)
    {
        return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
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

    public scala.collection.mutable.IndexedSeq thisCollection()
    {
        return IndexedSeqLike.class.thisCollection(this);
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

    public int initialSize()
    {
        return initialSize;
    }

    public GenericCompanion companion()
    {
        return ArrayBuffer$.MODULE$;
    }

    public void clear()
    {
        reduceToSize(0);
    }

    public void sizeHint(int len)
    {
        if(len > size() && len >= 1)
        {
            Object newarray[] = new Object[len];
            int i = size0();
            Object aobj[] = array();
            Platform$ platform$ = Platform$.MODULE$;
            System.arraycopy(((Object) (aobj)), 0, ((Object) (newarray)), 0, i);
            array_$eq(newarray);
        }
    }

    public ParArray par()
    {
        return ParArray$.MODULE$.handoff(((Object) (array())), size());
    }

    public ArrayBuffer $plus$eq(Object elem)
    {
        ensureSize(size0() + 1);
        array()[size0()] = elem;
        size0_$eq(size0() + 1);
        return this;
    }

    public ArrayBuffer $plus$plus$eq(TraversableOnce xs)
    {
        ArrayBuffer arraybuffer;
        if(xs instanceof IndexedSeqLike)
        {
            IndexedSeqLike indexedseqlike = (IndexedSeqLike)xs;
            int n = indexedseqlike.length();
            ensureSize(size0() + n);
            indexedseqlike.copyToArray(((Object) (array())), size0(), n);
            size0_$eq(size0() + n);
            arraybuffer = this;
        } else
        {
            arraybuffer = (ArrayBuffer)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
        }
        return arraybuffer;
    }

    public ArrayBuffer $plus$eq$colon(Object elem)
    {
        ensureSize(size0() + 1);
        copy(0, 1, size0());
        array()[0] = elem;
        size0_$eq(size0() + 1);
        return this;
    }

    public ArrayBuffer $plus$plus$eq$colon(TraversableOnce xs)
    {
        insertAll(0, xs.toTraversable());
        return this;
    }

    public void insertAll(int n, Traversable seq)
    {
        if(n < 0 || n > size0())
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        } else
        {
            scala.collection.immutable.List xs = seq.toList();
            int len = xs.length();
            ensureSize(size0() + len);
            copy(n, n + len, size0() - n);
            xs.copyToArray(((Object) (array())), n);
            size0_$eq(size0() + len);
            return;
        }
    }

    public void remove(int n, int count)
    {
        boolean flag = count >= 0;
        Predef$ predef$ = Predef$.MODULE$;
        if(flag)
        {
            if(n < 0 || n > size0() - count)
            {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
            } else
            {
                copy(n + count, n, size0() - (n + count));
                reduceToSize(size0() - count);
                return;
            }
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("removing negative number of elements").toString());
        }
    }

    public Object remove(int n)
    {
        Object result = apply(n);
        remove(n, 1);
        return result;
    }

    public ArrayBuffer result()
    {
        return this;
    }

    public String stringPrefix()
    {
        return "ArrayBuffer";
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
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

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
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

    public volatile IndexedSeq toCollection(Object repr)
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

    public volatile IndexedSeq thisCollection()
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

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Buffer $plus$plus$eq$colon(TraversableOnce xs)
    {
        return $plus$plus$eq$colon(xs);
    }

    public volatile Buffer $plus$eq$colon(Object elem)
    {
        return $plus$eq$colon(elem);
    }

    public volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Buffer $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Parallel par()
    {
        return par();
    }

    public ArrayBuffer(int initialSize)
    {
        this.initialSize = initialSize;
        super();
        scala.collection.IndexedSeqLike.class.$init$(this);
        IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeqOptimized.class.$init$(this);
        Builder.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeq.class.$init$(this);
        ResizableArray.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
    }

    public ArrayBuffer()
    {
        this(16);
    }

    public static final long serialVersionUID = 0x1538b05383828e73L;
    private final int initialSize;
    private Object array[];
    private int size0;
}
