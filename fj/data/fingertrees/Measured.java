// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Measured.java

package fj.data.fingertrees;

import fj.F;
import fj.Monoid;

// Referenced classes of package fj.data.fingertrees:
//            Digit, Node

public final class Measured
{

    private Measured(Monoid m, F measure)
    {
        this.m = m;
        this.measure = measure;
    }

    public static Measured measured(Monoid m, F measure)
    {
        return new Measured(m, measure);
    }

    public Monoid monoid()
    {
        return m;
    }

    public F measure()
    {
        return measure;
    }

    public Object measure(Object a)
    {
        return measure.f(a);
    }

    public Object sum(Object a, Object b)
    {
        return m.sum(a, b);
    }

    public Object zero()
    {
        return m.zero();
    }

    public Measured nodeMeasured()
    {
        return new Measured(m, new F() {

            public Object f(Node node)
            {
                return node.measure();
            }

            public volatile Object f(Object obj)
            {
                return f((Node)obj);
            }

            final Measured this$0;

            
            {
                this.this$0 = Measured.this;
                super();
            }
        }
);
    }

    public Measured digitMeasured()
    {
        return new Measured(m, new F() {

            public Object f(Digit d)
            {
                return d.measure();
            }

            public volatile Object f(Object obj)
            {
                return f((Digit)obj);
            }

            final Measured this$0;

            
            {
                this.this$0 = Measured.this;
                super();
            }
        }
);
    }

    private final Monoid m;
    private final F measure;
}
