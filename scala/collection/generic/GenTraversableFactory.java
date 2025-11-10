// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversableFactory.scala

package scala.collection.generic;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.NumericRange$;
import scala.collection.mutable.Builder;
import scala.math.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.generic:
//            GenericCompanion, CanBuildFrom

public abstract class GenTraversableFactory extends GenericCompanion
{
    public class ReusableCBF extends GenericCanBuildFrom
    {

        public Builder apply()
        {
            return scala$collection$generic$GenTraversableFactory$ReusableCBF$$$outer().newBuilder();
        }

        public GenTraversableFactory scala$collection$generic$GenTraversableFactory$ReusableCBF$$$outer()
        {
            return $outer;
        }

        public ReusableCBF()
        {
        }
    }

    public class GenericCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(GenTraversable from)
        {
            return from.genericBuilder();
        }

        public Builder apply()
        {
            return scala$collection$generic$GenTraversableFactory$GenericCanBuildFrom$$$outer().newBuilder();
        }

        public GenTraversableFactory scala$collection$generic$GenTraversableFactory$GenericCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((GenTraversable)from);
        }

        public final GenTraversableFactory $outer;

        public GenericCanBuildFrom()
        {
            if(GenTraversableFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = GenTraversableFactory.this;
                super();
                return;
            }
        }
    }


    private GenericCanBuildFrom ReusableCBF$lzycompute()
    {
        GenTraversableFactory gentraversablefactory = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            ReusableCBF = new ReusableCBF();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return ReusableCBF;
        gentraversablefactory;
        JVM INSTR monitorexit ;
        throw ;
    }

    public GenericCanBuildFrom ReusableCBF()
    {
        return bitmap$0 ? ReusableCBF : ReusableCBF$lzycompute();
    }

    public GenTraversable concat(Seq xss)
    {
        Builder b = newBuilder();
        if(xss.forall(new Serializable() {

        public final boolean apply(Traversable x$1)
        {
            return x$1 instanceof IndexedSeq;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Traversable)v1));
        }

        public static final long serialVersionUID = 0L;

    }
))
            b.sizeHint(BoxesRunTime.unboxToInt(((TraversableOnce)xss.map(new Serializable() {

                public final int apply(Traversable x$2)
                {
                    return x$2.size();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((Traversable)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom())).sum(scala.math.Numeric.IntIsIntegral..MODULE$)));
        xss.seq().foreach(new Serializable(b) {

            public final Builder apply(Traversable xs)
            {
                return (Builder)b$1.$plus$plus$eq(xs);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Traversable)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Builder b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
        }
);
        return (GenTraversable)b.result();
    }

    public GenTraversable fill(int n, Function0 elem)
    {
        Builder b = newBuilder();
        b.sizeHint(n);
        for(int i = 0; i < n; i++)
            b.$plus$eq(elem.apply());

        return (GenTraversable)b.result();
    }

    public GenTraversable fill(int n1, int n2, Function0 elem)
    {
        return tabulate(n1, new Serializable(n2, elem) {

            public final GenTraversable apply(int x$3)
            {
                return $outer.fill(n2$4, elem$4);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$4;
            private final Function0 elem$4;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$4 = n2$4;
                    this.elem$4 = elem$4;
                    super();
                    return;
                }
            }
        }
);
    }

    public GenTraversable fill(int n1, int n2, int n3, Function0 elem)
    {
        return tabulate(n1, new Serializable(n2, n3, elem) {

            public final GenTraversable apply(int x$4)
            {
                return $outer.fill(n2$3, n3$3, elem$3);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$3;
            private final int n3$3;
            private final Function0 elem$3;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$3 = n2$3;
                    this.n3$3 = n3$3;
                    this.elem$3 = elem$3;
                    super();
                    return;
                }
            }
        }
);
    }

    public GenTraversable fill(int n1, int n2, int n3, int n4, Function0 elem)
    {
        return tabulate(n1, new Serializable(n2, n3, n4, elem) {

            public final GenTraversable apply(int x$5)
            {
                return $outer.fill(n2$2, n3$2, n4$2, elem$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$2;
            private final int n3$2;
            private final int n4$2;
            private final Function0 elem$2;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$2 = n2$2;
                    this.n3$2 = n3$2;
                    this.n4$2 = n4$2;
                    this.elem$2 = elem$2;
                    super();
                    return;
                }
            }
        }
);
    }

    public GenTraversable fill(int n1, int n2, int n3, int n4, int n5, Function0 elem)
    {
        return tabulate(n1, new Serializable(n2, n3, n4, n5, elem) {

            public final GenTraversable apply(int x$6)
            {
                return $outer.fill(n2$1, n3$1, n4$1, n5$1, elem$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$1;
            private final int n3$1;
            private final int n4$1;
            private final int n5$1;
            private final Function0 elem$1;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$1 = n2$1;
                    this.n3$1 = n3$1;
                    this.n4$1 = n4$1;
                    this.n5$1 = n5$1;
                    this.elem$1 = elem$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public GenTraversable tabulate(int n, Function1 f)
    {
        Builder b = newBuilder();
        b.sizeHint(n);
        for(int i = 0; i < n; i++)
            b.$plus$eq(f.apply(BoxesRunTime.boxToInteger(i)));

        return (GenTraversable)b.result();
    }

    public GenTraversable tabulate(int n1, int n2, Function2 f)
    {
        return tabulate(n1, ((Function1) (new Serializable(n2, f) {

            public final GenTraversable apply(int i1)
            {
                return $outer.tabulate(n2$8, new Serializable(i1) {

                    public final Object apply(int x$7)
                    {
                        return $outer._fld4.apply(BoxesRunTime.boxToInteger(i1$1), BoxesRunTime.boxToInteger(x$7));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.tabulate._cls1 $outer;
                    private final int i1$1;

                    public 
                    {
                        if(.anonfun.tabulate._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.tabulate._cls1.this;
                            this.i1$1 = i1$1;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$8;
            public final Function2 f$4;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$8 = n2$8;
                    this.f$4 = f$4;
                    super();
                    return;
                }
            }
        }
)));
    }

    public GenTraversable tabulate(int n1, int n2, int n3, Function3 f)
    {
        return tabulate(n1, ((Function1) (new Serializable(n2, n3, f) {

            public final GenTraversable apply(int i1)
            {
                return $outer.tabulate(n2$7, n3$6, new Serializable(i1) {

                    public final Object apply(int x$8, int x$9)
                    {
                        return $outer._fld3.apply(BoxesRunTime.boxToInteger(i1$2), BoxesRunTime.boxToInteger(x$8), BoxesRunTime.boxToInteger(x$9));
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.tabulate._cls2 $outer;
                    private final int i1$2;

                    public 
                    {
                        if(.anonfun.tabulate._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.tabulate._cls2.this;
                            this.i1$2 = i1$2;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$7;
            private final int n3$6;
            public final Function3 f$3;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$7 = n2$7;
                    this.n3$6 = n3$6;
                    this.f$3 = f$3;
                    super();
                    return;
                }
            }
        }
)));
    }

    public GenTraversable tabulate(int n1, int n2, int n3, int n4, Function4 f)
    {
        return tabulate(n1, ((Function1) (new Serializable(n2, n3, n4, f) {

            public final GenTraversable apply(int i1)
            {
                return $outer.tabulate(n2$6, n3$5, n4$4, new Serializable(i1) {

                    public final Object apply(int x$10, int x$11, int x$12)
                    {
                        return $outer._fld2.apply(BoxesRunTime.boxToInteger(i1$3), BoxesRunTime.boxToInteger(x$10), BoxesRunTime.boxToInteger(x$11), BoxesRunTime.boxToInteger(x$12));
                    }

                    public final volatile Object apply(Object v1, Object v2, Object v3)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.tabulate._cls3 $outer;
                    private final int i1$3;

                    public 
                    {
                        if(.anonfun.tabulate._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.tabulate._cls3.this;
                            this.i1$3 = i1$3;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$6;
            private final int n3$5;
            private final int n4$4;
            public final Function4 f$2;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$6 = n2$6;
                    this.n3$5 = n3$5;
                    this.n4$4 = n4$4;
                    this.f$2 = f$2;
                    super();
                    return;
                }
            }
        }
)));
    }

    public GenTraversable tabulate(int n1, int n2, int n3, int n4, int n5, Function5 f)
    {
        return tabulate(n1, ((Function1) (new Serializable(n2, n3, n4, n5, f) {

            public final GenTraversable apply(int i1)
            {
                return $outer.tabulate(n2$5, n3$4, n4$3, n5$2, new Serializable(i1) {

                    public final Object apply(int x$13, int x$14, int x$15, int x$16)
                    {
                        return $outer._fld1.apply(BoxesRunTime.boxToInteger(i1$4), BoxesRunTime.boxToInteger(x$13), BoxesRunTime.boxToInteger(x$14), BoxesRunTime.boxToInteger(x$15), BoxesRunTime.boxToInteger(x$16));
                    }

                    public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3), BoxesRunTime.unboxToInt(v4));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.tabulate._cls4 $outer;
                    private final int i1$4;

                    public 
                    {
                        if(.anonfun.tabulate._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.tabulate._cls4.this;
                            this.i1$4 = i1$4;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final GenTraversableFactory $outer;
            private final int n2$5;
            private final int n3$4;
            private final int n4$3;
            private final int n5$2;
            public final Function5 f$1;

            public 
            {
                if(GenTraversableFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenTraversableFactory.this;
                    this.n2$5 = n2$5;
                    this.n3$4 = n3$4;
                    this.n4$3 = n4$3;
                    this.n5$2 = n5$2;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
        }
)));
    }

    public GenTraversable range(Object start, Object end, Integral evidence$1)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return range(start, end, ((Numeric)evidence$1).one(), evidence$1);
    }

    public GenTraversable range(Object start, Object end, Object step, Integral evidence$2)
    {
        Predef$ predef$ = Predef$.MODULE$;
        Integral num = (Integral)evidence$2;
        Object obj = num.zero();
        if(step != obj ? step != null ? (step instanceof Number) ? BoxesRunTime.equalsNumObject((Number)step, obj) : (step instanceof Character) ? BoxesRunTime.equalsCharObject((Character)step, obj) : step.equals(obj) : false : true)
            throw new IllegalArgumentException("zero step");
        Builder b = newBuilder();
        b.sizeHint(NumericRange$.MODULE$.count(start, end, step, false, evidence$2));
        Object i = start;
        while(num.mkOrderingOps(step).$less(num.zero()) ? !num.mkOrderingOps(end).$less(i) : !num.mkOrderingOps(i).$less(end)) 
        {
            b.$plus$eq(i);
            i = num.mkNumericOps(i).$plus(step);
        }
        return (GenTraversable)b.result();
    }

    public GenTraversable iterate(Object start, int len, Function1 f)
    {
        Builder b = newBuilder();
        if(len > 0)
        {
            b.sizeHint(len);
            Object acc = start;
            int i = 1;
            b.$plus$eq(start);
            while(i < len) 
            {
                acc = f.apply(acc);
                i++;
                b.$plus$eq(acc);
            }
        }
        return (GenTraversable)b.result();
    }

    public GenTraversableFactory()
    {
    }

    private GenericCanBuildFrom ReusableCBF;
    private volatile boolean bitmap$0;
}
