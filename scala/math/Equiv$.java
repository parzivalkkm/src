// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equiv.scala

package scala.math;

import java.util.Comparator;
import scala.*;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.math:
//            LowPriorityEquiv, Equiv

public final class Equiv$
    implements LowPriorityEquiv, Serializable
{

    public Equiv universalEquiv()
    {
        return LowPriorityEquiv.class.universalEquiv(this);
    }

    public Equiv reference()
    {
        return new Equiv() {

            public boolean equiv(Object x, Object y)
            {
                return x == y;
            }

        }
;
    }

    public Equiv universal()
    {
        return new Equiv() {

            public boolean equiv(Object x, Object y)
            {
                return x != y ? x != null ? (x instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)x, y) : (x instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)x, y) : !x.equals(y) : true : false;
            }

        }
;
    }

    public Equiv fromComparator(Comparator cmp)
    {
        return new Equiv(cmp) {

            public boolean equiv(Object x, Object y)
            {
                return cmp$1.compare(x, y) == 0;
            }

            private final Comparator cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
            }
        }
;
    }

    public Equiv fromFunction(Function2 cmp)
    {
        return new Equiv(cmp) {

            public boolean equiv(Object x, Object y)
            {
                return BoxesRunTime.unboxToBoolean(cmp$2.apply(x, y));
            }

            private final Function2 cmp$2;

            public 
            {
                this.cmp$2 = cmp$2;
                super();
            }
        }
;
    }

    public Equiv by(Function1 f, Equiv evidence$1)
    {
        Serializable serializable = new Serializable(f, evidence$1) {

            public final boolean apply(Object x, Object y)
            {
                Equiv equiv = evidence$1$1;
                Predef$ predef$ = Predef$.MODULE$;
                return ((Equiv)equiv).equiv(f$1.apply(x), f$1.apply(y));
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToBoolean(apply(v1, v2));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;
            private final Equiv evidence$1$1;

            public 
            {
                this.f$1 = f$1;
                this.evidence$1$1 = evidence$1$1;
                super();
            }
        }
;
        return new anon._cls4(serializable);
    }

    public Equiv apply(Equiv evidence$2)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (Equiv)evidence$2;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Equiv$()
    {
        LowPriorityEquiv.class.$init$(this);
    }

    public static final Equiv$ MODULE$ = this;

    static 
    {
        new Equiv$();
    }
}
