// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package fj.parser;

import fj.*;
import fj.data.*;

// Referenced classes of package fj.parser:
//            Result

public final class Parser
{
    public static final class CharsParser
    {

        public static Parser character(P1 e)
        {
            return StreamParser.element(e);
        }

        public static Parser character(Object e)
        {
            return character(P.p(e));
        }

        public static Parser character(P1 missing, F sat, char c)
        {
            return StreamParser.satisfy(missing, sat, new F(c) {

                public Boolean f(Character x)
                {
                    return Boolean.valueOf(x.charValue() == c);
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

                final char val$c;

                
                {
                    c = c1;
                    super();
                }
            }
);
        }

        public static Parser character(Object missing, F sat, char c)
        {
            return character(P.p(missing), sat, c);
        }

        public static Parser characters(P1 missing, int n)
        {
            return n > 0 ? character(missing).bind(characters(missing, n - 1), Stream.cons_()) : Parser.value(Stream.nil());
        }

        public static Parser characters(Object missing, int n)
        {
            return characters(P.p(missing), n);
        }

        public static Parser characters(P1 missing, F sat, Stream cs)
        {
            return cs.isEmpty() ? Parser.value(Stream.nil()) : character(missing, sat, ((Character)cs.head()).charValue()).bind(characters(missing, sat, (Stream)cs.tail()._1()), Stream.cons_());
        }

        public static Parser characters(Object missing, F sat, Stream cs)
        {
            return characters(P.p(missing), sat, cs);
        }

        public static Parser string(P1 missing, F sat, String s)
        {
            return characters(missing, sat, List.fromString(s).toStream()).map(new F() {

                public String f(Stream cs)
                {
                    return List.asString(cs.toList());
                }

                public volatile Object f(Object obj)
                {
                    return f((Stream)obj);
                }

            }
);
        }

        public static Parser string(Object missing, F sat, String s)
        {
            return string(P.p(missing), sat, s);
        }

        public static Parser digit(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isDigit(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
).map(new F() {

                public Digit f(Character c)
                {
                    return (Digit)Digit.fromChar(c.charValue()).some();
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser digit(Object missing, F sat)
        {
            return digit(P.p(missing), sat);
        }

        public static Parser lower(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isLowerCase(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser lower(Object missing, F sat)
        {
            return lower(P.p(missing), sat);
        }

        public static Parser upper(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isUpperCase(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser upper(Object missing, F sat)
        {
            return upper(P.p(missing), sat);
        }

        public static Parser defined(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isDefined(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser defined(Object missing, F sat)
        {
            return defined(P.p(missing), sat);
        }

        public static Parser highSurrogate(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isHighSurrogate(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser highSurrogate(Object missing, F sat)
        {
            return highSurrogate(P.p(missing), sat);
        }

        public static Parser identifierIgnorable(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isIdentifierIgnorable(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser identifierIgnorable(Object missing, F sat)
        {
            return identifierIgnorable(P.p(missing), sat);
        }

        public static Parser isoControl(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isISOControl(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser isoControl(Object missing, F sat)
        {
            return isoControl(P.p(missing), sat);
        }

        public static Parser javaIdentifierPart(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isJavaIdentifierPart(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser javaIdentifierPart(Object missing, F sat)
        {
            return javaIdentifierPart(P.p(missing), sat);
        }

        public static Parser javaIdentifierStart(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isJavaIdentifierStart(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser javaIdentifierStart(Object missing, F sat)
        {
            return javaIdentifierStart(P.p(missing), sat);
        }

        public static Parser alpha(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isLetter(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser alpha(Object missing, F sat)
        {
            return alpha(P.p(missing), sat);
        }

        public static Parser alphaNum(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isLetterOrDigit(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser alphaNum(Object missing, F sat)
        {
            return alphaNum(P.p(missing), sat);
        }

        public static Parser lowSurrogate(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isLowSurrogate(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser lowSurrogate(Object missing, F sat)
        {
            return lowSurrogate(P.p(missing), sat);
        }

        public static Parser mirrored(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isMirrored(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser mirrored(Object missing, F sat)
        {
            return mirrored(P.p(missing), sat);
        }

        public static Parser space(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isSpaceChar(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser space(Object missing, F sat)
        {
            return space(P.p(missing), sat);
        }

        public static Parser titleCase(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isTitleCase(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser titleCase(Object missing, F sat)
        {
            return titleCase(P.p(missing), sat);
        }

        public static Parser unicodeIdentiferPart(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isUnicodeIdentifierPart(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser unicodeIdentiferPart(Object missing, F sat)
        {
            return unicodeIdentiferPart(P.p(missing), sat);
        }

        public static Parser unicodeIdentiferStart(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isUnicodeIdentifierStart(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser unicodeIdentiferStart(Object missing, F sat)
        {
            return unicodeIdentiferStart(P.p(missing), sat);
        }

        public static Parser whitespace(P1 missing, F sat)
        {
            return StreamParser.satisfy(missing, sat, new F() {

                public Boolean f(Character c)
                {
                    return Boolean.valueOf(Character.isWhitespace(c.charValue()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Character)obj);
                }

            }
);
        }

        public static Parser whitespace(Object missing, F sat)
        {
            return whitespace(P.p(missing), sat);
        }

        private CharsParser()
        {
        }
    }

    public static final class StreamParser
    {

        public static Parser element(P1 e)
        {
            return Parser.parser(new F(e) {

                public Validation f(Stream is)
                {
                    return is.isEmpty() ? Validation.fail(e._1()) : Validation.success(Result.result(is.tail()._1(), is.head()));
                }

                public volatile Object f(Object obj)
                {
                    return f((Stream)obj);
                }

                final P1 val$e;

                
                {
                    e = p1;
                    super();
                }
            }
);
        }

        public static Parser element(Object e)
        {
            return element(P.p(e));
        }

        public static Parser satisfy(P1 missing, F sat, F f)
        {
            return element(missing).bind(new F(f, sat) {

                public Parser f(Object x)
                {
                    return ((Boolean)f.f(x)).booleanValue() ? Parser.value(x) : Parser.fail(sat.f(x));
                }

                public volatile Object f(Object obj)
                {
                    return f(obj);
                }

                final F val$f;
                final F val$sat;

                
                {
                    f = f1;
                    sat = f2;
                    super();
                }
            }
);
        }

        public static Parser satisfy(Object missing, F sat, F f)
        {
            return satisfy(P.p(missing), sat, f);
        }

        private StreamParser()
        {
        }
    }


    private Parser(F f)
    {
        this.f = f;
    }

    public Validation parse(Object i)
    {
        return (Validation)f.f(i);
    }

    public Parser xmap(final F f, final F g)
    {
        return parser(new F() {

            public Validation f(Object z)
            {
                return parse(g.f(z)).map(new F() {

                    public Result f(Result r)
                    {
                        return r.mapRest(_cls1.this.f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$g;
            final F val$f;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                g = f1;
                f = f2;
                super();
            }
        }
);
    }

    public Parser map(final F f)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return parse(i).map(new F() {

                    public Result f(Result r)
                    {
                        return r.mapValue(_cls2.this.f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                f = f1;
                super();
            }
        }
);
    }

    public Parser filter(final F f, final Object e)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return parse(i).bind(new F() {

                    public Validation f(Result r)
                    {
                        Object v = r.value();
                        return ((Boolean)_cls3.this.f.f(v)).booleanValue() ? Validation.success(Result.result(r.rest(), v)) : Validation.fail(e);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final Object val$e;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                f = f1;
                e = obj;
                super();
            }
        }
);
    }

    public Parser bind(final F f)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return parse(i).bind(new F() {

                    public Validation f(Result r)
                    {
                        return ((Parser)_cls4.this.f.f(r.value())).parse(r.rest());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                f = f1;
                super();
            }
        }
);
    }

    public Parser bind(Parser pb, F f)
    {
        return pb.apply(map(f));
    }

    public Parser bind(Parser pb, Parser pc, F f)
    {
        return pc.apply(bind(pb, f));
    }

    public Parser bind(Parser pb, Parser pc, Parser pd, F f)
    {
        return pd.apply(bind(pb, pc, f));
    }

    public Parser bind(Parser pb, Parser pc, Parser pd, Parser pe, F f)
    {
        return pe.apply(bind(pb, pc, pd, f));
    }

    public Parser bind(Parser pb, Parser pc, Parser pd, Parser pe, Parser pf, F f)
    {
        return pf.apply(bind(pb, pc, pd, pe, f));
    }

    public Parser bind(Parser pb, Parser pc, Parser pd, Parser pe, Parser pf, Parser pg, F f)
    {
        return pg.apply(bind(pb, pc, pd, pe, pf, f));
    }

    public Parser bind(Parser pb, Parser pc, Parser pd, Parser pe, Parser pf, Parser pg, Parser ph, 
            F f)
    {
        return ph.apply(bind(pb, pc, pd, pe, pf, pg, f));
    }

    public Parser sequence(final Parser p)
    {
        return bind(new F() {

            public Parser f(Object a)
            {
                return p;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Parser val$p;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                p = parser1;
                super();
            }
        }
);
    }

    public Parser apply(Parser p)
    {
        return p.bind(new F() {

            public Parser f(F f)
            {
                return map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                super();
            }
        }
);
    }

    public Parser or(final P1 alt)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return parse(i).f().sequence(((Parser)alt._1()).parse(i));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final P1 val$alt;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                alt = p1;
                super();
            }
        }
);
    }

    public Parser or(Parser alt)
    {
        return or(P.p(alt));
    }

    public Parser or(final P1 alt, final Semigroup s)
    {
        return parser(new F() {

            public Validation f(final Object i)
            {
                return parse(i).f().bind(new F() {

                    public Validation f(Object e)
                    {
                        return ((Parser)alt._1()).parse(i).f().map(s.sum(e));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$i;
                    final _cls8 this$1;

                    
                    {
                        this.this$1 = _cls8.this;
                        i = obj;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final P1 val$alt;
            final Semigroup val$s;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                alt = p1;
                s = semigroup;
                super();
            }
        }
);
    }

    public Parser or(Parser alt, Semigroup s)
    {
        return or(P.p(alt), s);
    }

    public Parser not(final P1 e)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return parse(i).isFail() ? Validation.success(Result.result(i, Unit.unit())) : Validation.fail(e._1());
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final P1 val$e;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                e = p1;
                super();
            }
        }
);
    }

    public Parser not(Object e)
    {
        return not(P.p(e));
    }

    public Parser repeat()
    {
        return repeat1().or(new P1() {

            public Parser _1()
            {
                return Parser.value(Stream.nil());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                super();
            }
        }
);
    }

    public Parser repeat1()
    {
        return bind(new F() {

            public Parser f(final Object a)
            {
                return repeat().map(new F() {

                    public Stream f(Stream as)
                    {
                        return as.cons(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final Object val$a;
                    final _cls11 this$1;

                    
                    {
                        this.this$1 = _cls11.this;
                        a = obj;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                super();
            }
        }
);
    }

    public Parser mapError(final F f)
    {
        return parser(new F() {

            public Validation f(Object i)
            {
                return ((Validation)Parser.this.f.f(i)).f().map(f);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final Parser this$0;

            
            {
                this.this$0 = Parser.this;
                f = f1;
                super();
            }
        }
);
    }

    public static Parser parser(F f)
    {
        return new Parser(f);
    }

    public static Parser value(Object a)
    {
        return parser(new F(a) {

            public Validation f(Object i)
            {
                return Validation.success(Result.result(i, a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
);
    }

    public static Parser fail(Object e)
    {
        return parser(new F(e) {

            public Validation f(Object i)
            {
                return Validation.fail(e);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$e;

            
            {
                e = obj;
                super();
            }
        }
);
    }

    public static Parser sequence(List ps)
    {
        return ps.isEmpty() ? value(List.nil()) : ((Parser)ps.head()).bind(new F(ps) {

            public Parser f(Object a)
            {
                return Parser.sequence(ps.tail()).map(List.cons_(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final List val$ps;

            
            {
                ps = list;
                super();
            }
        }
);
    }

    private final F f;

}
