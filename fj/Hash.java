// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hash.java

package fj;

import fj.data.Array;
import fj.data.Either;
import fj.data.List;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Stream;
import fj.data.Tree;
import fj.data.Validation;
import fj.data.vector.V2;
import fj.data.vector.V3;
import fj.data.vector.V4;
import fj.data.vector.V5;
import fj.data.vector.V6;
import fj.data.vector.V7;
import fj.data.vector.V8;

// Referenced classes of package fj:
//            F, Function, P1, P8, 
//            P7, P6, P5, P4, 
//            P3, P2

public final class Hash
{

    private Hash(F f)
    {
        this.f = f;
    }

    public int hash(Object a)
    {
        return ((Integer)f.f(a)).intValue();
    }

    public Hash comap(F g)
    {
        return new Hash(Function.compose(f, g));
    }

    public static Hash hash(F f)
    {
        return new Hash(f);
    }

    public static Hash anyHash()
    {
        return new Hash(new F() {

            public Integer f(Object a)
            {
                return Integer.valueOf(a.hashCode());
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
    }

    public static Hash eitherHash(Hash ha, Hash hb)
    {
        return new Hash(new F(ha, hb) {

            public Integer f(Either e)
            {
                return Integer.valueOf(e.isLeft() ? ha.hash(e.left().value()) : hb.hash(e.right().value()));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final Hash val$ha;
            final Hash val$hb;

            
            {
                ha = hash1;
                hb = hash2;
                super();
            }
        }
);
    }

    public static Hash validationHash(Hash ha, Hash hb)
    {
        return eitherHash(ha, hb).comap(Validation.either());
    }

    public static Hash listHash(Hash ha)
    {
        return new Hash(new F(ha) {

            public Integer f(List as)
            {
                int p = 419;
                int r = 239;
                for(List aas = as; !aas.isEmpty(); aas = aas.tail())
                    r = 419 * r + ha.hash(aas.head());

                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Hash val$ha;

            
            {
                ha = hash1;
                super();
            }
        }
);
    }

    public static Hash nonEmptyListHash(Hash ha)
    {
        return listHash(ha).comap(NonEmptyList.toList_());
    }

    public static Hash optionHash(Hash ha)
    {
        return new Hash(new F(ha) {

            public Integer f(Option o)
            {
                return Integer.valueOf(o.isNone() ? 0 : ha.hash(o.some()));
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final Hash val$ha;

            
            {
                ha = hash1;
                super();
            }
        }
);
    }

    public static Hash streamHash(Hash ha)
    {
        return new Hash(new F(ha) {

            public Integer f(Stream as)
            {
                int p = 419;
                int r = 239;
                for(Stream aas = as; !aas.isEmpty(); aas = (Stream)aas.tail()._1())
                    r = 419 * r + ha.hash(aas.head());

                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Hash val$ha;

            
            {
                ha = hash1;
                super();
            }
        }
);
    }

    public static Hash arrayHash(Hash ha)
    {
        return new Hash(new F(ha) {

            public Integer f(Array as)
            {
                int p = 419;
                int r = 239;
                for(int i = 0; i < as.length(); i++)
                    r = 419 * r + ha.hash(as.get(i));

                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final Hash val$ha;

            
            {
                ha = hash1;
                super();
            }
        }
);
    }

    public static Hash treeHash(Hash ha)
    {
        return streamHash(ha).comap(Tree.flatten_());
    }

    public static Hash p1Hash(Hash ha)
    {
        return ha.comap(P1.__1());
    }

    public static Hash p2Hash(Hash ha, Hash hb)
    {
        return new Hash(new F(ha, hb) {

            public Integer f(P2 p2)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p2._1());
                r = 419 * r + hb.hash(p2._2());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final Hash val$ha;
            final Hash val$hb;

            
            {
                ha = hash1;
                hb = hash2;
                super();
            }
        }
);
    }

    public static Hash p3Hash(Hash ha, Hash hb, Hash hc)
    {
        return new Hash(new F(ha, hb, hc) {

            public Integer f(P3 p3)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p3._1());
                r = 419 * r + hb.hash(p3._2());
                r = 419 * r + hc.hash(p3._3());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                super();
            }
        }
);
    }

    public static Hash p4Hash(Hash ha, Hash hb, Hash hc, Hash hd)
    {
        return new Hash(new F(ha, hb, hc, hd) {

            public Integer f(P4 p4)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p4._1());
                r = 419 * r + hb.hash(p4._2());
                r = 419 * r + hc.hash(p4._3());
                r = 419 * r + hd.hash(p4._4());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;
            final Hash val$hd;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                hd = hash4;
                super();
            }
        }
);
    }

    public static Hash p5Hash(Hash ha, Hash hb, Hash hc, Hash hd, Hash he)
    {
        return new Hash(new F(ha, hb, hc, hd, he) {

            public Integer f(P5 p5)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p5._1());
                r = 419 * r + hb.hash(p5._2());
                r = 419 * r + hc.hash(p5._3());
                r = 419 * r + hd.hash(p5._4());
                r = 419 * r + he.hash(p5._5());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;
            final Hash val$hd;
            final Hash val$he;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                hd = hash4;
                he = hash5;
                super();
            }
        }
);
    }

    public static Hash p6Hash(Hash ha, Hash hb, Hash hc, Hash hd, Hash he, Hash hf)
    {
        return new Hash(new F(ha, hb, hc, hd, he, hf) {

            public Integer f(P6 p6)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p6._1());
                r = 419 * r + hb.hash(p6._2());
                r = 419 * r + hc.hash(p6._3());
                r = 419 * r + hd.hash(p6._4());
                r = 419 * r + he.hash(p6._5());
                r = 419 * r + hf.hash(p6._6());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;
            final Hash val$hd;
            final Hash val$he;
            final Hash val$hf;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                hd = hash4;
                he = hash5;
                hf = hash6;
                super();
            }
        }
);
    }

    public static Hash p7Hash(Hash ha, Hash hb, Hash hc, Hash hd, Hash he, Hash hf, Hash hg)
    {
        return new Hash(new F(ha, hb, hc, hd, he, hf, hg) {

            public Integer f(P7 p7)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p7._1());
                r = 419 * r + hb.hash(p7._2());
                r = 419 * r + hc.hash(p7._3());
                r = 419 * r + hd.hash(p7._4());
                r = 419 * r + he.hash(p7._5());
                r = 419 * r + hf.hash(p7._6());
                r = 419 * r + hg.hash(p7._7());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P7)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;
            final Hash val$hd;
            final Hash val$he;
            final Hash val$hf;
            final Hash val$hg;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                hd = hash4;
                he = hash5;
                hf = hash6;
                hg = hash7;
                super();
            }
        }
);
    }

    public static Hash p8Hash(Hash ha, Hash hb, Hash hc, Hash hd, Hash he, Hash hf, Hash hg, Hash hh)
    {
        return new Hash(new F(ha, hb, hc, hd, he, hf, hg, hh) {

            public Integer f(P8 p8)
            {
                int p = 419;
                int r = 239;
                r = 419 * r + ha.hash(p8._1());
                r = 419 * r + hb.hash(p8._2());
                r = 419 * r + hc.hash(p8._3());
                r = 419 * r + hd.hash(p8._4());
                r = 419 * r + he.hash(p8._5());
                r = 419 * r + hf.hash(p8._6());
                r = 419 * r + hg.hash(p8._7());
                r = 419 * r + hh.hash(p8._8());
                return Integer.valueOf(r);
            }

            public volatile Object f(Object obj)
            {
                return f((P8)obj);
            }

            final Hash val$ha;
            final Hash val$hb;
            final Hash val$hc;
            final Hash val$hd;
            final Hash val$he;
            final Hash val$hf;
            final Hash val$hg;
            final Hash val$hh;

            
            {
                ha = hash1;
                hb = hash2;
                hc = hash3;
                hd = hash4;
                he = hash5;
                hf = hash6;
                hg = hash7;
                hh = hash8;
                super();
            }
        }
);
    }

    public static Hash v2Hash(Hash ea)
    {
        return streamHash(ea).comap(V2.toStream_());
    }

    public static Hash v3Hash(Hash ea)
    {
        return streamHash(ea).comap(V3.toStream_());
    }

    public static Hash v4Hash(Hash ea)
    {
        return streamHash(ea).comap(V4.toStream_());
    }

    public static Hash v5Hash(Hash ea)
    {
        return streamHash(ea).comap(V5.toStream_());
    }

    public static Hash v6Hash(Hash ea)
    {
        return streamHash(ea).comap(V6.toStream_());
    }

    public static Hash v7Hash(Hash ea)
    {
        return streamHash(ea).comap(V7.toStream_());
    }

    public static Hash v8Hash(Hash ea)
    {
        return streamHash(ea).comap(V8.toStream_());
    }

    private final F f;
    public static final Hash booleanHash = anyHash();
    public static final Hash byteHash = anyHash();
    public static final Hash charHash = anyHash();
    public static final Hash doubleHash = anyHash();
    public static final Hash floatHash = anyHash();
    public static final Hash intHash = anyHash();
    public static final Hash longHash = anyHash();
    public static final Hash shortHash = anyHash();
    public static final Hash stringHash = anyHash();
    public static final Hash stringBufferHash = new Hash(new F() {

        public Integer f(StringBuffer sb)
        {
            int p = 419;
            int r = 239;
            for(int i = 0; i < sb.length(); i++)
                r = 419 * r + sb.charAt(i);

            return Integer.valueOf(r);
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
);
    public static final Hash stringBuilderHash = new Hash(new F() {

        public Integer f(StringBuilder sb)
        {
            int p = 419;
            int r = 239;
            for(int i = 0; i < sb.length(); i++)
                r = 419 * r + sb.charAt(i);

            return Integer.valueOf(r);
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
);

}
