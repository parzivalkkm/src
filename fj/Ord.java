// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ord.java

package fj;

import fj.data.Array;
import fj.data.Either;
import fj.data.List;
import fj.data.Natural;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import fj.data.Validation;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package fj:
//            Function, F, Ordering, Equal, 
//            F1Functions, P1, F2, P3, 
//            P, P2, Unit

public final class Ord
{

    private Ord(F f)
    {
        this.f = f;
    }

    public F compare()
    {
        return f;
    }

    public Ordering compare(Object a1, Object a2)
    {
        return (Ordering)((F)f.f(a1)).f(a2);
    }

    public boolean eq(Object a1, Object a2)
    {
        return compare(a1, a2) == Ordering.EQ;
    }

    public Equal equal()
    {
        return Equal.equal(Function.curry(new F2() {

            public Boolean f(Object a1, Object a2)
            {
                return Boolean.valueOf(eq(a1, a2));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, obj1);
            }

            final Ord this$0;

            
            {
                this.this$0 = Ord.this;
                super();
            }
        }
));
    }

    public Ord comap(F f)
    {
        return ord(F1Functions.o(F1Functions.o(F1Functions.andThen(f), this.f), f));
    }

    public boolean isLessThan(Object a1, Object a2)
    {
        return compare(a1, a2) == Ordering.LT;
    }

    public boolean isGreaterThan(Object a1, Object a2)
    {
        return compare(a1, a2) == Ordering.GT;
    }

    public F isLessThan(final Object a)
    {
        return new F() {

            public Boolean f(Object a2)
            {
                return Boolean.valueOf(compare(a2, a) == Ordering.LT);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$a;
            final Ord this$0;

            
            {
                this.this$0 = Ord.this;
                a = obj;
                super();
            }
        }
;
    }

    public F isGreaterThan(final Object a)
    {
        return new F() {

            public Boolean f(Object a2)
            {
                return Boolean.valueOf(compare(a2, a) == Ordering.GT);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$a;
            final Ord this$0;

            
            {
                this.this$0 = Ord.this;
                a = obj;
                super();
            }
        }
;
    }

    public Object max(Object a1, Object a2)
    {
        return isGreaterThan(a1, a2) ? a1 : a2;
    }

    public Object min(Object a1, Object a2)
    {
        return isLessThan(a1, a2) ? a1 : a2;
    }

    public static Ord ord(F f)
    {
        return new Ord(f);
    }

    public static Ord optionOrd(Ord oa)
    {
        return new Ord(new F(oa) {

            public F f(final Option o1)
            {
                return new F() {

                    public Ordering f(Option o2)
                    {
                        return o1.isNone() ? o2.isNone() ? Ordering.EQ : Ordering.LT : o2.isNone() ? Ordering.GT : (Ordering)((F)oa.f.f(o1.some())).f(o2.some());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Option)obj);
                    }

                    final Option val$o1;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        o1 = option;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final Ord val$oa;

            
            {
                oa = ord1;
                super();
            }
        }
);
    }

    public static Ord eitherOrd(Ord oa, Ord ob)
    {
        return new Ord(new F(oa, ob) {

            public F f(final Either e1)
            {
                return new F() {

                    public Ordering f(Either e2)
                    {
                        return e1.isLeft() ? e2.isLeft() ? (Ordering)((F)oa.f.f(e1.left().value())).f(e2.left().value()) : Ordering.LT : e2.isLeft() ? Ordering.GT : (Ordering)((F)ob.f.f(e1.right().value())).f(e2.right().value());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Either)obj);
                    }

                    final Either val$e1;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        e1 = either;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final Ord val$oa;
            final Ord val$ob;

            
            {
                oa = ord1;
                ob = ord2;
                super();
            }
        }
);
    }

    public static Ord validationOrd(Ord oa, Ord ob)
    {
        return eitherOrd(oa, ob).comap(Validation.either());
    }

    public static Ord listOrd(Ord oa)
    {
        return new Ord(new F(oa) {

            public F f(final List l1)
            {
                return new F() {

                    public Ordering f(List l2)
                    {
                        if(l1.isEmpty())
                            return l2.isEmpty() ? Ordering.EQ : Ordering.LT;
                        if(l2.isEmpty())
                        {
                            return l1.isEmpty() ? Ordering.EQ : Ordering.GT;
                        } else
                        {
                            Ordering c = oa.compare(l1.head(), l2.head());
                            return c != Ordering.EQ ? c : (Ordering)((F)Ord.listOrd(oa).f.f(l1.tail())).f(l2.tail());
                        }
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final List val$l1;
                    final _cls22 this$0;

                    
                    {
                        this.this$0 = _cls22.this;
                        l1 = list;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Ord val$oa;

            
            {
                oa = ord1;
                super();
            }
        }
);
    }

    public static Ord nonEmptyListOrd(Ord oa)
    {
        return listOrd(oa).comap(NonEmptyList.toList_());
    }

    public static Ord streamOrd(Ord oa)
    {
        return new Ord(new F(oa) {

            public F f(final Stream s1)
            {
                return new F() {

                    public Ordering f(Stream s2)
                    {
                        if(s1.isEmpty())
                            return s2.isEmpty() ? Ordering.EQ : Ordering.LT;
                        if(s2.isEmpty())
                        {
                            return s1.isEmpty() ? Ordering.EQ : Ordering.GT;
                        } else
                        {
                            Ordering c = oa.compare(s1.head(), s2.head());
                            return c != Ordering.EQ ? c : (Ordering)((F)Ord.streamOrd(oa).f.f(s1.tail()._1())).f(s2.tail()._1());
                        }
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final Stream val$s1;
                    final _cls23 this$0;

                    
                    {
                        this.this$0 = _cls23.this;
                        s1 = stream;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Ord val$oa;

            
            {
                oa = ord1;
                super();
            }
        }
);
    }

    public static Ord arrayOrd(Ord oa)
    {
        return new Ord(new F(oa) {

            public F f(final Array a1)
            {
                return new F() {

                    public Ordering f(Array a2)
                    {
                        int i;
                        for(i = 0; i < a1.length() && i < a2.length(); i++)
                        {
                            Ordering c = oa.compare(a1.get(i), a2.get(i));
                            if(c == Ordering.GT || c == Ordering.LT)
                                return c;
                        }

                        return i != a1.length() ? i != a1.length() ? Ordering.GT : Ordering.EQ : i != a2.length() ? Ordering.LT : Ordering.EQ;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Array)obj);
                    }

                    final Array val$a1;
                    final _cls24 this$0;

                    
                    {
                        this.this$0 = _cls24.this;
                        a1 = array;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final Ord val$oa;

            
            {
                oa = ord1;
                super();
            }
        }
);
    }

    public static Ord setOrd(Ord oa)
    {
        return streamOrd(oa).comap(new F() {

            public Stream f(Set as)
            {
                return as.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((Set)obj);
            }

        }
);
    }

    public static Ord p1Ord(Ord oa)
    {
        return oa.comap(P1.__1());
    }

    public static Ord p2Ord(Ord oa, Ord ob)
    {
        return ord(Function.curry(new F2(oa, ob) {

            public Ordering f(P2 a, P2 b)
            {
                return oa.eq(a._1(), b._1()) ? ob.compare(a._2(), b._2()) : oa.compare(a._1(), b._1());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P2)obj, (P2)obj1);
            }

            final Ord val$oa;
            final Ord val$ob;

            
            {
                oa = ord1;
                ob = ord2;
                super();
            }
        }
));
    }

    public static Ord p3Ord(Ord oa, Ord ob, Ord oc)
    {
        return ord(Function.curry(new F2(oa, ob, oc) {

            public Ordering f(P3 a, P3 b)
            {
                return oa.eq(a._1(), b._1()) ? Ord.p2Ord(ob, oc).compare(P.p(a._2(), a._3()), P.p(b._2(), b._3())) : oa.compare(a._1(), b._1());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P3)obj, (P3)obj1);
            }

            final Ord val$oa;
            final Ord val$ob;
            final Ord val$oc;

            
            {
                oa = ord1;
                ob = ord2;
                oc = ord3;
                super();
            }
        }
));
    }

    public static Ord comparableOrd()
    {
        return ord(new F() {

            public F f(final Comparable a1)
            {
                return new F() {

                    public Ordering f(Comparable a2)
                    {
                        int x = a1.compareTo(a2);
                        return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Comparable)obj);
                    }

                    final Comparable val$a1;
                    final _cls29 this$0;

                    
                    {
                        this.this$0 = _cls29.this;
                        a1 = comparable;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Comparable)obj);
            }

        }
);
    }

    public static Ord hashOrd()
    {
        return ord(new F() {

            public F f(final Object a)
            {
                return new F() {

                    public Ordering f(Object a2)
                    {
                        int x = a.hashCode() - a2.hashCode();
                        return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls30 this$0;

                    
                    {
                        this.this$0 = _cls30.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
    }

    public static Ord hashEqualsOrd()
    {
        return ord(new F() {

            public F f(final Object a)
            {
                return new F() {

                    public Ordering f(Object a2)
                    {
                        int x = a.hashCode() - a2.hashCode();
                        return x >= 0 ? x != 0 || !a.equals(a2) ? Ordering.GT : Ordering.EQ : Ordering.LT;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls31 this$0;

                    
                    {
                        this.this$0 = _cls31.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
    }

    private final F f;
    public final F max = Function.curry(new F2() {

        public Object f(Object a, Object a1)
        {
            return max(a, a1);
        }

        final Ord this$0;

            
            {
                this.this$0 = Ord.this;
                super();
            }
    }
);
    public final F min = Function.curry(new F2() {

        public Object f(Object a, Object a1)
        {
            return min(a, a1);
        }

        final Ord this$0;

            
            {
                this.this$0 = Ord.this;
                super();
            }
    }
);
    public static final Ord booleanOrd = new Ord(new F() {

        public F f(final Boolean a1)
        {
            return new F() {

                public Ordering f(Boolean a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Boolean)obj);
                }

                final Boolean val$a1;
                final _cls6 this$0;

                    
                    {
                        this.this$0 = _cls6.this;
                        a1 = boolean1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
);
    public static final Ord byteOrd = new Ord(new F() {

        public F f(final Byte a1)
        {
            return new F() {

                public Ordering f(Byte a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Byte)obj);
                }

                final Byte val$a1;
                final _cls7 this$0;

                    
                    {
                        this.this$0 = _cls7.this;
                        a1 = byte1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
);
    public static final Ord charOrd = new Ord(new F() {

        public F f(final Character a1)
        {
            return new F() {

                public Ordering f(Character a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

                final Character val$a1;
                final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
                        a1 = character;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
);
    public static final Ord doubleOrd = new Ord(new F() {

        public F f(final Double a1)
        {
            return new F() {

                public Ordering f(Double a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Double)obj);
                }

                final Double val$a1;
                final _cls9 this$0;

                    
                    {
                        this.this$0 = _cls9.this;
                        a1 = double1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
);
    public static final Ord floatOrd = new Ord(new F() {

        public F f(final Float a1)
        {
            return new F() {

                public Ordering f(Float a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Float)obj);
                }

                final Float val$a1;
                final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        a1 = float1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
);
    public static final Ord intOrd = new Ord(new F() {

        public F f(final Integer a1)
        {
            return new F() {

                public Ordering f(Integer a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Integer)obj);
                }

                final Integer val$a1;
                final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        a1 = integer;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
);
    public static final Ord bigintOrd;
    public static final Ord bigdecimalOrd = new Ord(new F() {

        public F f(final BigDecimal a1)
        {
            return new F() {

                public Ordering f(BigDecimal a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((BigDecimal)obj);
                }

                final BigDecimal val$a1;
                final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        a1 = bigdecimal;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((BigDecimal)obj);
        }

    }
);
    public static final Ord longOrd = new Ord(new F() {

        public F f(final Long a1)
        {
            return new F() {

                public Ordering f(Long a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Long)obj);
                }

                final Long val$a1;
                final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        a1 = long1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
);
    public static final Ord shortOrd = new Ord(new F() {

        public F f(final Short a1)
        {
            return new F() {

                public Ordering f(Short a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((Short)obj);
                }

                final Short val$a1;
                final _cls15 this$0;

                    
                    {
                        this.this$0 = _cls15.this;
                        a1 = short1;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
);
    public static final Ord orderingOrd = new Ord(Function.curry(new F2() {

        public Ordering f(Ordering o1, Ordering o2)
        {
            return o1 != o2 ? o1 != Ordering.LT ? o2 != Ordering.LT ? o1 != Ordering.EQ ? Ordering.GT : Ordering.LT : Ordering.GT : Ordering.LT : Ordering.EQ;
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Ordering)obj, (Ordering)obj1);
        }

    }
));
    public static final Ord stringOrd = new Ord(new F() {

        public F f(final String a1)
        {
            return new F() {

                public Ordering f(String a2)
                {
                    int x = a1.compareTo(a2);
                    return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                }

                public volatile Object f(Object obj)
                {
                    return f((String)obj);
                }

                final String val$a1;
                final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        a1 = s;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
);
    public static final Ord stringBufferOrd = new Ord(new F() {

        public F f(final StringBuffer a1)
        {
            return new F() {

                public Ordering f(StringBuffer a2)
                {
                    return Ord.stringOrd.compare(a1.toString(), a2.toString());
                }

                public volatile Object f(Object obj)
                {
                    return f((StringBuffer)obj);
                }

                final StringBuffer val$a1;
                final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        a1 = stringbuffer;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
);
    public static final Ord stringBuilderOrd = new Ord(new F() {

        public F f(final StringBuilder a1)
        {
            return new F() {

                public Ordering f(StringBuilder a2)
                {
                    return Ord.stringOrd.compare(a1.toString(), a2.toString());
                }

                public volatile Object f(Object obj)
                {
                    return f((StringBuilder)obj);
                }

                final StringBuilder val$a1;
                final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        a1 = stringbuilder;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
);
    public static final Ord unitOrd = ord(Function.curry(new F2() {

        public Ordering f(Unit u1, Unit u2)
        {
            return Ordering.EQ;
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Unit)obj, (Unit)obj1);
        }

    }
));
    public static final Ord naturalOrd;

    static 
    {
        bigintOrd = new Ord(new F() {

            public F f(final BigInteger a1)
            {
                return new F() {

                    public Ordering f(BigInteger a2)
                    {
                        int x = a1.compareTo(a2);
                        return x >= 0 ? x != 0 ? Ordering.GT : Ordering.EQ : Ordering.LT;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((BigInteger)obj);
                    }

                    final BigInteger val$a1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        a1 = biginteger;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
);
        naturalOrd = bigintOrd.comap(Natural.bigIntegerValue);
    }

}
