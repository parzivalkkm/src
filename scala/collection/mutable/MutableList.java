// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableList.scala

package scala.collection.mutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.List;
import scala.math.Integral;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, LinearSeq, Builder, MutableList$, 
//            Queue, LinkedListLike, LinkedList, StringBuilder, 
//            Traversable, Iterable, Seq

public class MutableList extends AbstractSeq
    implements scala.collection.mutable.LinearSeq, LinearSeqOptimized, Builder, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return MutableList$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return MutableList$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return MutableList$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return MutableList$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return MutableList$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return MutableList$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return MutableList$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return MutableList$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return MutableList$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return MutableList$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return MutableList$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return MutableList$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return MutableList$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return MutableList$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return MutableList$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return MutableList$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return MutableList$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return MutableList$.MODULE$.empty();
    }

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

    public boolean scala$collection$LinearSeqOptimized$$super$sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public void foreach(Function1 f)
    {
        scala.collection.LinearSeqOptimized.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.exists(this, p);
    }

    public boolean contains(Object elem)
    {
        return scala.collection.LinearSeqOptimized.class.contains(this, elem);
    }

    public Option find(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.find(this, p);
    }

    public Object foldLeft(Object z, Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.foldLeft(this, z, f);
    }

    public Object foldRight(Object z, Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.foldRight(this, z, f);
    }

    public Object reduceLeft(Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.reduceLeft(this, f);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.LinearSeqOptimized.class.reduceRight(this, op);
    }

    public LinearSeqOptimized take(int n)
    {
        return scala.collection.LinearSeqOptimized.class.take(this, n);
    }

    public LinearSeqOptimized drop(int n)
    {
        return scala.collection.LinearSeqOptimized.class.drop(this, n);
    }

    public LinearSeqOptimized dropRight(int n)
    {
        return scala.collection.LinearSeqOptimized.class.dropRight(this, n);
    }

    public LinearSeqOptimized slice(int from, int until)
    {
        return scala.collection.LinearSeqOptimized.class.slice(this, from, until);
    }

    public LinearSeqOptimized takeWhile(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.takeWhile(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.span(this, p);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.LinearSeqOptimized.class.sameElements(this, that);
    }

    public int lengthCompare(int len)
    {
        return scala.collection.LinearSeqOptimized.class.lengthCompare(this, len);
    }

    public boolean isDefinedAt(int x)
    {
        return scala.collection.LinearSeqOptimized.class.isDefinedAt(this, x);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.LinearSeqOptimized.class.segmentLength(this, p, from);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.LinearSeqOptimized.class.indexWhere(this, p, from);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.LinearSeqOptimized.class.lastIndexWhere(this, p, end);
    }

    public scala.collection.mutable.LinearSeq seq()
    {
        return LinearSeq.class.seq(this);
    }

    public LinearSeq thisCollection()
    {
        return scala.collection.LinearSeqLike.class.thisCollection(this);
    }

    public LinearSeq toCollection(LinearSeqLike repr)
    {
        return scala.collection.LinearSeqLike.class.toCollection(this, repr);
    }

    public int hashCode()
    {
        return scala.collection.LinearSeqLike.class.hashCode(this);
    }

    public final boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.LinearSeqLike.class.corresponds(this, that, p);
    }

    public GenericCompanion companion()
    {
        return MutableList$.MODULE$;
    }

    public Builder newBuilder()
    {
        return new MutableList();
    }

    public LinkedList first0()
    {
        return first0;
    }

    public void first0_$eq(LinkedList x$1)
    {
        first0 = x$1;
    }

    public LinkedList last0()
    {
        return last0;
    }

    public void last0_$eq(LinkedList x$1)
    {
        last0 = x$1;
    }

    public int len()
    {
        return len;
    }

    public void len_$eq(int x$1)
    {
        len = x$1;
    }

    public Queue toQueue()
    {
        return new Queue(first0(), last0(), len());
    }

    public boolean isEmpty()
    {
        return len() == 0;
    }

    public Object head()
    {
        if(nonEmpty())
            return first0().head();
        else
            throw new NoSuchElementException();
    }

    public MutableList tail()
    {
        MutableList tl = new MutableList();
        tailImpl(tl);
        return tl;
    }

    private final void tailImpl(MutableList tl)
    {
        boolean flag = nonEmpty();
        Predef$ predef$ = Predef$.MODULE$;
        if(flag)
        {
            tl.first0_$eq((LinkedList)first0().tail());
            tl.len_$eq(len() - 1);
            tl.last0_$eq(tl.len() != 0 ? last0() : tl.first0());
            return;
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("tail of empty list").toString());
        }
    }

    public MutableList $plus$eq$colon(Object elem)
    {
        prependElem(elem);
        return this;
    }

    public int length()
    {
        return len();
    }

    public Object apply(int n)
    {
        return first0().apply(n);
    }

    public void update(int n, Object x)
    {
        first0().update(n, x);
    }

    public Option get(int n)
    {
        return first0().get(n);
    }

    public void prependElem(Object elem)
    {
        first0_$eq(new LinkedList(elem, first0()));
        if(len() == 0)
            last0_$eq(first0());
        len_$eq(len() + 1);
    }

    public void appendElem(Object elem)
    {
        if(len() == 0)
        {
            prependElem(elem);
        } else
        {
            last0().next_$eq(new LinkedList());
            last0_$eq((LinkedList)last0().next());
            last0().elem_$eq(elem);
            last0().next_$eq(new LinkedList());
            len_$eq(len() + 1);
        }
    }

    public Iterator iterator()
    {
        return first0().iterator();
    }

    public Object last()
    {
        if(isEmpty())
            throw new NoSuchElementException("MutableList.empty.last");
        else
            return last0().elem();
    }

    public List toList()
    {
        return first0().toList();
    }

    public LinkedList toLinkedList()
    {
        return first0();
    }

    public MutableList $plus$eq(Object elem)
    {
        appendElem(elem);
        return this;
    }

    public void clear()
    {
        first0_$eq(new LinkedList());
        last0_$eq(first0());
        len_$eq(0);
    }

    public MutableList result()
    {
        return this;
    }

    public MutableList clone()
    {
        Builder bf = newBuilder();
        bf.$plus$plus$eq(seq());
        return (MutableList)bf.result();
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

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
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

    public volatile LinearSeq seq()
    {
        return seq();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile Object takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile LinearSeqOptimized tail()
    {
        return tail();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public MutableList()
    {
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        scala.collection.LinearSeqOptimized.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        first0 = new LinkedList();
        last0 = first0();
        len = 0;
    }

    public static final long serialVersionUID = 0x52699e327e8056c0L;
    private LinkedList first0;
    private LinkedList last0;
    private int len;
}
