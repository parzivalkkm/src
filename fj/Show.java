// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Show.java

package fj;

import fj.data.Array;
import fj.data.Either;
import fj.data.LazyString;
import fj.data.List;
import fj.data.Natural;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Stream;
import fj.data.Tree;
import fj.data.Validation;
import fj.data.hlist.HList;
import fj.data.vector.V2;
import fj.data.vector.V3;
import fj.data.vector.V4;
import fj.data.vector.V5;
import fj.data.vector.V6;
import fj.data.vector.V7;
import fj.data.vector.V8;
import java.io.PrintStream;
import java.math.BigInteger;

// Referenced classes of package fj:
//            Function, F, Unit, P1, 
//            P8, P, P7, P6, 
//            P5, P4, P3, P2, 
//            Class

public final class Show
{

    private Show(F f)
    {
        this.f = f;
    }

    public Show comap(F f)
    {
        return show(Function.compose(this.f, f));
    }

    public Stream show(Object a)
    {
        return (Stream)f.f(a);
    }

    public List showl(Object a)
    {
        return show(a).toList();
    }

    public String showS(Object a)
    {
        return Stream.asString(show(a));
    }

    public F showS_()
    {
        return new F() {

            public String f(Object a)
            {
                return showS(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Show this$0;

            
            {
                this.this$0 = Show.this;
                super();
            }
        }
;
    }

    public F show_()
    {
        return f;
    }

    public Unit println(Object a)
    {
        print(a);
        System.out.println();
        return Unit.unit();
    }

    public Unit print(Object a)
    {
        char buffer[] = new char[8192];
        int c = 0;
        for(Stream cs = show(a); cs.isNotEmpty(); cs = (Stream)cs.tail()._1())
        {
            buffer[c] = ((Character)cs.head()).charValue();
            if(++c == 8192)
            {
                System.out.print(buffer);
                c = 0;
            }
        }

        System.out.print(Array.copyOfRange(buffer, 0, c));
        return Unit.unit();
    }

    public void printlnE(Object a)
    {
        System.err.println(showS(a));
    }

    public static Show show(F f)
    {
        return new Show(f);
    }

    public static Show showS(F f)
    {
        return new Show(new F(f) {

            public Stream f(Object a)
            {
                return Stream.fromString((String)f.f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static Show anyShow()
    {
        return new Show(new F() {

            public Stream f(Object a)
            {
                return Stream.fromString(a != null ? a.toString() : "null");
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
    }

    public static Show optionShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(Option o)
            {
                return o.isNone() ? Stream.fromString("None") : Stream.fromString("Some(").append((Stream)sa.f.f(o.some())).append(Stream.single(Character.valueOf(')')));
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show eitherShow(Show sa, Show sb)
    {
        return new Show(new F(sa, sb) {

            public Stream f(Either e)
            {
                return e.isLeft() ? Stream.fromString("Left(").append((Stream)sa.f.f(e.left().value())).append(Stream.single(Character.valueOf(')'))) : Stream.fromString("Right(").append((Stream)sb.f.f(e.right().value())).append(Stream.single(Character.valueOf(')')));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final Show val$sa;
            final Show val$sb;

            
            {
                sa = show1;
                sb = show2;
                super();
            }
        }
);
    }

    public static Show validationShow(Show sa, Show sb)
    {
        return new Show(new F(sa, sb) {

            public Stream f(Validation v)
            {
                return v.isFail() ? Stream.fromString("Fail(").append((Stream)sa.f.f(v.fail())).append(Stream.single(Character.valueOf(')'))) : Stream.fromString("Success(").append((Stream)sb.f.f(v.success())).append(Stream.single(Character.valueOf(')')));
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

            final Show val$sa;
            final Show val$sb;

            
            {
                sa = show1;
                sb = show2;
                super();
            }
        }
);
    }

    public static Show listShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(List as)
            {
                return Show.streamShow(sa).show(as.toStream());
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show nonEmptyListShow(Show sa)
    {
        return listShow(sa).comap(NonEmptyList.toList_());
    }

    public static Show treeShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(Tree a)
            {
                Stream b = ((Stream)sa.f.f(a.root())).append((Stream)Show.p1Show(Show.streamShow(Show.treeShow(sa))).f.f(a.subForest())).snoc(Character.valueOf(')'));
                return Stream.cons(Character.valueOf('('), P.p(b));
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show streamShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(Stream as)
            {
                return Stream.join(as.map(sa.show_()).intersperse(Stream.fromString(",")).cons(Stream.fromString("<")).snoc(P.p(Stream.fromString(">"))));
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show arrayShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(Array as)
            {
                Stream b = Stream.nil();
                for(int i = 0; i < as.length(); i++)
                {
                    b = b.append((Stream)sa.f.f(as.get(i)));
                    if(i != as.length() - 1)
                        b = b.snoc(Character.valueOf(','));
                }

                b = b.snoc(Character.valueOf('}'));
                return Stream.cons(Character.valueOf('{'), P.p(b));
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show classShow()
    {
        return new Show(new F() {

            public Stream f(Class c)
            {
                return Show.anyShow().show(c.clas());
            }

            public volatile Object f(Object obj)
            {
                return f((Class)obj);
            }

        }
);
    }

    public static Show p1Show(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(P1 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show p2Show(Show sa, Show sb)
    {
        return new Show(new F(sa, sb) {

            public Stream f(P2 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final Show val$sa;
            final Show val$sb;

            
            {
                sa = show1;
                sb = show2;
                super();
            }
        }
);
    }

    public static Show p3Show(Show sa, Show sb, Show sc)
    {
        return new Show(new F(sa, sb, sc) {

            public Stream f(P3 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                super();
            }
        }
);
    }

    public static Show p4Show(Show sa, Show sb, Show sc, Show sd)
    {
        return new Show(new F(sa, sb, sc, sd) {

            public Stream f(P4 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(',')).append(sd.show(p._4())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;
            final Show val$sd;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                sd = show4;
                super();
            }
        }
);
    }

    public static Show p5Show(Show sa, Show sb, Show sc, Show sd, Show se)
    {
        return new Show(new F(sa, sb, sc, sd, se) {

            public Stream f(P5 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(',')).append(sd.show(p._4())).snoc(Character.valueOf(',')).append(se.show(p._5())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;
            final Show val$sd;
            final Show val$se;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                sd = show4;
                se = show5;
                super();
            }
        }
);
    }

    public static Show p6Show(Show sa, Show sb, Show sc, Show sd, Show se, Show sf)
    {
        return new Show(new F(sa, sb, sc, sd, se, sf) {

            public Stream f(P6 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(',')).append(sd.show(p._4())).snoc(Character.valueOf(',')).append(se.show(p._5())).snoc(Character.valueOf(',')).append(sf.show(p._6())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;
            final Show val$sd;
            final Show val$se;
            final Show val$sf;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                sd = show4;
                se = show5;
                sf = show6;
                super();
            }
        }
);
    }

    public static Show p7Show(Show sa, Show sb, Show sc, Show sd, Show se, Show sf, Show sg)
    {
        return new Show(new F(sa, sb, sc, sd, se, sf, sg) {

            public Stream f(P7 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(',')).append(sd.show(p._4())).snoc(Character.valueOf(',')).append(se.show(p._5())).snoc(Character.valueOf(',')).append(sf.show(p._6())).snoc(Character.valueOf(',')).append(sg.show(p._7())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P7)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;
            final Show val$sd;
            final Show val$se;
            final Show val$sf;
            final Show val$sg;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                sd = show4;
                se = show5;
                sf = show6;
                sg = show7;
                super();
            }
        }
);
    }

    public static Show p8Show(Show sa, Show sb, Show sc, Show sd, Show se, Show sf, Show sg, Show sh)
    {
        return new Show(new F(sa, sb, sc, sd, se, sf, sg, sh) {

            public Stream f(P8 p)
            {
                return Stream.cons(Character.valueOf('('), P.p(sa.show(p._1()))).snoc(Character.valueOf(',')).append(sb.show(p._2())).snoc(Character.valueOf(',')).append(sc.show(p._3())).snoc(Character.valueOf(',')).append(sd.show(p._4())).snoc(Character.valueOf(',')).append(se.show(p._5())).snoc(Character.valueOf(',')).append(sf.show(p._6())).snoc(Character.valueOf(',')).append(sg.show(p._7())).snoc(Character.valueOf(',')).append(sh.show(p._8())).snoc(Character.valueOf(')'));
            }

            public volatile Object f(Object obj)
            {
                return f((P8)obj);
            }

            final Show val$sa;
            final Show val$sb;
            final Show val$sc;
            final Show val$sd;
            final Show val$se;
            final Show val$sf;
            final Show val$sg;
            final Show val$sh;

            
            {
                sa = show1;
                sb = show2;
                sc = show3;
                sd = show4;
                se = show5;
                sf = show6;
                sg = show7;
                sh = show8;
                super();
            }
        }
);
    }

    public static Show v2Show(Show ea)
    {
        return streamShow(ea).comap(V2.toStream_());
    }

    public static Show v3Show(Show ea)
    {
        return streamShow(ea).comap(V3.toStream_());
    }

    public static Show v4Show(Show ea)
    {
        return streamShow(ea).comap(V4.toStream_());
    }

    public static Show v5Show(Show ea)
    {
        return streamShow(ea).comap(V5.toStream_());
    }

    public static Show v6Show(Show ea)
    {
        return streamShow(ea).comap(V6.toStream_());
    }

    public static Show v7Show(Show ea)
    {
        return streamShow(ea).comap(V7.toStream_());
    }

    public static Show v8Show(Show ea)
    {
        return streamShow(ea).comap(V8.toStream_());
    }

    public static Show unlineShow(Show sa)
    {
        return new Show(new F(sa) {

            public Stream f(Stream as)
            {
                return Stream.join(as.map(sa.show_()).intersperse(Stream.fromString("\n")));
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Show val$sa;

            
            {
                sa = show1;
                super();
            }
        }
);
    }

    public static Show HListShow(Show e, Show l)
    {
        return show(new F(e, l) {

            public Stream f(fj.data.hlist.HList.HCons c)
            {
                return e.show(c.head()).cons(Character.valueOf('[')).append(l.show(c.tail())).snoc(Character.valueOf(']'));
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.hlist.HList.HCons)obj);
            }

            final Show val$e;
            final Show val$l;

            
            {
                e = show1;
                l = show2;
                super();
            }
        }
);
    }

    private final F f;
    public static final Show booleanShow = anyShow();
    public static final Show byteShow = anyShow();
    public static final Show charShow = anyShow();
    public static final Show doubleShow = anyShow();
    public static final Show floatShow = anyShow();
    public static final Show intShow = anyShow();
    public static final Show bigintShow;
    public static final Show bigdecimalShow = anyShow();
    public static final Show longShow = anyShow();
    public static final Show shortShow = anyShow();
    public static final Show stringShow = anyShow();
    public static final Show stringBufferShow = anyShow();
    public static final Show stringBuilderShow = anyShow();
    public static final Show naturalShow;
    public static final Show lazyStringShow = show(new F() {

        public Stream f(LazyString string)
        {
            return string.toStream();
        }

        public volatile Object f(Object obj)
        {
            return f((LazyString)obj);
        }

    }
);
    public static final Show HListShow = showS(Function.constant("Nil"));

    static 
    {
        bigintShow = anyShow();
        naturalShow = bigintShow.comap(new F() {

            public BigInteger f(Natural natural)
            {
                return natural.bigIntegerValue();
            }

            public volatile Object f(Object obj)
            {
                return f((Natural)obj);
            }

        }
);
    }

}
