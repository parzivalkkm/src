// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HPre.java

package fj.data.hlist;

import fj.F;
import fj.Show;

public final class HPre
{
    public static final class HAdd
    {

        public HNat sum()
        {
            return sum;
        }

        public static HAdd add(HZero a, HSucc b)
        {
            return new HAdd(b);
        }

        public static HAdd add(HSucc a, HZero b)
        {
            return new HAdd(a);
        }

        public static HAdd add(HSucc a, HSucc b, HAdd h)
        {
            return new HAdd(HNat.hSucc(h.sum()));
        }

        private final HNat sum;

        private HAdd(HNat sum)
        {
            this.sum = sum;
        }
    }

    public static final class HEq
    {

        public HBool v()
        {
            return v;
        }

        public static HEq eq(HZero a, HZero b)
        {
            return new HEq(HPre.hTrue());
        }

        public static HEq eq(HZero a, HSucc b)
        {
            return new HEq(HPre.hFalse());
        }

        public static HEq eq(HSucc a, HZero b)
        {
            return new HEq(HPre.hFalse());
        }

        public static HEq eq(HSucc a, HSucc b, HEq e)
        {
            return new HEq(e.v());
        }

        private final HBool v;

        private HEq(HBool v)
        {
            this.v = v;
        }
    }

    public static final class HSucc extends HNat
    {

        public Show show()
        {
            return Show.showS(new F() {

                public String f(HSucc s)
                {
                    return (new StringBuilder()).append("HSucc (").append(s.show().showS(s)).append(')').toString();
                }

                public volatile Object f(Object obj)
                {
                    return f((HSucc)obj);
                }

                final HSucc this$0;

                
                {
                    this.this$0 = HSucc.this;
                    super();
                }
            }
);
        }

        public Integer toInteger()
        {
            return Integer.valueOf(1 + pred.toInteger().intValue());
        }

        private final HNat pred;


        private HSucc(HNat n)
        {
            pred = n;
        }

    }

    public static final class HZero extends HNat
    {

        public Show show()
        {
            return Show.showS(new F() {

                public String f(HZero hZero)
                {
                    return "HZero";
                }

                public volatile Object f(Object obj)
                {
                    return f((HZero)obj);
                }

                final HZero this$0;

                
                {
                    this.this$0 = HZero.this;
                    super();
                }
            }
);
        }

        public Integer toInteger()
        {
            return Integer.valueOf(0);
        }

        private HZero()
        {
        }

    }

    public static abstract class HNat
    {

        public abstract Show show();

        public abstract Integer toInteger();

        public static HZero hZero()
        {
            return new HZero();
        }

        public static HSucc hSucc(HNat n)
        {
            return new HSucc(n);
        }

        public static HNat hPred(HSucc n)
        {
            return n.pred;
        }

        public HNat()
        {
        }
    }

    public static final class HCond
    {

        public Object v()
        {
            return z;
        }

        public static HCond hCond(HFalse t, Object x, Object y)
        {
            return new HCond(y);
        }

        public static HCond hCond(HTrue t, Object x, Object y)
        {
            return new HCond(x);
        }

        private final Object z;

        private HCond(Object z)
        {
            this.z = z;
        }
    }

    public static final class HOr
    {

        public HBool v()
        {
            return v;
        }

        public static HOr hOr(HFalse a, HFalse b)
        {
            return new HOr(HPre.hFalse());
        }

        public static HOr hOr(HTrue a, HFalse b)
        {
            return new HOr(HPre.hTrue());
        }

        public static HOr hOr(HFalse a, HTrue b)
        {
            return new HOr(HPre.hTrue());
        }

        public static HOr hOr(HTrue a, HTrue b)
        {
            return new HOr(HPre.hTrue());
        }

        private final HBool v;

        private HOr(HBool v)
        {
            this.v = v;
        }
    }

    public static final class HAnd
    {

        public HBool v()
        {
            return v;
        }

        public static HAnd hAnd(HFalse a, HFalse b)
        {
            return new HAnd(HPre.hFalse());
        }

        public static HAnd hAnd(HTrue a, HFalse b)
        {
            return new HAnd(HPre.hFalse());
        }

        public static HAnd hAnd(HFalse a, HTrue b)
        {
            return new HAnd(HPre.hFalse());
        }

        public static HAnd hAnd(HTrue a, HTrue b)
        {
            return new HAnd(HPre.hTrue());
        }

        private final HBool v;

        private HAnd(HBool v)
        {
            this.v = v;
        }
    }

    public static class HFalse extends HBool
    {

        private HFalse()
        {
        }

    }

    public static class HTrue extends HBool
    {

        private HTrue()
        {
        }

    }

    public static class HBool
    {

        private HBool()
        {
        }

    }


    private HPre()
    {
        throw new UnsupportedOperationException();
    }

    public static HTrue hTrue()
    {
        return hTrue;
    }

    public static HFalse hFalse()
    {
        return hFalse;
    }

    private static final HTrue hTrue = new HTrue();
    private static final HFalse hFalse = new HFalse();

}
