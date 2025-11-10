// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleLinkedList.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.math.Integral;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, LinearSeq, DoubleLinkedListLike, DoubleLinkedList$, 
//            Builder, LinkedListLike, Seq, Traversable, 
//            Iterable

public class DoubleLinkedList extends AbstractSeq
    implements scala.collection.mutable.LinearSeq, DoubleLinkedListLike, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return DoubleLinkedList$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return DoubleLinkedList$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return DoubleLinkedList$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return DoubleLinkedList$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return DoubleLinkedList$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return DoubleLinkedList$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return DoubleLinkedList$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return DoubleLinkedList$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return DoubleLinkedList$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return DoubleLinkedList$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return DoubleLinkedList$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return DoubleLinkedList$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return DoubleLinkedList$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return DoubleLinkedList$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return DoubleLinkedList$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return DoubleLinkedList$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return DoubleLinkedList$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return DoubleLinkedList$.MODULE$.empty();
    }

    public scala.collection.mutable.Seq prev()
    {
        return prev;
    }

    public void prev_$eq(scala.collection.mutable.Seq x$1)
    {
        prev = x$1;
    }

    public void scala$collection$mutable$DoubleLinkedListLike$$super$insert(scala.collection.mutable.Seq that)
    {
        LinkedListLike.class.insert(this, that);
    }

    public scala.collection.mutable.Seq append(scala.collection.mutable.Seq that)
    {
        return DoubleLinkedListLike.class.append(this, that);
    }

    public void insert(scala.collection.mutable.Seq that)
    {
        DoubleLinkedListLike.class.insert(this, that);
    }

    public void remove()
    {
        DoubleLinkedListLike.class.remove(this);
    }

    public scala.collection.mutable.Seq drop(int n)
    {
        return DoubleLinkedListLike.class.drop(this, n);
    }

    public scala.collection.mutable.Seq tail()
    {
        return DoubleLinkedListLike.class.tail(this);
    }

    public Object apply(int n)
    {
        return DoubleLinkedListLike.class.apply(this, n);
    }

    public void update(int n, Object x)
    {
        DoubleLinkedListLike.class.update(this, n, x);
    }

    public Option get(int n)
    {
        return DoubleLinkedListLike.class.get(this, n);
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

    public Iterator iterator()
    {
        return LinkedListLike.class.iterator(this);
    }

    public void foreach(Function1 f)
    {
        LinkedListLike.class.foreach(this, f);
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
        return DoubleLinkedList$.MODULE$;
    }

    public DoubleLinkedList clone()
    {
        Builder builder = newBuilder();
        builder.$plus$plus$eq(this);
        return (DoubleLinkedList)builder.result();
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

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile scala.collection.mutable.Seq clone()
    {
        return clone();
    }

    public DoubleLinkedList()
    {
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        LinkedListLike.class.$init$(this);
        DoubleLinkedListLike.class.$init$(this);
        next_$eq(this);
    }

    public DoubleLinkedList(Object elem, DoubleLinkedList next)
    {
        this();
        if(next != null)
        {
            elem_$eq(elem);
            next_$eq(next);
            ((DoubleLinkedListLike)next()).prev_$eq(this);
        }
    }

    public static final long serialVersionUID = 0x8ef72cab0a46bd51L;
    private scala.collection.mutable.Seq prev;
    private Object elem;
    private scala.collection.mutable.Seq next;

    // Unreferenced inner class scala/collection/mutable/DoubleLinkedList$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Builder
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

        private DoubleLinkedList emptyList()
        {
            return new DoubleLinkedList();
        }

        private DoubleLinkedList current()
        {
            return current;
        }

        private void current_$eq(DoubleLinkedList x$1)
        {
            current = x$1;
        }

        public .anon._cls1 $plus$eq(Object elem)
        {
            if(!current().isEmpty()) goto _L2; else goto _L1
_L1:
            current_$eq(new DoubleLinkedList(elem, emptyList()));
            BoxedUnit.UNIT;
              goto _L3
_L2:
            current().append(new DoubleLinkedList(elem, emptyList()));
_L3:
            JVM INSTR pop ;
            return this;
        }

        public void clear()
        {
            current_$eq(emptyList());
        }

        public DoubleLinkedList result()
        {
            return current();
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

        private DoubleLinkedList current;

            public 
            {
                scala.collection.generic.Growable.class.$init$(this);
                Builder.class.$init$(this);
                current = emptyList();
            }
    }

}
