// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListSet.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.Function1;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            Set, ListSet$, Traversable, Iterable

public class ListSet extends AbstractSet
    implements scala.collection.immutable.Set, Serializable
{
    public class Node extends ListSet
    {

        public Object head()
        {
            return head;
        }

        public ListSet scala$collection$immutable$ListSet$$unchecked_outer()
        {
            return scala$collection$immutable$ListSet$Node$$$outer();
        }

        public int size()
        {
            return sizeInternal(this, 0);
        }

        private int sizeInternal(ListSet n, int acc)
        {
            do
            {
                if(n.isEmpty())
                    return acc;
                acc++;
                n = n.scala$collection$immutable$ListSet$$unchecked_outer();
            } while(true);
        }

        public boolean isEmpty()
        {
            return false;
        }

        public boolean contains(Object e)
        {
            return containsInternal(this, e);
        }

        private boolean containsInternal(ListSet n, Object e)
        {
_L7:
            if(!n.isEmpty()) goto _L2; else goto _L1
_L1:
            false;
              goto _L3
_L2:
            Object obj;
            if((obj = n.head()) != e ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, e) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, e) : !obj.equals(e) : true : false) goto _L5; else goto _L4
_L4:
            true;
_L3:
            return;
_L5:
            n = n.scala$collection$immutable$ListSet$$unchecked_outer();
            if(true) goto _L7; else goto _L6
_L6:
        }

        public ListSet $plus(Object e)
        {
            return contains(e) ? this : new Node(e);
        }

        public ListSet $minus(Object e)
        {
            Object obj = head();
            ListSet tail;
            return ((ListSet) ((e != obj ? e != null ? (e instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)e, obj) : (e instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)e, obj) : !e.equals(obj) : true : false) ? (tail = scala$collection$immutable$ListSet$Node$$$outer().$minus(e)). new Node(head()) : scala$collection$immutable$ListSet$Node$$$outer()));
        }

        public ListSet tail()
        {
            return scala$collection$immutable$ListSet$Node$$$outer();
        }

        public ListSet scala$collection$immutable$ListSet$Node$$$outer()
        {
            return $outer;
        }

        public volatile Object tail()
        {
            return tail();
        }

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile Set $plus(Object elem)
        {
            return $plus(elem);
        }

        private final Object head;
        public final ListSet $outer;

        public Node(Object head)
        {
            this.head = head;
            if(ListSet.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ListSet.this;
                super();
                return;
            }
        }
    }

    public static class EmptyListSet. extends ListSet
    {

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final EmptyListSet. MODULE$ = this;

        static 
        {
            new EmptyListSet.();
        }

        public EmptyListSet.()
        {
        }
    }

    public static class ListSetBuilder
        implements Builder
    {

        public void sizeHint(int size)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, size);
        }

        public void sizeHint(TraversableLike coll)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll);
        }

        public void sizeHint(TraversableLike coll, int delta)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
        }

        public void sizeHintBounded(int size, TraversableLike boundingColl)
        {
            scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
        }

        public Builder mapResult(Function1 f)
        {
            return scala.collection.mutable.Builder.class.mapResult(this, f);
        }

        public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
        }

        public Growable $plus$plus$eq(TraversableOnce xs)
        {
            return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
        }

        public ListBuffer elems()
        {
            return elems;
        }

        public HashSet seen()
        {
            return seen;
        }

        public ListSetBuilder $plus$eq(Object x)
        {
            if(!seen().apply(x)) goto _L2; else goto _L1
_L1:
            BoxedUnit.UNIT;
              goto _L3
_L2:
            elems().$plus$eq(x);
            seen().$plus$eq(x);
_L3:
            JVM INSTR pop ;
            return this;
        }

        public void clear()
        {
            elems().clear();
            seen().clear();
        }

        public ListSet result()
        {
            ListSet$ listset$ = ListSet$.MODULE$;
            return (ListSet)scala.collection.generic.TraversableForwarder.class.foldLeft(elems(), EmptyListSet..MODULE., new Serializable() {

                public final ListSet apply(ListSet x$1, Object x$2)
                {
                    return x$1.scala$collection$immutable$ListSet$$unchecked_$plus(x$2);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((ListSet)v1, v2);
                }

                public static final long serialVersionUID = 0L;

            }
);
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

        private final ListBuffer elems;
        private final HashSet seen;

        public ListSetBuilder(ListSet initial)
        {
            scala.collection.generic.Growable.class.$init$(this);
            scala.collection.mutable.Builder.class.$init$(this);
            elems = (ListBuffer)(new ListBuffer()).$plus$plus$eq(initial).reverse();
            seen = (HashSet)(new HashSet()).$plus$plus$eq(initial);
        }

        public ListSetBuilder()
        {
            this(ListSet$.MODULE$.empty());
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return ListSet$.MODULE$.canBuildFrom();
    }

    public static CanBuildFrom setCanBuildFrom()
    {
        return ListSet$.MODULE$.setCanBuildFrom();
    }

    public scala.collection.immutable.Set toSet()
    {
        return Set.class.toSet(this);
    }

    public scala.collection.immutable.Set seq()
    {
        return Set.class.seq(this);
    }

    public Combiner parCombiner()
    {
        return Set.class.parCombiner(this);
    }

    public GenericCompanion companion()
    {
        return ListSet$.MODULE$;
    }

    public int size()
    {
        return 0;
    }

    public boolean isEmpty()
    {
        return true;
    }

    public boolean contains(Object elem)
    {
        return false;
    }

    public ListSet $plus(Object elem)
    {
        return new Node(elem);
    }

    public ListSet $minus(Object elem)
    {
        return this;
    }

    public ListSet $plus$plus(GenTraversableOnce xs)
    {
        return xs.isEmpty() ? this : ((ListSetBuilder)(new ListSetBuilder(this)).$plus$plus$eq(xs.seq())).result();
    }

    public ListSet scala$collection$immutable$ListSet$$unchecked_$plus(Object e)
    {
        return new Node(e);
    }

    public ListSet scala$collection$immutable$ListSet$$unchecked_outer()
    {
        throw new NoSuchElementException("Empty ListSet has no outer pointer");
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private ListSet that()
            {
                return that;
            }

            private void that_$eq(ListSet x$1)
            {
                that = x$1;
            }

            public boolean hasNext()
            {
                return that().nonEmpty();
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Object res;
                res = that().head();
                that_$eq(that().tail());
                res;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private ListSet that;

            public 
            {
                that = ListSet.this;
            }
        }
;
    }

    public Object head()
    {
        throw new NoSuchElementException("Set has no elements");
    }

    public ListSet tail()
    {
        throw new NoSuchElementException("Next of an empty set");
    }

    public String stringPrefix()
    {
        return "ListSet";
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

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToBoolean(apply(v1));
    }

    public volatile Set empty()
    {
        return (Set)empty();
    }

    public volatile Object diff(GenSet that)
    {
        return diff(that);
    }

    public volatile Object union(GenSet that)
    {
        return union(that);
    }

    public volatile GenSeq toSeq()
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

    public volatile Set seq()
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

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Set $plus$plus(GenTraversableOnce elems)
    {
        return $plus$plus(elems);
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Set $plus(Object elem)
    {
        return $plus(elem);
    }

    public ListSet()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Set.class.$init$(this);
    }
}
