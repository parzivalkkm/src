// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stack.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.parallel.Combiner;
import scala.math.Integral;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            LinearSeq, Stack$, List, Seq, 
//            Nil$, Traversable, Iterable

public class Stack extends AbstractSeq
    implements scala.collection.immutable.LinearSeq, LinearSeqOptimized, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return Stack$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return Stack$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return Stack$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return Stack$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return Stack$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return Stack$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return Stack$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return Stack$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return Stack$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return Stack$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return Stack$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return Stack$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return Stack$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return Stack$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return Stack$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return Stack$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return Stack$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return Stack$.MODULE$.empty();
    }

    public boolean scala$collection$LinearSeqOptimized$$super$sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public int length()
    {
        return scala.collection.LinearSeqOptimized.class.length(this);
    }

    public Object apply(int n)
    {
        return scala.collection.LinearSeqOptimized.class.apply(this, n);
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

    public Object last()
    {
        return scala.collection.LinearSeqOptimized.class.last(this);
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

    public scala.collection.immutable.LinearSeq seq()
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

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public Combiner parCombiner()
    {
        return Seq.class.parCombiner(this);
    }

    public List elems()
    {
        return elems;
    }

    public GenericCompanion companion()
    {
        return Stack$.MODULE$;
    }

    public boolean isEmpty()
    {
        return elems().isEmpty();
    }

    public Object head()
    {
        return elems().head();
    }

    public Stack tail()
    {
        return new Stack((List)elems().tail());
    }

    public Stack push(Object elem)
    {
        return new Stack(elems().$colon$colon(elem));
    }

    public Stack push(Object elem1, Object elem2, Seq elems)
    {
        return push(elem1).push(elem2).pushAll(elems);
    }

    public Stack pushAll(TraversableOnce xs)
    {
        return (Stack)xs.toIterator().$div$colon(this, new Serializable() {

            public final Stack apply(Stack x$3, Object x$4)
            {
                return x$3.push(x$4);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Stack)v1, v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Object top()
    {
        if(isEmpty())
            throw new NoSuchElementException("top of empty stack");
        else
            return elems().head();
    }

    public Stack pop()
    {
        if(isEmpty())
            throw new NoSuchElementException("pop of empty stack");
        else
            return new Stack((List)elems().tail());
    }

    public Tuple2 pop2()
    {
        if(isEmpty())
            throw new NoSuchElementException("pop of empty stack");
        else
            return new Tuple2(elems().head(), new Stack((List)elems().tail()));
    }

    public Stack reverse()
    {
        return new Stack(elems().reverse());
    }

    public Iterator iterator()
    {
        return elems().iterator();
    }

    public String toString()
    {
        return elems().mkString("Stack(", ", ", ")");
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

    public volatile Seq toSeq()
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

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile LinearSeqOptimized tail()
    {
        return tail();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public Stack(List elems)
    {
        this.elems = elems;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        scala.collection.LinearSeqOptimized.class.$init$(this);
    }

    public Stack()
    {
        this(((List) (Nil$.MODULE$)));
    }

    public static final long serialVersionUID = 0x1b6ddea11b32fabeL;
    private final List elems;

    // Unreferenced inner class scala/collection/immutable/Stack$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Stack apply(ArrayBuffer buf)
        {
            return new Stack(buf.toList());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((ArrayBuffer)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
