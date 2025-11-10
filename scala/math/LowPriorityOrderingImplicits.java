// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordering.scala

package scala.math;

import java.util.Comparator;
import scala.*;

// Referenced classes of package scala.math:
//            Ordering, PartialOrdering

public interface LowPriorityOrderingImplicits
{

    public abstract Ordering ordered(Function1 function1);

    public abstract Ordering comparatorToOrdering(Comparator comparator);

    // Unreferenced inner class scala/math/LowPriorityOrderingImplicits$$anon$6

/* anonymous class */
    public class .anon._cls6
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        public int compare(Object x, Object y)
        {
            return ((Comparable)evidence$1$1.apply(x)).compareTo(y);
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        private final Function1 evidence$1$1;

            public 
            {
                this.evidence$1$1 = evidence$1$1;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/math/LowPriorityOrderingImplicits$$anon$7

/* anonymous class */
    public class .anon._cls7
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        public int compare(Object x, Object y)
        {
            return cmp$2.compare(x, y);
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        private final Comparator cmp$2;

            public 
            {
                this.cmp$2 = cmp$2;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
    }

}
