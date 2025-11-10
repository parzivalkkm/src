// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Deadline.scala

package scala.concurrent.duration;

import scala.*;
import scala.collection.Iterator;
import scala.math.*;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.concurrent.duration:
//            Deadline$, FiniteDuration

public class Deadline
    implements Ordered, Product, Serializable
{
    public static class DeadlineIsOrdered.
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

        public int compare(Deadline a, Deadline b)
        {
            return a.compare(b);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((Deadline)x, (Deadline)y);
        }

        public static final DeadlineIsOrdered. MODULE$ = this;

        static 
        {
            new DeadlineIsOrdered.();
        }

        public DeadlineIsOrdered.()
        {
            scala.math.PartialOrdering.class.$init$(this);
            scala.math.Ordering.class.$init$(this);
        }
    }


    public static Deadline now()
    {
        return Deadline$.MODULE$.now();
    }

    public boolean $less(Object that)
    {
        return scala.math.Ordered.class.$less(this, that);
    }

    public boolean $greater(Object that)
    {
        return scala.math.Ordered.class.$greater(this, that);
    }

    public boolean $less$eq(Object that)
    {
        return scala.math.Ordered.class.$less$eq(this, that);
    }

    public boolean $greater$eq(Object that)
    {
        return scala.math.Ordered.class.$greater$eq(this, that);
    }

    public int compareTo(Object that)
    {
        return scala.math.Ordered.class.compareTo(this, that);
    }

    public FiniteDuration time()
    {
        return time;
    }

    public Deadline $plus(FiniteDuration other)
    {
        return copy(time().$plus(other));
    }

    public Deadline $minus(FiniteDuration other)
    {
        return copy(time().$minus(other));
    }

    public FiniteDuration $minus(Deadline other)
    {
        return time().$minus(other.time());
    }

    public FiniteDuration timeLeft()
    {
        return $minus(Deadline$.MODULE$.now());
    }

    public boolean hasTimeLeft()
    {
        return !isOverdue();
    }

    public boolean isOverdue()
    {
        return time().toNanos() - System.nanoTime() < 0L;
    }

    public int compare(Deadline other)
    {
        return time().compare(other.time());
    }

    public Deadline copy(FiniteDuration time)
    {
        return new Deadline(time);
    }

    public FiniteDuration copy$default$1()
    {
        return time();
    }

    public String productPrefix()
    {
        return "Deadline";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return time();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Deadline;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof Deadline)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        FiniteDuration finiteduration;
        Deadline deadline;
        FiniteDuration finiteduration1;
        deadline = (Deadline)x$1;
        finiteduration1 = time();
        finiteduration1;
        finiteduration1;
        finiteduration = deadline.time();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(finiteduration == null) goto _L8; else goto _L7
_L6:
        finiteduration;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!deadline.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public volatile int compare(Object that)
    {
        return compare((Deadline)that);
    }

    public Deadline(FiniteDuration time)
    {
        this.time = time;
        super();
        scala.math.Ordered.class.$init$(this);
        scala.Product.class.$init$(this);
    }

    private final FiniteDuration time;
}
