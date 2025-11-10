// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stack.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.math.Integral;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, Stack$, Seq, Builder, 
//            ListBuffer

public class Stack extends AbstractSeq
    implements Serializable
{
    public static class StackBuilder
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

        public ListBuffer lbuff()
        {
            return lbuff;
        }

        public StackBuilder $plus$eq(Object elem)
        {
            lbuff().$plus$eq(elem);
            return this;
        }

        public void clear()
        {
            lbuff().clear();
        }

        public Stack result()
        {
            return new Stack(lbuff().result());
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

        private final ListBuffer lbuff = new ListBuffer();

        public StackBuilder()
        {
            scala.collection.generic.Growable.class.$init$(this);
            Builder.class.$init$(this);
        }
    }


    public static Stack empty()
    {
        return Stack$.MODULE$.empty();
    }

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

    public List elems()
    {
        return elems;
    }

    public void elems_$eq(List x$1)
    {
        elems = x$1;
    }

    public Stack$ companion()
    {
        return Stack$.MODULE$;
    }

    public boolean isEmpty()
    {
        return elems().isEmpty();
    }

    public int length()
    {
        return elems().length();
    }

    public Object apply(int index)
    {
        return elems().apply(index);
    }

    public void update(int n, Object newelem)
    {
        if(n < 0 || n >= length())
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        } else
        {
            elems_$eq((List)elems().take(n).$plus$plus(elems().drop(n + 1).$colon$colon(newelem), List$.MODULE$.canBuildFrom()));
            return;
        }
    }

    public Stack push(Object elem)
    {
        elems_$eq(elems().$colon$colon(elem));
        return this;
    }

    public Stack push(Object elem1, Object elem2, Seq elems)
    {
        return push(elem1).push(elem2).pushAll(elems);
    }

    public Stack pushAll(TraversableOnce xs)
    {
        xs.seq().foreach(new Serializable() {

            public final Stack apply(Object elem)
            {
                return $outer.push(elem);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final Stack $outer;

            public 
            {
                if(Stack.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stack.this;
                    super();
                    return;
                }
            }
        }
);
        return this;
    }

    public Object top()
    {
        return elems().head();
    }

    public Object pop()
    {
        Object res = elems().head();
        elems_$eq((List)elems().tail());
        return res;
    }

    public void clear()
    {
        elems_$eq(Nil$.MODULE$);
    }

    public Iterator iterator()
    {
        return elems().iterator();
    }

    public List toList()
    {
        return elems();
    }

    public void foreach(Function1 f)
    {
        scala.collection.IterableLike.class.foreach(this, f);
    }

    public Stack clone()
    {
        return new Stack(elems());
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

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile GenericCompanion companion()
    {
        return companion();
    }

    public Stack(List elems)
    {
        this.elems = elems;
        super();
    }

    public Stack()
    {
        this(((List) (Nil$.MODULE$)));
    }

    private List elems;
}
