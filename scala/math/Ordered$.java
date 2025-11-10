// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordered.scala

package scala.math;


// Referenced classes of package scala.math:
//            Ordering, Ordered

public final class Ordered$
{

    public Ordered orderingToOrdered(Object x, Ordering ord)
    {
        return new Ordered(x, ord) {

            public boolean $less(Object that)
            {
                return Ordered.class.$less(this, that);
            }

            public boolean $greater(Object that)
            {
                return Ordered.class.$greater(this, that);
            }

            public boolean $less$eq(Object that)
            {
                return Ordered.class.$less$eq(this, that);
            }

            public boolean $greater$eq(Object that)
            {
                return Ordered.class.$greater$eq(this, that);
            }

            public int compareTo(Object that)
            {
                return Ordered.class.compareTo(this, that);
            }

            public int compare(Object that)
            {
                return ord$1.compare(x$1, that);
            }

            private final Object x$1;
            private final Ordering ord$1;

            public 
            {
                this.x$1 = x$1;
                this.ord$1 = ord$1;
                super();
                Ordered.class.$init$(this);
            }
        }
;
    }

    private Ordered$()
    {
    }

    public static final Ordered$ MODULE$ = this;

    static 
    {
        new Ordered$();
    }
}
