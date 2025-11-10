// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedList.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.math.Integral;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, LinearSeq, LinkedListLike, LinkedList$, 
//            Seq, Traversable, Iterable, MutableList

public class LinkedList extends AbstractSeq
    implements scala.collection.mutable.LinearSeq, LinkedListLike, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return LinkedList$.MODULE$.canBuildFrom();
    }

    public static LinkedList empty()
    {
        return LinkedList$.MODULE$.empty();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return LinkedList$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return LinkedList$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return LinkedList$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return LinkedList$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return LinkedList$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return LinkedList$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return LinkedList$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return LinkedList$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return LinkedList$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return LinkedList$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return LinkedList$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return LinkedList$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return LinkedList$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return LinkedList$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return LinkedList$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return LinkedList$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return LinkedList$.MODULE$.empty();
    }

    public Object elem()
    {
        return elem;
    }

    public void elem_$eq(Object x$1)
    {
        elem = x$1;
    }

    public scala.collection.mutable.Seq next()
    {
        return next;
    }

    public void next_$eq(scala.collection.mutable.Seq x$1)
    {
        next = x$1;
    }

    public boolean isEmpty()
    {
        return LinkedListLike.class.isEmpty(this);
    }

    public int length()
    {
        return LinkedListLike.class.length(this);
    }

    public Object head()
    {
        return LinkedListLike.class.head(this);
    }

    public scala.collection.mutable.Seq tail()
    {
        return LinkedListLike.class.tail(this);
    }

    public scala.collection.mutable.Seq append(scala.collection.mutable.Seq that)
    {
        return LinkedListLike.class.append(this, that);
    }

    public void insert(scala.collection.mutable.Seq that)
    {
        LinkedListLike.class.insert(this, that);
    }

    public scala.collection.mutable.Seq drop(int n)
    {
        return LinkedListLike.class.drop(this, n);
    }

    public Object apply(int n)
    {
        return LinkedListLike.class.apply(this, n);
    }

    public void update(int n, Object x)
    {
        LinkedListLike.class.update(this, n, x);
    }

    public Option get(int n)
    {
        return LinkedListLike.class.get(this, n);
    }

    public Iterator iterator()
    {
        return LinkedListLike.class.iterator(this);
    }

    public void foreach(Function1 f)
    {
        LinkedListLike.class.foreach(this, f);
    }

    public scala.collection.mutable.Seq clone()
    {
        return LinkedListLike.class.clone(this);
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
        return LinkedList$.MODULE$;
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

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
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

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object tail()
    {
        return tail();
    }

    public LinkedList()
    {
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        LinkedListLike.class.$init$(this);
        next_$eq(this);
    }

    public LinkedList(Object elem, LinkedList next)
    {
        this();
        if(next != null)
        {
            elem_$eq(elem);
            next_$eq(next);
        }
    }

    public static final long serialVersionUID = 0x9a93e9c60991da51L;
    private Object elem;
    private scala.collection.mutable.Seq next;

    // Unreferenced inner class scala/collection/mutable/LinkedList$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final LinkedList apply(MutableList l)
        {
            return l.toLinkedList();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((MutableList)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
