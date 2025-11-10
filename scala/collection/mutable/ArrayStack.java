// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayStack.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.math.Integral;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.sys.package$;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, Builder, ArrayStack$, Seq

public class ArrayStack extends AbstractSeq
    implements Builder, Serializable
{

    public static ArrayStack empty()
    {
        return ArrayStack$.MODULE$.empty();
    }

    public static CanBuildFrom canBuildFrom()
    {
        return ArrayStack$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return ArrayStack$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return ArrayStack$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return ArrayStack$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return ArrayStack$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return ArrayStack$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return ArrayStack$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return ArrayStack$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return ArrayStack$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return ArrayStack$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return ArrayStack$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return ArrayStack$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return ArrayStack$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return ArrayStack$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return ArrayStack$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return ArrayStack$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return ArrayStack$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return ArrayStack$.MODULE$.empty();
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

    public Object[] scala$collection$mutable$ArrayStack$$table()
    {
        return scala$collection$mutable$ArrayStack$$table;
    }

    private void scala$collection$mutable$ArrayStack$$table_$eq(Object x$1[])
    {
        scala$collection$mutable$ArrayStack$$table = x$1;
    }

    public int scala$collection$mutable$ArrayStack$$index()
    {
        return scala$collection$mutable$ArrayStack$$index;
    }

    private void scala$collection$mutable$ArrayStack$$index_$eq(int x$1)
    {
        scala$collection$mutable$ArrayStack$$index = x$1;
    }

    public Object apply(int n)
    {
        return scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index() - 1 - n];
    }

    public int length()
    {
        return scala$collection$mutable$ArrayStack$$index();
    }

    public ArrayStack$ companion()
    {
        return ArrayStack$.MODULE$;
    }

    public void update(int n, Object newelem)
    {
        scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index() - 1 - n] = newelem;
    }

    public void push(Object x)
    {
        if(scala$collection$mutable$ArrayStack$$index() == scala$collection$mutable$ArrayStack$$table().length)
            scala$collection$mutable$ArrayStack$$table_$eq(ArrayStack$.MODULE$.growArray(scala$collection$mutable$ArrayStack$$table()));
        scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index()] = x;
        scala$collection$mutable$ArrayStack$$index_$eq(scala$collection$mutable$ArrayStack$$index() + 1);
    }

    public Object pop()
    {
        if(scala$collection$mutable$ArrayStack$$index() == 0)
        {
            throw package$.MODULE$.error("Stack empty");
        } else
        {
            scala$collection$mutable$ArrayStack$$index_$eq(scala$collection$mutable$ArrayStack$$index() - 1);
            Object x = scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index()];
            scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index()] = null;
            return x;
        }
    }

    public Object top()
    {
        return scala$collection$mutable$ArrayStack$$table()[scala$collection$mutable$ArrayStack$$index() - 1];
    }

    public void dup()
    {
        push(top());
    }

    public void clear()
    {
        scala$collection$mutable$ArrayStack$$index_$eq(0);
        scala$collection$mutable$ArrayStack$$table_$eq(new Object[1]);
    }

    public void drain(Function1 f)
    {
        do
        {
            if(isEmpty())
                return;
            f.apply(pop());
        } while(true);
    }

    public ArrayStack $plus$plus$eq(TraversableOnce xs)
    {
        xs.seq().foreach(new Serializable() {

            public final ArrayStack apply(Object x)
            {
                return $outer.$plus$eq(x);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final ArrayStack $outer;

            public 
            {
                if(ArrayStack.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ArrayStack.this;
                    super();
                    return;
                }
            }
        }
);
        return this;
    }

    public ArrayStack $plus$eq(Object x)
    {
        push(x);
        return this;
    }

    public ArrayStack result()
    {
        reverseTable();
        return this;
    }

    private void reverseTable()
    {
        int i = 0;
        for(int until = scala$collection$mutable$ArrayStack$$index() / 2; i < until; i++)
        {
            int revi = scala$collection$mutable$ArrayStack$$index() - i - 1;
            Object tmp = scala$collection$mutable$ArrayStack$$table()[i];
            scala$collection$mutable$ArrayStack$$table()[i] = scala$collection$mutable$ArrayStack$$table()[revi];
            scala$collection$mutable$ArrayStack$$table()[revi] = tmp;
        }

    }

    public void combine(Function2 f)
    {
        push(f.apply(pop(), pop()));
    }

    public void reduceWith(Function2 f)
    {
        for(; size() > 1; combine(f));
    }

    public int size()
    {
        return scala$collection$mutable$ArrayStack$$index();
    }

    public Object preserving(Function0 action)
    {
        int oldIndex;
        Object oldTable[];
        oldIndex = scala$collection$mutable$ArrayStack$$index();
        oldTable = ArrayStack$.MODULE$.clone(scala$collection$mutable$ArrayStack$$table());
        scala$collection$mutable$ArrayStack$$index_$eq(oldIndex);
        scala$collection$mutable$ArrayStack$$table_$eq(oldTable);
        return action.apply();
        Exception exception;
        exception;
        scala$collection$mutable$ArrayStack$$index_$eq(oldIndex);
        scala$collection$mutable$ArrayStack$$table_$eq(oldTable);
        throw exception;
    }

    public boolean isEmpty()
    {
        return scala$collection$mutable$ArrayStack$$index() == 0;
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private int currentIndex()
            {
                return currentIndex;
            }

            private void currentIndex_$eq(int x$1)
            {
                currentIndex = x$1;
            }

            public boolean hasNext()
            {
                return currentIndex() > 0;
            }

            public Object next()
            {
                currentIndex_$eq(currentIndex() - 1);
                return $outer.scala$collection$mutable$ArrayStack$$table()[currentIndex()];
            }

            private int currentIndex;
            private final ArrayStack $outer;

            public 
            {
                if(ArrayStack.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ArrayStack.this;
                    super();
                    currentIndex = scala$collection$mutable$ArrayStack$$index();
                    return;
                }
            }
        }
;
    }

    public void foreach(Function1 f)
    {
        for(int currentIndex = scala$collection$mutable$ArrayStack$$index(); currentIndex > 0;)
        {
            currentIndex--;
            f.apply(scala$collection$mutable$ArrayStack$$table()[currentIndex]);
        }

    }

    public ArrayStack clone()
    {
        return new ArrayStack(ArrayStack$.MODULE$.clone(scala$collection$mutable$ArrayStack$$table()), scala$collection$mutable$ArrayStack$$index());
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

    public volatile Seq seq()
    {
        return seq();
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

    public volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public volatile GenericCompanion companion()
    {
        return companion();
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public ArrayStack(Object table[], int index)
    {
        scala$collection$mutable$ArrayStack$$table = table;
        scala$collection$mutable$ArrayStack$$index = index;
        super();
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
    }

    public ArrayStack()
    {
        this(new Object[1], 0);
    }

    public static final long serialVersionUID = 0x76ddc576dc9cb05eL;
    private Object scala$collection$mutable$ArrayStack$$table[];
    private int scala$collection$mutable$ArrayStack$$index;

    // Unreferenced inner class scala/collection/mutable/ArrayStack$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x$1)
        {
            return x$1;
        }

        public static final long serialVersionUID = 0L;

    }

}
