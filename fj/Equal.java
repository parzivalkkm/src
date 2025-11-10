// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equal.java

package fj;

import fj.data.Array;
import fj.data.Either;
import fj.data.LazyString;
import fj.data.List;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import fj.data.Tree;
import fj.data.Validation;
import fj.data.Writer;
import fj.data.hlist.HList;
import fj.data.vector.V2;
import fj.data.vector.V3;
import fj.data.vector.V4;
import fj.data.vector.V5;
import fj.data.vector.V6;
import fj.data.vector.V7;
import fj.data.vector.V8;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F, F1Functions, Function, F2, 
//            P8, P7, P6, P5, 
//            P4, P3, P2, P1

public final class Equal
{

    private Equal(F f)
    {
        this.f = f;
    }

    public boolean eq(Object a1, Object a2)
    {
        return ((Boolean)((F)f.f(a1)).f(a2)).booleanValue();
    }

    public F2 eq()
    {
        return new F2() {

            public Boolean f(Object a, Object a1)
            {
                return Boolean.valueOf(eq(a, a1));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, obj1);
            }

            final Equal this$0;

            
            {
                this.this$0 = Equal.this;
                super();
            }
        }
;
    }

    public F eq(final Object a)
    {
        return new F() {

            public Boolean f(Object a1)
            {
                return Boolean.valueOf(eq(a, a1));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$a;
            final Equal this$0;

            
            {
                this.this$0 = Equal.this;
                a = obj;
                super();
            }
        }
;
    }

    public Equal comap(F f)
    {
        return equal(F1Functions.o(F1Functions.o(F1Functions.andThen(f), this.f), f));
    }

    public static Equal equal(F f)
    {
        return new Equal(f);
    }

    public static Equal anyEqual()
    {
        return new Equal(new F() {

            public F f(final Object a1)
            {
                return new F() {

                    public Boolean f(Object a2)
                    {
                        return Boolean.valueOf(a1.equals(a2));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a1;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        a1 = obj;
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

    public static Equal eitherEqual(Equal ea, Equal eb)
    {
        return new Equal(new F(ea, eb) {

            public F f(final Either e1)
            {
                return new F() {

                    public Boolean f(Either e2)
                    {
                        return Boolean.valueOf(e1.isLeft() && e2.isLeft() && ((Boolean)((F)ea.f.f(e1.left().value())).f(e2.left().value())).booleanValue() || e1.isRight() && e2.isRight() && ((Boolean)((F)eb.f.f(e1.right().value())).f(e2.right().value())).booleanValue());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Either)obj);
                    }

                    final Either val$e1;
                    final _cls6 this$0;

                    
                    {
                        this.this$0 = _cls6.this;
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

            final Equal val$ea;
            final Equal val$eb;

            
            {
                ea = equal1;
                eb = equal2;
                super();
            }
        }
);
    }

    public static Equal validationEqual(Equal ea, Equal eb)
    {
        return eitherEqual(ea, eb).comap(Validation.either());
    }

    public static Equal listEqual(Equal ea)
    {
        return new Equal(new F(ea) {

            public F f(final List a1)
            {
                return new F() {

                    public Boolean f(List a2)
                    {
                        List x1 = a1;
                        List x2;
                        for(x2 = a2; x1.isNotEmpty() && x2.isNotEmpty(); x2 = x2.tail())
                        {
                            if(!ea.eq(x1.head(), x2.head()))
                                return Boolean.valueOf(false);
                            x1 = x1.tail();
                        }

                        return Boolean.valueOf(x1.isEmpty() && x2.isEmpty());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final List val$a1;
                    final _cls7 this$0;

                    
                    {
                        this.this$0 = _cls7.this;
                        a1 = list;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
);
    }

    public static Equal nonEmptyListEqual(Equal ea)
    {
        return listEqual(ea).comap(NonEmptyList.toList_());
    }

    public static Equal optionEqual(Equal ea)
    {
        return new Equal(new F(ea) {

            public F f(final Option o1)
            {
                return new F() {

                    public Boolean f(Option o2)
                    {
                        return Boolean.valueOf(o1.isNone() && o2.isNone() || o1.isSome() && o2.isSome() && ((Boolean)((F)ea.f.f(o1.some())).f(o2.some())).booleanValue());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Option)obj);
                    }

                    final Option val$o1;
                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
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

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
);
    }

    public static Equal streamEqual(Equal ea)
    {
        return new Equal(new F(ea) {

            public F f(final Stream a1)
            {
                return new F() {

                    public Boolean f(Stream a2)
                    {
                        Stream x1 = a1;
                        Stream x2;
                        for(x2 = a2; x1.isNotEmpty() && x2.isNotEmpty(); x2 = (Stream)x2.tail()._1())
                        {
                            if(!ea.eq(x1.head(), x2.head()))
                                return Boolean.valueOf(false);
                            x1 = (Stream)x1.tail()._1();
                        }

                        return Boolean.valueOf(x1.isEmpty() && x2.isEmpty());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final Stream val$a1;
                    final _cls9 this$0;

                    
                    {
                        this.this$0 = _cls9.this;
                        a1 = stream;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
);
    }

    public static Equal arrayEqual(Equal ea)
    {
        return new Equal(new F(ea) {

            public F f(final Array a1)
            {
                return new F() {

                    public Boolean f(Array a2)
                    {
                        if(a1.length() == a2.length())
                        {
                            for(int i = 0; i < a1.length(); i++)
                                if(!ea.eq(a1.get(i), a2.get(i)))
                                    return Boolean.valueOf(false);

                            return Boolean.valueOf(true);
                        } else
                        {
                            return Boolean.valueOf(false);
                        }
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Array)obj);
                    }

                    final Array val$a1;
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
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

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
);
    }

    public static Equal treeEqual(Equal ea)
    {
        return new Equal(Function.curry(new F2(ea) {

            public Boolean f(Tree t1, Tree t2)
            {
                return Boolean.valueOf(ea.eq(t1.root(), t2.root()) && Equal.p1Equal(Equal.streamEqual(Equal.treeEqual(ea))).eq(t2.subForest(), t1.subForest()));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Tree)obj, (Tree)obj1);
            }

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
));
    }

    public static Equal p1Equal(Equal ea)
    {
        return new Equal(new F(ea) {

            public F f(final P1 p1)
            {
                return new F() {

                    public Boolean f(P1 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P1)obj);
                    }

                    final P1 val$p1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        p1 = p1_1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final Equal val$ea;

            
            {
                ea = equal1;
                super();
            }
        }
);
    }

    public static Equal p2Equal(Equal ea, Equal eb)
    {
        return new Equal(new F(ea, eb) {

            public F f(final P2 p1)
            {
                return new F() {

                    public Boolean f(P2 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P2)obj);
                    }

                    final P2 val$p1;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        p1 = p2;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final Equal val$ea;
            final Equal val$eb;

            
            {
                ea = equal1;
                eb = equal2;
                super();
            }
        }
);
    }

    public static Equal p3Equal(Equal ea, Equal eb, Equal ec)
    {
        return new Equal(new F(ea, eb, ec) {

            public F f(final P3 p1)
            {
                return new F() {

                    public Boolean f(P3 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P3)obj);
                    }

                    final P3 val$p1;
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        p1 = p3;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                super();
            }
        }
);
    }

    public static Equal p4Equal(Equal ea, Equal eb, Equal ec, Equal ed)
    {
        return new Equal(new F(ea, eb, ec, ed) {

            public F f(final P4 p1)
            {
                return new F() {

                    public Boolean f(P4 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()) && ed.eq(p1._4(), p2._4()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P4)obj);
                    }

                    final P4 val$p1;
                    final _cls15 this$0;

                    
                    {
                        this.this$0 = _cls15.this;
                        p1 = p4;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;
            final Equal val$ed;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                ed = equal4;
                super();
            }
        }
);
    }

    public static Equal p5Equal(Equal ea, Equal eb, Equal ec, Equal ed, Equal ee)
    {
        return new Equal(new F(ea, eb, ec, ed, ee) {

            public F f(final P5 p1)
            {
                return new F() {

                    public Boolean f(P5 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()) && ed.eq(p1._4(), p2._4()) && ee.eq(p1._5(), p2._5()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P5)obj);
                    }

                    final P5 val$p1;
                    final _cls16 this$0;

                    
                    {
                        this.this$0 = _cls16.this;
                        p1 = p5;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;
            final Equal val$ed;
            final Equal val$ee;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                ed = equal4;
                ee = equal5;
                super();
            }
        }
);
    }

    public static Equal p6Equal(Equal ea, Equal eb, Equal ec, Equal ed, Equal ee, Equal ef)
    {
        return new Equal(new F(ea, eb, ec, ed, ee, ef) {

            public F f(final P6 p1)
            {
                return new F() {

                    public Boolean f(P6 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()) && ed.eq(p1._4(), p2._4()) && ee.eq(p1._5(), p2._5()) && ef.eq(p1._6(), p2._6()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P6)obj);
                    }

                    final P6 val$p1;
                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        p1 = p6;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;
            final Equal val$ed;
            final Equal val$ee;
            final Equal val$ef;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                ed = equal4;
                ee = equal5;
                ef = equal6;
                super();
            }
        }
);
    }

    public static Equal p7Equal(Equal ea, Equal eb, Equal ec, Equal ed, Equal ee, Equal ef, Equal eg)
    {
        return new Equal(new F(ea, eb, ec, ed, ee, ef, eg) {

            public F f(final P7 p1)
            {
                return new F() {

                    public Boolean f(P7 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()) && ed.eq(p1._4(), p2._4()) && ee.eq(p1._5(), p2._5()) && ef.eq(p1._6(), p2._6()) && eg.eq(p1._7(), p2._7()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P7)obj);
                    }

                    final P7 val$p1;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        p1 = p7;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P7)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;
            final Equal val$ed;
            final Equal val$ee;
            final Equal val$ef;
            final Equal val$eg;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                ed = equal4;
                ee = equal5;
                ef = equal6;
                eg = equal7;
                super();
            }
        }
);
    }

    public static Equal p8Equal(Equal ea, Equal eb, Equal ec, Equal ed, Equal ee, Equal ef, Equal eg, Equal eh)
    {
        return new Equal(new F(ea, eb, ec, ed, ee, ef, eg, eh) {

            public F f(final P8 p1)
            {
                return new F() {

                    public Boolean f(P8 p2)
                    {
                        return Boolean.valueOf(ea.eq(p1._1(), p2._1()) && eb.eq(p1._2(), p2._2()) && ec.eq(p1._3(), p2._3()) && ed.eq(p1._4(), p2._4()) && ee.eq(p1._5(), p2._5()) && ef.eq(p1._6(), p2._6()) && eg.eq(p1._7(), p2._7()) && eh.eq(p1._8(), p2._8()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P8)obj);
                    }

                    final P8 val$p1;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        p1 = p8;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P8)obj);
            }

            final Equal val$ea;
            final Equal val$eb;
            final Equal val$ec;
            final Equal val$ed;
            final Equal val$ee;
            final Equal val$ef;
            final Equal val$eg;
            final Equal val$eh;

            
            {
                ea = equal1;
                eb = equal2;
                ec = equal3;
                ed = equal4;
                ee = equal5;
                ef = equal6;
                eg = equal7;
                eh = equal8;
                super();
            }
        }
);
    }

    public static Equal v2Equal(Equal ea)
    {
        return streamEqual(ea).comap(V2.toStream_());
    }

    public static Equal v3Equal(Equal ea)
    {
        return streamEqual(ea).comap(V3.toStream_());
    }

    public static Equal v4Equal(Equal ea)
    {
        return streamEqual(ea).comap(V4.toStream_());
    }

    public static Equal v5Equal(Equal ea)
    {
        return streamEqual(ea).comap(V5.toStream_());
    }

    public static Equal v6Equal(Equal ea)
    {
        return streamEqual(ea).comap(V6.toStream_());
    }

    public static Equal v7Equal(Equal ea)
    {
        return streamEqual(ea).comap(V7.toStream_());
    }

    public static Equal v8Equal(Equal ea)
    {
        return streamEqual(ea).comap(V8.toStream_());
    }

    public static Equal hListEqual(Equal e, Equal l)
    {
        return equal(Function.curry(new F2(e, l) {

            public Boolean f(fj.data.hlist.HList.HCons c1, fj.data.hlist.HList.HCons c2)
            {
                return Boolean.valueOf(e.eq(c1.head(), c2.head()) && l.eq(c1.tail(), c2.tail()));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((fj.data.hlist.HList.HCons)obj, (fj.data.hlist.HList.HCons)obj1);
            }

            final Equal val$e;
            final Equal val$l;

            
            {
                e = equal1;
                l = equal2;
                super();
            }
        }
));
    }

    public static Equal setEqual(Equal e)
    {
        return equal(Function.curry(new F2(e) {

            public Boolean f(Set a, Set b)
            {
                return Boolean.valueOf(Equal.streamEqual(e).eq(a.toStream(), b.toStream()));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

            final Equal val$e;

            
            {
                e = equal1;
                super();
            }
        }
));
    }

    public static Equal writerEqual(Equal eq1, Equal eq2)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(Equal equal1, Equal equal2)
            {
                return equal1. new .Lambda._cls1(equal2);
            }

            public Object f(Object obj)
            {
                return Equal.lambda$writerEqual$47(arg$1, arg$2, (Writer)obj);
            }

            public static F lambdaFactory$(Equal equal1, Equal equal2)
            {
                return equal1. new .Lambda._cls1(equal2);
            }

            private final Equal arg$1;
            private final Equal arg$2;

            private .Lambda._cls1(Equal equal2)
            {
                arg$1 = Equal.this;
                arg$2 = equal2;
            }
        }

        return new Equal(.Lambda._cls1.lambdaFactory.(eq1, eq2));
    }

    private static F lambda$writerEqual$47(Equal equal1, Equal equal2, Writer w1)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(Equal equal3, Equal equal4, Writer writer)
            {
                return equal3. new .Lambda._cls2(equal4, writer);
            }

            public Object f(Object obj)
            {
                return Equal.lambda$null$46(arg$1, arg$2, arg$3, (Writer)obj);
            }

            public static F lambdaFactory$(Equal equal3, Equal equal4, Writer writer)
            {
                return equal3. new .Lambda._cls2(equal4, writer);
            }

            private final Equal arg$1;
            private final Equal arg$2;
            private final Writer arg$3;

            private .Lambda._cls2(Equal equal2, Writer writer)
            {
                arg$1 = Equal.this;
                arg$2 = equal2;
                arg$3 = writer;
            }
        }

        return .Lambda._cls2.lambdaFactory.(equal1, equal2, w1);
    }

    private static Boolean lambda$null$46(Equal equal1, Equal equal2, Writer writer, Writer w2)
    {
        return Boolean.valueOf(p2Equal(equal1, equal2).eq(writer.run(), w2.run()));
    }

    private final F f;
    public static final Equal booleanEqual = anyEqual();
    public static final Equal byteEqual = anyEqual();
    public static final Equal charEqual;
    public static final Equal doubleEqual = anyEqual();
    public static final Equal floatEqual = anyEqual();
    public static final Equal intEqual = anyEqual();
    public static final Equal bigintEqual = anyEqual();
    public static final Equal bigdecimalEqual = anyEqual();
    public static final Equal longEqual = anyEqual();
    public static final Equal shortEqual = anyEqual();
    public static final Equal stringEqual = anyEqual();
    public static final Equal stringBufferEqual = new Equal(new F() {

        public F f(final StringBuffer sb1)
        {
            return new F() {

                public Boolean f(StringBuffer sb2)
                {
                    if(sb1.length() == sb2.length())
                    {
                        for(int i = 0; i < sb1.length(); i++)
                            if(sb1.charAt(i) != sb2.charAt(i))
                                return Boolean.valueOf(false);

                        return Boolean.valueOf(true);
                    } else
                    {
                        return Boolean.valueOf(false);
                    }
                }

                public volatile Object f(Object obj)
                {
                    return f((StringBuffer)obj);
                }

                final StringBuffer val$sb1;
                final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        sb1 = stringbuffer;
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
    public static final Equal stringBuilderEqual = new Equal(new F() {

        public F f(final StringBuilder sb1)
        {
            return new F() {

                public Boolean f(StringBuilder sb2)
                {
                    if(sb1.length() == sb2.length())
                    {
                        for(int i = 0; i < sb1.length(); i++)
                            if(sb1.charAt(i) != sb2.charAt(i))
                                return Boolean.valueOf(false);

                        return Boolean.valueOf(true);
                    } else
                    {
                        return Boolean.valueOf(false);
                    }
                }

                public volatile Object f(Object obj)
                {
                    return f((StringBuilder)obj);
                }

                final StringBuilder val$sb1;
                final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        sb1 = stringbuilder;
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
    public static final Equal eq;
    public static final Equal hListEqual = anyEqual();

    static 
    {
        charEqual = anyEqual();
        eq = streamEqual(charEqual).comap(LazyString.toStream);
    }



}
