// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordering.scala

package scala.math;

import java.util.Comparator;
import scala.*;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.math:
//            LowPriorityOrderingImplicits, Ordering, PartialOrdering

public final class Ordering$
    implements LowPriorityOrderingImplicits, Serializable
{

    public Ordering ordered(Function1 evidence$1)
    {
        return LowPriorityOrderingImplicits.class.ordered(this, evidence$1);
    }

    public Ordering comparatorToOrdering(Comparator cmp)
    {
        return LowPriorityOrderingImplicits.class.comparatorToOrdering(this, cmp);
    }

    public Ordering apply(Ordering ord)
    {
        return ord;
    }

    public Ordering fromLessThan(Function2 cmp)
    {
        return new Ordering(cmp) {

            public Some tryCompare(Object x, Object y)
            {
                return Ordering.class.tryCompare(this, x, y);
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
                return BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y)) ? -1 : ((int) (BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x)) ? 1 : 0));
            }

            public boolean lt(Object x, Object y)
            {
                return BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y));
            }

            public boolean gt(Object x, Object y)
            {
                return BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x));
            }

            public boolean gteq(Object x, Object y)
            {
                return !BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y));
            }

            public boolean lteq(Object x, Object y)
            {
                return !BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x));
            }

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
            }

            private final Function2 cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering by(Function1 f, Ordering ord)
    {
        Serializable serializable = new Serializable(f, ord) {

            public final boolean apply(Object x, Object y)
            {
                return ord$3.lt(f$1.apply(x), f$1.apply(y));
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToBoolean(apply(v1, v2));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;
            private final Ordering ord$3;

            public 
            {
                this.f$1 = f$1;
                this.ord$3 = ord$3;
                super();
            }
        }
;
        return new anon._cls9(serializable);
    }

    public Ordering Option(final Ordering ord)
    {
        return new Ordering.OptionOrdering() {

            public int compare(Option x, Option y)
            {
                return Ordering.OptionOrdering.class.compare(this, x, y);
            }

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

            public Ordering optionOrdering()
            {
                return optionOrdering;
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
                return compare((Option)x, (Option)y);
            }

            private final Ordering optionOrdering;

            public 
            {
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
                Ordering.OptionOrdering.class.$init$(this);
                optionOrdering = ord$2;
            }
        }
;
    }

    public Ordering Iterable(Ordering ord)
    {
        return new Ordering(ord) {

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

            public int compare(Iterable x, Iterable y)
            {
                Iterator xe = x.iterator();
                Iterator ye;
                for(ye = y.iterator(); xe.hasNext() && ye.hasNext();)
                {
                    int res = ord$1.compare(xe.next(), ye.next());
                    if(res != 0)
                        return res;
                }

                return Ordering.Boolean..MODULE$.compare(xe.hasNext(), ye.hasNext());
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
                return compare((Iterable)x, (Iterable)y);
            }

            private final Ordering ord$1;

            public 
            {
                this.ord$1 = ord$1;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple2(Ordering ord1, Ordering ord2)
    {
        return new Ordering(ord1, ord2) {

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

            public int compare(Tuple2 x, Tuple2 y)
            {
                int compare1 = ord1$8.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$8.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                else
                    return 0;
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
                return compare((Tuple2)x, (Tuple2)y);
            }

            private final Ordering ord1$8;
            private final Ordering ord2$8;

            public 
            {
                this.ord1$8 = ord1$8;
                this.ord2$8 = ord2$8;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple3(Ordering ord1, Ordering ord2, Ordering ord3)
    {
        return new Ordering(ord1, ord2, ord3) {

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

            public int compare(Tuple3 x, Tuple3 y)
            {
                int compare1 = ord1$7.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$7.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$7.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                else
                    return 0;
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
                return compare((Tuple3)x, (Tuple3)y);
            }

            private final Ordering ord1$7;
            private final Ordering ord2$7;
            private final Ordering ord3$7;

            public 
            {
                this.ord1$7 = ord1$7;
                this.ord2$7 = ord2$7;
                this.ord3$7 = ord3$7;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple4(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4)
    {
        return new Ordering(ord1, ord2, ord3, ord4) {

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

            public int compare(Tuple4 x, Tuple4 y)
            {
                int compare1 = ord1$6.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$6.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$6.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$6.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                else
                    return 0;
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
                return compare((Tuple4)x, (Tuple4)y);
            }

            private final Ordering ord1$6;
            private final Ordering ord2$6;
            private final Ordering ord3$6;
            private final Ordering ord4$6;

            public 
            {
                this.ord1$6 = ord1$6;
                this.ord2$6 = ord2$6;
                this.ord3$6 = ord3$6;
                this.ord4$6 = ord4$6;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple5(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4, Ordering ord5)
    {
        return new Ordering(ord1, ord2, ord3, ord4, ord5) {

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

            public int compare(Tuple5 x, Tuple5 y)
            {
                int compare1 = ord1$5.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$5.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$5.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$5.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                int compare5 = ord5$5.compare(x._5(), y._5());
                if(compare5 != 0)
                    return compare5;
                else
                    return 0;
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
                return compare((Tuple5)x, (Tuple5)y);
            }

            private final Ordering ord1$5;
            private final Ordering ord2$5;
            private final Ordering ord3$5;
            private final Ordering ord4$5;
            private final Ordering ord5$5;

            public 
            {
                this.ord1$5 = ord1$5;
                this.ord2$5 = ord2$5;
                this.ord3$5 = ord3$5;
                this.ord4$5 = ord4$5;
                this.ord5$5 = ord5$5;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple6(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4, Ordering ord5, Ordering ord6)
    {
        return new Ordering(ord1, ord2, ord3, ord4, ord5, ord6) {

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

            public int compare(Tuple6 x, Tuple6 y)
            {
                int compare1 = ord1$4.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$4.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$4.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$4.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                int compare5 = ord5$4.compare(x._5(), y._5());
                if(compare5 != 0)
                    return compare5;
                int compare6 = ord6$4.compare(x._6(), y._6());
                if(compare6 != 0)
                    return compare6;
                else
                    return 0;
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
                return compare((Tuple6)x, (Tuple6)y);
            }

            private final Ordering ord1$4;
            private final Ordering ord2$4;
            private final Ordering ord3$4;
            private final Ordering ord4$4;
            private final Ordering ord5$4;
            private final Ordering ord6$4;

            public 
            {
                this.ord1$4 = ord1$4;
                this.ord2$4 = ord2$4;
                this.ord3$4 = ord3$4;
                this.ord4$4 = ord4$4;
                this.ord5$4 = ord5$4;
                this.ord6$4 = ord6$4;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple7(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4, Ordering ord5, Ordering ord6, Ordering ord7)
    {
        return new Ordering(ord1, ord2, ord3, ord4, ord5, ord6, ord7) {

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

            public int compare(Tuple7 x, Tuple7 y)
            {
                int compare1 = ord1$3.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$3.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$3.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$3.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                int compare5 = ord5$3.compare(x._5(), y._5());
                if(compare5 != 0)
                    return compare5;
                int compare6 = ord6$3.compare(x._6(), y._6());
                if(compare6 != 0)
                    return compare6;
                int compare7 = ord7$3.compare(x._7(), y._7());
                if(compare7 != 0)
                    return compare7;
                else
                    return 0;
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
                return compare((Tuple7)x, (Tuple7)y);
            }

            private final Ordering ord1$3;
            private final Ordering ord2$3;
            private final Ordering ord3$3;
            private final Ordering ord4$3;
            private final Ordering ord5$3;
            private final Ordering ord6$3;
            private final Ordering ord7$3;

            public 
            {
                this.ord1$3 = ord1$3;
                this.ord2$3 = ord2$3;
                this.ord3$3 = ord3$3;
                this.ord4$3 = ord4$3;
                this.ord5$3 = ord5$3;
                this.ord6$3 = ord6$3;
                this.ord7$3 = ord7$3;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple8(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4, Ordering ord5, Ordering ord6, Ordering ord7, 
            Ordering ord8)
    {
        return new Ordering(ord1, ord2, ord3, ord4, ord5, ord6, ord7, ord8) {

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

            public int compare(Tuple8 x, Tuple8 y)
            {
                int compare1 = ord1$2.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$2.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$2.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$2.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                int compare5 = ord5$2.compare(x._5(), y._5());
                if(compare5 != 0)
                    return compare5;
                int compare6 = ord6$2.compare(x._6(), y._6());
                if(compare6 != 0)
                    return compare6;
                int compare7 = ord7$2.compare(x._7(), y._7());
                if(compare7 != 0)
                    return compare7;
                int compare8 = ord8$2.compare(x._8(), y._8());
                if(compare8 != 0)
                    return compare8;
                else
                    return 0;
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
                return compare((Tuple8)x, (Tuple8)y);
            }

            private final Ordering ord1$2;
            private final Ordering ord2$2;
            private final Ordering ord3$2;
            private final Ordering ord4$2;
            private final Ordering ord5$2;
            private final Ordering ord6$2;
            private final Ordering ord7$2;
            private final Ordering ord8$2;

            public 
            {
                this.ord1$2 = ord1$2;
                this.ord2$2 = ord2$2;
                this.ord3$2 = ord3$2;
                this.ord4$2 = ord4$2;
                this.ord5$2 = ord5$2;
                this.ord6$2 = ord6$2;
                this.ord7$2 = ord7$2;
                this.ord8$2 = ord8$2;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    public Ordering Tuple9(Ordering ord1, Ordering ord2, Ordering ord3, Ordering ord4, Ordering ord5, Ordering ord6, Ordering ord7, 
            Ordering ord8, Ordering ord9)
    {
        return new Ordering(ord1, ord2, ord3, ord4, ord5, ord6, ord7, ord8, ord9) {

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

            public int compare(Tuple9 x, Tuple9 y)
            {
                int compare1 = ord1$1.compare(x._1(), y._1());
                if(compare1 != 0)
                    return compare1;
                int compare2 = ord2$1.compare(x._2(), y._2());
                if(compare2 != 0)
                    return compare2;
                int compare3 = ord3$1.compare(x._3(), y._3());
                if(compare3 != 0)
                    return compare3;
                int compare4 = ord4$1.compare(x._4(), y._4());
                if(compare4 != 0)
                    return compare4;
                int compare5 = ord5$1.compare(x._5(), y._5());
                if(compare5 != 0)
                    return compare5;
                int compare6 = ord6$1.compare(x._6(), y._6());
                if(compare6 != 0)
                    return compare6;
                int compare7 = ord7$1.compare(x._7(), y._7());
                if(compare7 != 0)
                    return compare7;
                int compare8 = ord8$1.compare(x._8(), y._8());
                if(compare8 != 0)
                    return compare8;
                int compare9 = ord9$1.compare(x._9(), y._9());
                if(compare9 != 0)
                    return compare9;
                else
                    return 0;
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
                return compare((Tuple9)x, (Tuple9)y);
            }

            private final Ordering ord1$1;
            private final Ordering ord2$1;
            private final Ordering ord3$1;
            private final Ordering ord4$1;
            private final Ordering ord5$1;
            private final Ordering ord6$1;
            private final Ordering ord7$1;
            private final Ordering ord8$1;
            private final Ordering ord9$1;

            public 
            {
                this.ord1$1 = ord1$1;
                this.ord2$1 = ord2$1;
                this.ord3$1 = ord3$1;
                this.ord4$1 = ord4$1;
                this.ord5$1 = ord5$1;
                this.ord6$1 = ord6$1;
                this.ord7$1 = ord7$1;
                this.ord8$1 = ord8$1;
                this.ord9$1 = ord9$1;
                super();
                PartialOrdering.class.$init$(this);
                Ordering.class.$init$(this);
            }
        }
;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Ordering$()
    {
        LowPriorityOrderingImplicits.class.$init$(this);
    }

    public static final Ordering$ MODULE$ = this;

    static 
    {
        new Ordering$();
    }

    // Unreferenced inner class scala/math/Ordering$$anon$4

/* anonymous class */
    public class anon._cls4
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

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        public Ordering reverse()
        {
            return $outer;
        }

        public int compare(Object x, Object y)
        {
            return $outer.compare(y, x);
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        private final Ordering $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    PartialOrdering.class.$init$(this);
                    Ordering.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$5

/* anonymous class */
    public class anon._cls5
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
            return $outer.compare(f$2.apply(x), f$2.apply(y));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        private final Ordering $outer;
        private final Function1 f$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$2 = f$2;
                    super();
                    PartialOrdering.class.$init$(this);
                    Ordering.class.$init$(this);
                    return;
                }
            }
    }

}
