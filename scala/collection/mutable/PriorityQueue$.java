// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PriorityQueue.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.AbstractIterator;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.OrderedTraversableFactory;
import scala.math.Ordering;
import scala.math.PartialOrdering;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            PriorityQueue, Builder, ResizableArray

public final class PriorityQueue$ extends OrderedTraversableFactory
    implements Serializable
{

    public PriorityQueue newBuilder(Ordering ord)
    {
        return new PriorityQueue(ord);
    }

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return new scala.collection.generic.OrderedTraversableFactory.GenericCanBuildFrom(this, ord);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Builder newBuilder(Ordering ord)
    {
        return newBuilder(ord);
    }

    private PriorityQueue$()
    {
    }

    public static final PriorityQueue$ MODULE$ = this;

    static 
    {
        new PriorityQueue$();
    }

    // Unreferenced inner class scala/collection/mutable/PriorityQueue$$anon$2

/* anonymous class */
    public class anon._cls2 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            return i() < $outer.scala$collection$mutable$PriorityQueue$$resarr().p_size0();
        }

        public Object next()
        {
            Object n = $outer.scala$collection$mutable$PriorityQueue$$resarr().p_array()[i()];
            i_$eq(i() + 1);
            return $outer.scala$collection$mutable$PriorityQueue$$toA(n);
        }

        private int i;
        private final PriorityQueue $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    i = 1;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/PriorityQueue$$anon$1

/* anonymous class */
    public class anon._cls1
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return scala.math.Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return scala.math.Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return scala.math.Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return scala.math.Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return scala.math.Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return scala.math.Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return scala.math.Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return scala.math.Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return scala.math.Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return scala.math.Ordering.class.on(this, f);
        }

        public scala.math.Ordering.Ops mkOrderingOps(Object lhs)
        {
            return scala.math.Ordering.class.mkOrderingOps(this, lhs);
        }

        public int compare(Object x, Object y)
        {
            return $outer.ord().compare(y, x);
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        private final PriorityQueue $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    scala.math.PartialOrdering.class.$init$(this);
                    scala.math.Ordering.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/PriorityQueue$$anon$3

/* anonymous class */
    public class anon._cls3 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            return i() >= 1;
        }

        public Object next()
        {
            Object n = $outer.scala$collection$mutable$PriorityQueue$$resarr().p_array()[i()];
            i_$eq(i() - 1);
            return $outer.scala$collection$mutable$PriorityQueue$$toA(n);
        }

        private int i;
        private final PriorityQueue $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    i = $outer.scala$collection$mutable$PriorityQueue$$resarr().p_size0() - 1;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/PriorityQueue$$anonfun$reverse$1

/* anonymous class */
    public class anonfun.reverse._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final PriorityQueue apply(int i)
        {
            return revq$1.$plus$eq($outer.scala$collection$mutable$PriorityQueue$$resarr().apply(i));
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        public final PriorityQueue $outer;
        public final PriorityQueue revq$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.revq$1 = revq$1;
                    super();
                    return;
                }
            }
    }

}
