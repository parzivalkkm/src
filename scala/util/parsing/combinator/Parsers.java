// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parsers.scala

package scala.util.parsing.combinator;

import scala.*;
import scala.collection.Iterator;
import scala.collection.LinearSeqOptimized;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.ListBuffer;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.sys.package$;
import scala.util.DynamicVariable;
import scala.util.parsing.input.*;

public interface Parsers
{
    public class Error. extends AbstractFunction2
        implements Serializable
    {

        public final String toString()
        {
            return "Error";
        }

        public Error apply(String msg, Reader next)
        {
            return $outer. new Error(msg, next);
        }

        public Option unapply(Error x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.msg(), x$0.next())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Error();
        }

        public volatile Object apply(Object v1, Object v2)
        {
            return apply((String)v1, (Reader)v2);
        }

        private final Parsers $outer;

        public Error.()
        {
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                return;
            }
        }
    }

    public class Error extends NoSuccess
        implements Product, Serializable
    {

        public String msg()
        {
            return super.msg();
        }

        public Reader next()
        {
            return super.next();
        }

        public String toString()
        {
            return (new StringBuilder()).append("[").append(next().pos()).append("] error: ").append(msg()).append("\n\n").append(next().pos().longString()).toString();
        }

        public ParseResult append(Function0 a)
        {
            return this;
        }

        public Error copy(String msg, Reader next)
        {
            return scala$util$parsing$combinator$Parsers$Error$$$outer(). new Error(msg, next);
        }

        public String copy$default$1()
        {
            return msg();
        }

        public Reader copy$default$2()
        {
            return next();
        }

        public String productPrefix()
        {
            return "Error";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            next();
              goto _L4
_L2:
            msg();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Error;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Error) && ((Error)x$1).scala$util$parsing$combinator$Parsers$Error$$$outer() == scala$util$parsing$combinator$Parsers$Error$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            Error error;
            String s1;
            error = (Error)x$1;
            s1 = msg();
            s1;
            s1;
            s = error.msg();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 117;
               goto _L8 _L7
_L8:
            Reader reader;
            Reader reader1 = next();
            reader1;
            reader1;
            reader = error.next();
            JVM INSTR ifnonnull 96;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(reader == null) goto _L11; else goto _L7
_L10:
            reader;
            equals();
            JVM INSTR ifeq 117;
               goto _L11 _L7
_L11:
            if(!error.canEqual(this)) goto _L7; else goto _L12
_L12:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L13
_L4:
            false;
_L13:
            return;
        }

        public Parsers scala$util$parsing$combinator$Parsers$Error$$$outer()
        {
            return $outer;
        }

        public Error(String msg, Reader next)
        {
            super(msg, next);
            scala.Product.class.$init$(this);
        }
    }

    public abstract class Parser
        implements Function1
    {

        public boolean apply$mcZD$sp(double v1)
        {
            return scala.Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return scala.Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return scala.Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return scala.Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return scala.Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            scala.Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return scala.Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return scala.Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return scala.Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return scala.Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return scala.Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            scala.Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return scala.Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return scala.Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return scala.Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return scala.Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return scala.Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            scala.Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            scala.Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return scala.Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen(Function1 g)
        {
            return scala.Function1.class.andThen(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVJ$sp(this, g);
        }

        private String name()
        {
            return name;
        }

        private void name_$eq(String x$1)
        {
            name = x$1;
        }

        public Parser named(String n)
        {
            name_$eq(n);
            return this;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Parser (").append(name()).append(")").toString();
        }

        public abstract ParseResult apply(Reader reader);

        public Parser flatMap(Function1 f)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(f) {

                public final ParseResult apply(Reader in)
                {
                    return $outer.apply(in).flatMapWithNext(f$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final Function1 f$1;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.f$1 = f$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser map(Function1 f)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(f) {

                public final ParseResult apply(Reader in)
                {
                    return $outer.apply(in).map(f$2);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final Function1 f$2;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.f$2 = f$2;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser filter(Function1 p)
        {
            return withFilter(p);
        }

        public Parser withFilter(Function1 p)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(p) {

                public final ParseResult apply(Reader in)
                {
                    return $outer.apply(in).filterWithError(p$1, new Serializable() {

                        public final String apply(Object x$1)
                        {
                            return (new StringBuilder()).append("Input doesn't match filter: ").append(x$1).toString();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
, in);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final Function1 p$1;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.p$1 = p$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser append(Function0 p0)
        {
            ObjectRef p$lzy = new ObjectRef(null);
            VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(p0, p$lzy, bitmap$0) {

                public final ParseResult apply(Reader in)
                {
                    return $outer.apply(in).append(new Serializable(in) {

                        public final ParseResult apply()
                        {
                            return $outer.outer._mth2($outer._fld1, $outer._fld1, $outer._fld1).apply(in$2);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun.append._cls1 $outer;
                        private final Reader in$2;

                        public 
                        {
                            if(.anonfun.append._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.append._cls1.this;
                                this.in$2 = in$2;
                                super();
                                return;
                            }
                        }
                    }
);
                }

                public Parser scala$util$parsing$combinator$Parsers$Parser$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                public final Parser $outer;
                public final Function0 p0$1;
                public final ObjectRef p$lzy$1;
                public final VolatileByteRef bitmap$0$1;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.p0$1 = p0$1;
                        this.p$lzy$1 = p$lzy$1;
                        this.bitmap$0$1 = bitmap$0$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser $tilde(Function0 q)
        {
            ObjectRef p$lzy = new ObjectRef(null);
            VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
            return flatMap(new Serializable(q, p$lzy, bitmap$0) {

                public final Parser apply(Object a)
                {
                    return $outer._mth3(q$1, p$lzy$2, bitmap$0$2).map(new Serializable(a) {

                        public final .tilde apply(Object b)
                        {
                            return $outer.outer.outer(). new .tilde(a$1, b);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun..tilde._cls1 $outer;
                        private final Object a$1;

                        public 
                        {
                            if(.anonfun..tilde._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun..tilde._cls1.this;
                                this.a$1 = a$1;
                                super();
                                return;
                            }
                        }
                    }
);
                }

                public Parser scala$util$parsing$combinator$Parsers$Parser$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                public final Parser $outer;
                private final Function0 q$1;
                private final ObjectRef p$lzy$2;
                private final VolatileByteRef bitmap$0$2;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.q$1 = q$1;
                        this.p$lzy$2 = p$lzy$2;
                        this.bitmap$0$2 = bitmap$0$2;
                        super();
                        return;
                    }
                }
            }
).named("~");
        }

        public Parser $tilde$greater(Function0 q)
        {
            ObjectRef p$lzy = new ObjectRef(null);
            VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
            return flatMap(new Serializable(q, p$lzy, bitmap$0) {

                public final Parser apply(Object a)
                {
                    return $outer._mth4(q$2, p$lzy$3, bitmap$0$3).map(new Serializable() {

                        public final Object apply(Object b)
                        {
                            return b;
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final Function0 q$2;
                private final ObjectRef p$lzy$3;
                private final VolatileByteRef bitmap$0$3;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.q$2 = q$2;
                        this.p$lzy$3 = p$lzy$3;
                        this.bitmap$0$3 = bitmap$0$3;
                        super();
                        return;
                    }
                }
            }
).named("~>");
        }

        public Parser $less$tilde(Function0 q)
        {
            ObjectRef p$lzy = new ObjectRef(null);
            VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
            return flatMap(new Serializable(q, p$lzy, bitmap$0) {

                public final Parser apply(Object a)
                {
                    return $outer._mth5(q$3, p$lzy$4, bitmap$0$4).map(new Serializable(a) {

                        public final Object apply(Object b)
                        {
                            return a$2;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Object a$2;

                        public 
                        {
                            this.a$2 = a$2;
                            super();
                        }
                    }
);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final Function0 q$3;
                private final ObjectRef p$lzy$4;
                private final VolatileByteRef bitmap$0$4;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.q$3 = q$3;
                        this.p$lzy$4 = p$lzy$4;
                        this.bitmap$0$4 = bitmap$0$4;
                        super();
                        return;
                    }
                }
            }
).named("<~");
        }

        public Parser $tilde$bang(Function0 p)
        {
            return (Parser)scala$util$parsing$combinator$Parsers$Parser$$$outer().OnceParser(flatMap(new Serializable(p) {

                public final Parser apply(Object a)
                {
                    return $outer.outer().commit(p$6).map(new Serializable(a) {

                        public final .tilde apply(Object b)
                        {
                            return $outer.outer.outer(). new .tilde(a$3, b);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun..tilde.bang._cls1 $outer;
                        private final Object a$3;

                        public 
                        {
                            if(.anonfun..tilde.bang._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun..tilde.bang._cls1.this;
                                this.a$3 = a$3;
                                super();
                                return;
                            }
                        }
                    }
);
                }

                public Parser scala$util$parsing$combinator$Parsers$Parser$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                public final Parser $outer;
                private final Function0 p$6;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.p$6 = p$6;
                        super();
                        return;
                    }
                }
            }
).named("~!"));
        }

        public Parser $bar(Function0 q)
        {
            return append(q).named("|");
        }

        public Parser $bar$bar$bar(Function0 q0)
        {
            return new Parser(q0) {

                private Parser q$lzycompute()
                {
                    .anon._cls4 _lcls4 = this;
                    JVM INSTR monitorenter ;
                    if(!bitmap$0)
                    {
                        q = (Parser)q0$1.apply();
                        bitmap$0 = true;
                    }
                    this;
                    JVM INSTR monitorexit ;
                    q0$1 = null;
                    return q;
                    _lcls4;
                    JVM INSTR monitorexit ;
                    throw ;
                }

                private Parser q()
                {
                    return bitmap$0 ? q : q$lzycompute();
                }

                public ParseResult apply(Reader in)
                {
                    Tuple2 tuple2;
label0:
                    {
                        Object obj;
label1:
                        {
                            ParseResult res1 = $outer.apply(in);
                            ParseResult res2 = q().apply(in);
                            tuple2 = new Tuple2(res1, res2);
                            if(tuple2 != null && (tuple2._1() instanceof Success))
                            {
                                Success success1 = (Success)tuple2._1();
                                if(tuple2._2() instanceof Success)
                                {
                                    Success success2 = (Success)tuple2._2();
                                    obj = success2.next().pos().$less(success1.next().pos()) ? ((Object) (success1)) : ((Object) (success2));
                                    break label1;
                                }
                            }
                            if(tuple2 != null && (tuple2._1() instanceof Success))
                            {
                                Success success3 = (Success)tuple2._1();
                                obj = success3;
                            } else
                            if(tuple2 != null && (tuple2._2() instanceof Success))
                            {
                                Success success4 = (Success)tuple2._2();
                                obj = success4;
                            } else
                            if(tuple2 != null && (tuple2._1() instanceof Error))
                            {
                                Error error = (Error)tuple2._1();
                                obj = error;
                            } else
                            {
                                if(tuple2 == null || !(tuple2._1() instanceof Failure))
                                    break label0;
                                Failure failure1 = (Failure)tuple2._1();
                                Option option = $outer.outer().NoSuccess().unapply((ParseResult)tuple2._2());
                                if(option.isEmpty())
                                    break label0;
                                obj = ((Reader)((Tuple2)option.get())._2()).pos().$less(failure1.next().pos()) ? ((Object) (failure1)) : ((Object) ((ParseResult)tuple2._2()));
                            }
                        }
                        return ((ParseResult) (obj));
                    }
                    throw new MatchError(tuple2);
                }

                public String toString()
                {
                    return "|||";
                }

                public volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                private Parser q;
                private final Parser $outer;
                private final Function0 q0$1;
                private volatile boolean bitmap$0;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.q0$1 = q0$1;
                        super(outer());
                        return;
                    }
                }
            }
;
        }

        public Parser $up$up(Function1 f)
        {
            return map(f).named((new StringBuilder()).append(toString()).append("^^").toString());
        }

        public Parser $up$up$up(Function0 v)
        {
            return (new Parser(v) {

                private Object v0$lzycompute()
                {
                    .anon._cls5 _lcls5 = this;
                    JVM INSTR monitorenter ;
                    if(!bitmap$0)
                    {
                        v0 = v$1.apply();
                        bitmap$0 = true;
                    }
                    this;
                    JVM INSTR monitorexit ;
                    v$1 = null;
                    return v0;
                    _lcls5;
                    JVM INSTR monitorexit ;
                    throw ;
                }

                public Object v0()
                {
                    return bitmap$0 ? v0 : v0$lzycompute();
                }

                public ParseResult apply(Reader in)
                {
                    return $outer.apply(in).map(new Serializable() {

                        public final Object apply(Object x)
                        {
                            return $outer.v0();
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anon._cls5 $outer;

                        public 
                        {
                            if(.anon._cls5.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anon._cls5.this;
                                super();
                                return;
                            }
                        }
                    }
);
                }

                public volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                private Object v0;
                private final Parser $outer;
                private final Function0 v$1;
                private volatile boolean bitmap$0;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.v$1 = v$1;
                        super(outer());
                        return;
                    }
                }
            }
).named((new StringBuilder()).append(toString()).append("^^^").toString());
        }

        public Parser $up$qmark(PartialFunction f, Function1 error)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(f, error) {

                public final ParseResult apply(Reader in)
                {
                    return $outer.apply(in).mapPartial(f$3, error$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final PartialFunction f$3;
                private final Function1 error$1;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.f$3 = f$3;
                        this.error$1 = error$1;
                        super();
                        return;
                    }
                }
            }
).named((new StringBuilder()).append(toString()).append("^?").toString());
        }

        public Parser $up$qmark(PartialFunction f)
        {
            return $up$qmark(f, ((Function1) (new Serializable() {

                public final String apply(Object r)
                {
                    return (new StringBuilder()).append("Constructor function not defined at ").append(r).toString();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;

            }
)));
        }

        public Parser into(Function1 fq)
        {
            return flatMap(fq);
        }

        public Parser $greater$greater(Function1 fq)
        {
            return into(fq);
        }

        public Parser $times()
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().rep(new Serializable() {

                public final Parser apply()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser $times(Function0 sep)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().chainl1(new Serializable() {

                public final Parser apply()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
, sep);
        }

        public Parser $plus()
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().rep1(new Serializable() {

                public final Parser apply()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser $qmark()
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().opt(new Serializable() {

                public final Parser apply()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser withFailureMessage(String msg)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(msg) {

                public final ParseResult apply(Reader in)
                {
                    ParseResult parseresult = $outer.apply(in);
                    Object obj;
                    if(parseresult instanceof Failure)
                    {
                        Failure failure1 = (Failure)parseresult;
                        obj = $outer.outer(). new Failure(msg$1, failure1.next());
                    } else
                    {
                        obj = parseresult;
                    }
                    return ((ParseResult) (obj));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final String msg$1;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.msg$1 = msg$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parser withErrorMessage(String msg)
        {
            return scala$util$parsing$combinator$Parsers$Parser$$$outer().Parser(new Serializable(msg) {

                public final ParseResult apply(Reader in)
                {
                    ParseResult parseresult = $outer.apply(in);
                    Object obj;
                    if(parseresult instanceof Error)
                    {
                        Error error = (Error)parseresult;
                        obj = $outer.outer(). new Error(msg$2, error.next());
                    } else
                    {
                        obj = parseresult;
                    }
                    return ((ParseResult) (obj));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Reader)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;
                private final String msg$2;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        this.msg$2 = msg$2;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Parsers scala$util$parsing$combinator$Parsers$Parser$$$outer()
        {
            return $outer;
        }

        private final Parser p$lzycompute$1(Function0 p0$1, ObjectRef p$lzy$1, VolatileByteRef bitmap$0$1)
        {
            Parser parser = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0$1.elem & 1) == 0)
            {
                p$lzy$1.elem = (Parser)p0$1.apply();
                bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return (Parser)p$lzy$1.elem;
            parser;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final Parser scala$util$parsing$combinator$Parsers$Parser$$p$2(Function0 p0$1, ObjectRef p$lzy$1, VolatileByteRef bitmap$0$1)
        {
            return (byte)(bitmap$0$1.elem & 1) != 0 ? (Parser)p$lzy$1.elem : p$lzycompute$1(p0$1, p$lzy$1, bitmap$0$1);
        }

        private final Parser p$lzycompute$2(Function0 q$1, ObjectRef p$lzy$2, VolatileByteRef bitmap$0$2)
        {
            Parser parser = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0$2.elem & 1) == 0)
            {
                p$lzy$2.elem = (Parser)q$1.apply();
                bitmap$0$2.elem = (byte)(bitmap$0$2.elem | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return (Parser)p$lzy$2.elem;
            parser;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final Parser scala$util$parsing$combinator$Parsers$Parser$$p$3(Function0 q$1, ObjectRef p$lzy$2, VolatileByteRef bitmap$0$2)
        {
            return (byte)(bitmap$0$2.elem & 1) != 0 ? (Parser)p$lzy$2.elem : p$lzycompute$2(q$1, p$lzy$2, bitmap$0$2);
        }

        private final Parser p$lzycompute$3(Function0 q$2, ObjectRef p$lzy$3, VolatileByteRef bitmap$0$3)
        {
            Parser parser = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0$3.elem & 1) == 0)
            {
                p$lzy$3.elem = (Parser)q$2.apply();
                bitmap$0$3.elem = (byte)(bitmap$0$3.elem | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return (Parser)p$lzy$3.elem;
            parser;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final Parser scala$util$parsing$combinator$Parsers$Parser$$p$4(Function0 q$2, ObjectRef p$lzy$3, VolatileByteRef bitmap$0$3)
        {
            return (byte)(bitmap$0$3.elem & 1) != 0 ? (Parser)p$lzy$3.elem : p$lzycompute$3(q$2, p$lzy$3, bitmap$0$3);
        }

        private final Parser p$lzycompute$4(Function0 q$3, ObjectRef p$lzy$4, VolatileByteRef bitmap$0$4)
        {
            Parser parser = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0$4.elem & 1) == 0)
            {
                p$lzy$4.elem = (Parser)q$3.apply();
                bitmap$0$4.elem = (byte)(bitmap$0$4.elem | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return (Parser)p$lzy$4.elem;
            parser;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final Parser scala$util$parsing$combinator$Parsers$Parser$$p$5(Function0 q$3, ObjectRef p$lzy$4, VolatileByteRef bitmap$0$4)
        {
            return (byte)(bitmap$0$4.elem & 1) != 0 ? (Parser)p$lzy$4.elem : p$lzycompute$4(q$3, p$lzy$4, bitmap$0$4);
        }

        private String name;
        public final Parsers $outer;

        public Parser()
        {
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                scala.Function1.class.$init$(this);
                name = "";
                return;
            }
        }
    }

    public class .tilde
        implements Product, Serializable
    {

        public Object _1()
        {
            return _1;
        }

        public Object _2()
        {
            return _2;
        }

        public String toString()
        {
            return (new StringBuilder()).append("(").append(_1()).append("~").append(_2()).append(")").toString();
        }

        public .tilde copy(Object _1, Object _2)
        {
            return scala$util$parsing$combinator$Parsers$$tilde$$$outer(). new .tilde(_1, _2);
        }

        public Object copy$default$1()
        {
            return _1();
        }

        public Object copy$default$2()
        {
            return _2();
        }

        public String productPrefix()
        {
            return "~";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            _2();
              goto _L4
_L2:
            _1();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof .tilde;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof .tilde) && ((.tilde)x$1).scala$util$parsing$combinator$Parsers$$tilde$$$outer() == scala$util$parsing$combinator$Parsers$$tilde$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            .tilde tilde1;
            Object obj4;
            tilde1 = (.tilde)x$1;
            obj4 = _1();
            obj1 = tilde1._1();
            obj = obj4;
            if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
            Object obj2;
            Object obj3;
            Object obj5;
            obj5 = _2();
            obj3 = tilde1._2();
            obj2 = obj5;
            if((obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) || !tilde1.canEqual(this)) goto _L6; else goto _L7
_L7:
            if(true) goto _L2; else goto _L4
_L6:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L8
_L4:
            false;
_L8:
            return;
        }

        public Parsers scala$util$parsing$combinator$Parsers$$tilde$$$outer()
        {
            return $outer;
        }

        private final Object _1;
        private final Object _2;
        public final Parsers $outer;

        public .tilde(Object _1, Object _2)
        {
            this._1 = _1;
            this._2 = _2;
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class Success.
        implements Serializable
    {

        public final String toString()
        {
            return "Success";
        }

        public Success apply(Object result, Reader next)
        {
            return $outer. new Success(result, next);
        }

        public Option unapply(Success x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.result(), x$0.next())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Success();
        }

        private final Parsers $outer;

        public Success.()
        {
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                return;
            }
        }
    }

    public class Failure. extends AbstractFunction2
        implements Serializable
    {

        public final String toString()
        {
            return "Failure";
        }

        public Failure apply(String msg, Reader next)
        {
            return $outer. new Failure(msg, next);
        }

        public Option unapply(Failure x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.msg(), x$0.next())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Failure();
        }

        public volatile Object apply(Object v1, Object v2)
        {
            return apply((String)v1, (Reader)v2);
        }

        private final Parsers $outer;

        public Failure.()
        {
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                return;
            }
        }
    }

    public class Success extends ParseResult
        implements Product, Serializable
    {

        public Object result()
        {
            return result;
        }

        public Reader next()
        {
            return next;
        }

        public Success map(Function1 f)
        {
            return scala$util$parsing$combinator$Parsers$Success$$$outer(). new Success(f.apply(result()), next());
        }

        public ParseResult mapPartial(PartialFunction f, Function1 error)
        {
            return ((ParseResult) (f.isDefinedAt(result()) ? scala$util$parsing$combinator$Parsers$Success$$$outer(). new Success(f.apply(result()), next()) : scala$util$parsing$combinator$Parsers$Success$$$outer(). new Failure((String)error.apply(result()), next())));
        }

        public ParseResult flatMapWithNext(Function1 f)
        {
            return (ParseResult)((Function1)f.apply(result())).apply(next());
        }

        public ParseResult filterWithError(Function1 p, Function1 error, Reader position)
        {
            return ((ParseResult) (BoxesRunTime.unboxToBoolean(p.apply(result())) ? this : scala$util$parsing$combinator$Parsers$Success$$$outer(). new Failure((String)error.apply(result()), position)));
        }

        public ParseResult append(Function0 a)
        {
            return this;
        }

        public Object get()
        {
            return result();
        }

        public String toString()
        {
            return (new StringBuilder()).append("[").append(next().pos()).append("] parsed: ").append(result()).toString();
        }

        public boolean successful()
        {
            return successful;
        }

        public Success copy(Object result, Reader next)
        {
            return scala$util$parsing$combinator$Parsers$Success$$$outer(). new Success(result, next);
        }

        public Object copy$default$1()
        {
            return result();
        }

        public Reader copy$default$2()
        {
            return next();
        }

        public String productPrefix()
        {
            return "Success";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            next();
              goto _L4
_L2:
            result();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Success;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Success) && ((Success)x$1).scala$util$parsing$combinator$Parsers$Success$$$outer() == scala$util$parsing$combinator$Parsers$Success$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            Success success1;
            Object obj2;
            success1 = (Success)x$1;
            obj2 = result();
            obj1 = success1.result();
            obj = obj2;
            if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
            Reader reader;
            Reader reader1 = next();
            reader1;
            reader1;
            reader = success1.next();
            JVM INSTR ifnonnull 144;
               goto _L7 _L8
_L7:
            JVM INSTR pop ;
            if(reader == null) goto _L9; else goto _L6
_L8:
            reader;
            equals();
            JVM INSTR ifeq 165;
               goto _L9 _L6
_L9:
            if(!success1.canEqual(this)) goto _L6; else goto _L10
_L10:
            if(true) goto _L2; else goto _L4
_L6:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L11
_L4:
            false;
_L11:
            return;
        }

        public Parsers scala$util$parsing$combinator$Parsers$Success$$$outer()
        {
            return $outer;
        }

        public volatile ParseResult map(Function1 f)
        {
            return map(f);
        }

        private final Object result;
        private final Reader next;
        private final boolean successful = true;

        public Success(Object result, Reader next)
        {
            this.result = result;
            this.next = next;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public class Failure extends NoSuccess
        implements Product, Serializable
    {

        public String msg()
        {
            return super.msg();
        }

        public Reader next()
        {
            return super.next();
        }

        public String toString()
        {
            return (new StringBuilder()).append("[").append(next().pos()).append("] failure: ").append(msg()).append("\n\n").append(next().pos().longString()).toString();
        }

        public ParseResult append(Function0 a)
        {
            ParseResult alt;
label0:
            {
                alt = (ParseResult)a.apply();
                Object obj;
                if(alt instanceof Success)
                {
                    obj = alt;
                } else
                {
                    if(!(alt instanceof NoSuccess))
                        break label0;
                    obj = alt.next().pos().$less(next().pos()) ? ((Object) (this)) : ((Object) (alt));
                }
                return ((ParseResult) (obj));
            }
            throw new MatchError(alt);
        }

        public Failure copy(String msg, Reader next)
        {
            return scala$util$parsing$combinator$Parsers$Failure$$$outer(). new Failure(msg, next);
        }

        public String copy$default$1()
        {
            return msg();
        }

        public Reader copy$default$2()
        {
            return next();
        }

        public String productPrefix()
        {
            return "Failure";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            next();
              goto _L4
_L2:
            msg();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Failure;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Failure) && ((Failure)x$1).scala$util$parsing$combinator$Parsers$Failure$$$outer() == scala$util$parsing$combinator$Parsers$Failure$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            Failure failure1;
            String s1;
            failure1 = (Failure)x$1;
            s1 = msg();
            s1;
            s1;
            s = failure1.msg();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 117;
               goto _L8 _L7
_L8:
            Reader reader;
            Reader reader1 = next();
            reader1;
            reader1;
            reader = failure1.next();
            JVM INSTR ifnonnull 96;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(reader == null) goto _L11; else goto _L7
_L10:
            reader;
            equals();
            JVM INSTR ifeq 117;
               goto _L11 _L7
_L11:
            if(!failure1.canEqual(this)) goto _L7; else goto _L12
_L12:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L13
_L4:
            false;
_L13:
            return;
        }

        public Parsers scala$util$parsing$combinator$Parsers$Failure$$$outer()
        {
            return $outer;
        }

        public Failure(String msg, Reader next)
        {
            super(msg, next);
            scala.Product.class.$init$(this);
        }
    }

    public abstract class NoSuccess extends ParseResult
    {

        public String msg()
        {
            return msg;
        }

        public Reader next()
        {
            return next;
        }

        public boolean successful()
        {
            return successful;
        }

        public NoSuccess map(Function1 f)
        {
            return this;
        }

        public ParseResult mapPartial(PartialFunction f, Function1 error)
        {
            return this;
        }

        public ParseResult flatMapWithNext(Function1 f)
        {
            return this;
        }

        public ParseResult filterWithError(Function1 p, Function1 error, Reader position)
        {
            return this;
        }

        public Nothing$ get()
        {
            return package$.MODULE$.error("No result when parsing failed");
        }

        public Parsers scala$util$parsing$combinator$Parsers$NoSuccess$$$outer()
        {
            return $outer;
        }

        public volatile Object get()
        {
            throw get();
        }

        public volatile ParseResult map(Function1 f)
        {
            return map(f);
        }

        private final String msg;
        private final Reader next;
        private final boolean successful;

        public NoSuccess(String msg, Reader next)
        {
label0:
            {
label1:
                {
label2:
                    {
                        this.msg = msg;
                        this.next = next;
                        super();
                        successful = false;
                        Option option;
                        if(!(option = (Option)scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().value()).isEmpty())
                        {
                            NoSuccess nosuccess = (NoSuccess)option.get();
                            if(next().pos().$less(nosuccess.next().pos()))
                                break label2;
                        }
                        if(false)
                            break label0;
                        break label1;
                    }
                    if(true)
                        break label0;
                }
                scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().value_$eq(new Some(this));
            }
        }
    }

    public class NoSuccess.
    {

        public Option unapply(ParseResult x)
        {
            Object obj;
            if(x instanceof Failure)
            {
                Failure failure1 = (Failure)x;
                obj = new Some(new Tuple2(failure1.msg(), failure1.next()));
            } else
            if(x instanceof Error)
            {
                Error error = (Error)x;
                obj = new Some(new Tuple2(error.msg(), error.next()));
            } else
            {
                obj = None$.MODULE$;
            }
            return ((Option) (obj));
        }

        public NoSuccess.()
        {
        }
    }

    public interface OnceParser
    {

        public abstract Parser $tilde(Function0 function0);

        public abstract Parsers scala$util$parsing$combinator$Parsers$OnceParser$$$outer();

        // Unreferenced inner class scala/util/parsing/combinator/Parsers$OnceParser$$anonfun$$tilde$2

/* anonymous class */
        public class .anonfun..tilde._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Parser apply(Object a)
            {
                return $outer.outer().commit(p$19).map(new Serializable(a) {

                    public final .tilde apply(Object b)
                    {
        public class .anonfun..tilde._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Parser apply(Object a)
            {
                return $outer.outer().commit(p$19).map(new Serializable(a)                         return $outer.outer.outer(). new .tilde(a$4, b);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun..tilde._cls2 $outer;
                    private final Object a$4;

                        public 
                        {
                            if(.anonfun..tilde._cls2.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun..tilde._cls2.this;
                                this.a$4 = a$4;
                                super();
                                return;
                            }
                        }
                }
);
            }

            public OnceParser scala$util$parsing$combinator$Parsers$OnceParser$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            public final OnceParser $outer;
            private final Function0 p$19;

                public 
                {
                    if(OnceParser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = OnceParser.this;
                        this.p$19 = p$19;
                        super();
                        return;
                    }
                }
        }

    }

    public abstract class ParseResult
    {

        public abstract ParseResult map(Function1 function1);

        public abstract ParseResult mapPartial(PartialFunction partialfunction, Function1 function1);

        public abstract ParseResult flatMapWithNext(Function1 function1);

        public abstract ParseResult filterWithError(Function1 function1, Function1 function1_1, Reader reader);

        public abstract ParseResult append(Function0 function0);

        public boolean isEmpty()
        {
            return !successful();
        }

        public abstract Object get();

        public Object getOrElse(Function0 default)
        {
            return isEmpty() ? default.apply() : get();
        }

        public abstract Reader next();

        public abstract boolean successful();

        public Parsers scala$util$parsing$combinator$Parsers$ParseResult$$$outer()
        {
            return $outer;
        }

        public final Parsers $outer;

        public ParseResult()
        {
            if(Parsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Parsers.this;
                super();
                return;
            }
        }
    }

    public abstract class OnceParser.class
    {

        public static Parser $tilde(OnceParser $this, Function0 p)
        {
            return (Parser)$this.outer().OnceParser(((Parser)$this).flatMap($this. new OnceParser..anonfun..tilde._cls2(p)).named("~"));
        }

        public static void $init$(OnceParser onceparser)
        {
        }
    }


    public abstract Success. Success();

    public abstract DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar();

    /**
     * @deprecated Method lastNoSuccess is deprecated
     */

    public abstract NoSuccess lastNoSuccess();

    /**
     * @deprecated Method lastNoSuccess_$eq is deprecated
     */

    public abstract void lastNoSuccess_$eq(NoSuccess nosuccess);

    public abstract NoSuccess. NoSuccess();

    public abstract Failure. Failure();

    public abstract Error. Error();

    public abstract Parser Parser(Function1 function1);

    public abstract OnceParser OnceParser(Function1 function1);

    public abstract Parser commit(Function0 function0);

    public abstract Parser elem(String s, Function1 function1);

    public abstract Parser elem(Object obj);

    public abstract Parser accept(Object obj);

    public abstract Parser accept(Object obj, Function1 function1);

    public abstract Parser accept(String s, PartialFunction partialfunction);

    public abstract Parser acceptIf(Function1 function1, Function1 function1_1);

    public abstract Parser acceptMatch(String s, PartialFunction partialfunction);

    public abstract Parser acceptSeq(Object obj, Function1 function1);

    public abstract Parser failure(String s);

    public abstract Parser err(String s);

    public abstract Parser success(Object obj);

    public abstract Parser log(Function0 function0, String s);

    public abstract Parser rep(Function0 function0);

    public abstract Parser repsep(Function0 function0, Function0 function0_1);

    public abstract Parser rep1(Function0 function0);

    public abstract Parser rep1(Function0 function0, Function0 function0_1);

    public abstract Parser repN(int i, Function0 function0);

    public abstract Parser rep1sep(Function0 function0, Function0 function0_1);

    public abstract Parser chainl1(Function0 function0, Function0 function0_1);

    public abstract Parser chainl1(Function0 function0, Function0 function0_1, Function0 function0_2);

    public abstract Parser chainr1(Function0 function0, Function0 function0_1, Function2 function2, Object obj);

    public abstract Parser opt(Function0 function0);

    public abstract Parser not(Function0 function0);

    public abstract Parser guard(Function0 function0);

    public abstract Parser positioned(Function0 function0);

    public abstract Parser phrase(Parser parser);

    public abstract Function1 mkList();

    public abstract .tilde. $tilde();

    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$tilde$
    public class .tilde.
        implements Serializable
    {

        public final String toString()
        {
            return "~";
        }

        public .tilde apply(Object _1, Object _2)
        {
            return $outer. new .tilde(_1, _2);
        }

        public Option unapply(.tilde x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0._1(), x$0._2())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.$tilde();
        }

        private final Parsers $outer;

            public .tilde.()
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anon$3

/* anonymous class */
    public class .anon._cls3 extends Parser
    {

        public ParseResult apply(Reader in)
        {
            return (ParseResult)f$4.apply(in);
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final Function1 f$4;

            public 
            {
                this.f$4 = f$4;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Parser
        implements OnceParser
    {

        public Parser $tilde(Function0 p)
        {
            return OnceParser.class..tilde(this, p);
        }

        public ParseResult apply(Reader in)
        {
            return (ParseResult)f$5.apply(in);
        }

        public Parsers scala$util$parsing$combinator$Parsers$OnceParser$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final Parsers $outer;
        private final Function1 f$5;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.f$5 = f$5;
                    super();
                    OnceParser.class..init.(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anon$2

/* anonymous class */
    public class .anon._cls2 extends Parser
    {

        public ParseResult apply(Reader in)
        {
            return (ParseResult)$outer.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().withValue(None$.MODULE$, new Serializable(in) {

                public final ParseResult apply()
                {
    public class .anon._cls2 extends Parser
    {

        public ParseResult apply(Reader in)
        {
            return (ParseResult)$outer.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().withValue(None$.MODULE$, new Serializable(in)                     ParseResult parseresult = $outer._fld18.apply(in$1);
                    Option option1;
                    Object obj1;
                    Object obj2;
                    if(parseresult instanceof Success)
                    {
                        Success success1 = (Success)parseresult;
                        if(success1.next().atEnd())
                        {
                            obj1 = success1;
                        } else
                        {
                            Option option;
                            Serializable serializable;
                            Object obj;
                            obj2 = (option = (Option)$outer.outer().scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().value()).isEmpty() || !((NoSuccess)option.get()).next().pos().$less(success1.next().pos()) ? ((Object) (option)) : ((Object) (None$.MODULE$));
                            serializable = new Serializable(success1) {

                                public final Failure apply()
                                {
                                    return $outer.outer.outer(). new Failure("end of input expected", x2$1.next());
                                }

                                public final volatile Object apply()
                                {
                                    return apply();
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.apply._cls14 $outer;
                                private final Success x2$1;

                        public 
                        {
                            if(.anonfun.apply._cls14.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls14.this;
                                this.x2$1 = x2$1;
                                super();
                                return;
                            }
                        }
                            }
;
                            obj = obj2;
                            obj1 = (ParseResult)(((Option) (obj2)).isEmpty() ? serializable.apply() : ((Option) (obj)).get());
                        }
                    } else
                    {
                        obj1 = (ParseResult)((option1 = (Option)$outer.outer().scala$util$parsing$combinator$Parsers$$lastNoSuccessVar().value()).isEmpty() ? parseresult : option1.get());
                    }
                    return ((ParseResult) (obj1));
                }

                public .anon._cls2 scala$util$parsing$combinator$Parsers$$anon$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                public final .anon._cls2 $outer;
                private final Reader in$1;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            this.in$1 = in$1;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public Parsers scala$util$parsing$combinator$Parsers$$anon$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final Parsers $outer;
        public final Parser p$18;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$18 = p$18;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$err$1

/* anonymous class */
    public class .anonfun.err._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Error apply(Reader in)
        {
            return $outer. new Error(msg$4, in);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final String msg$4;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.msg$4 = msg$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$log$1

/* anonymous class */
    public class .anonfun.log._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            Predef$.MODULE$.println((new StringBuilder()).append("trying ").append(name$1).append(" at ").append(in).toString());
            ParseResult r = ((Parser)p$10.apply()).apply(in);
            Predef$.MODULE$.println((new StringBuilder()).append(name$1).append(" --> ").append(r).toString());
            return r;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function0 p$10;
        private final String name$1;

            public 
            {
                this.p$10 = p$10;
                this.name$1 = name$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$rep$1

/* anonymous class */
    public class .anonfun.rep._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.success(Nil$.MODULE$);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$opt$1

/* anonymous class */
    public class .anonfun.opt._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Some apply(Object x)
        {
            return new Some(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$opt$2

/* anonymous class */
    public class .anonfun.opt._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.success(None$.MODULE$);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$not$1

/* anonymous class */
    public class .anonfun.not._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ParseResult parseresult = ((Parser)p$15.apply()).apply(in);
            Object obj;
            if(parseresult instanceof Success)
                obj = $outer. new Failure("Expected failure", in);
            else
                obj = $outer. new Success(BoxedUnit.UNIT, in);
            return ((ParseResult) (obj));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function0 p$15;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$15 = p$15;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$elem$1

/* anonymous class */
    public class .anonfun.elem._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object inEl)
        {
            return (new StringBuilder()).append(kind$1).append(" expected").toString();
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final String kind$1;

            public 
            {
                this.kind$1 = kind$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$rep1$1

/* anonymous class */
    public class .anonfun.rep1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ParseResult parseresult;
label0:
            {
                ObjectRef p$lzy = new ObjectRef(null);
                VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
                ListBuffer elems = new ListBuffer();
                parseresult = ((Parser)first$1.apply()).apply(in);
                Object obj;
                if(parseresult instanceof Success)
                {
                    Success success1 = (Success)parseresult;
                    elems.$plus$eq(success1.result());
                    obj = continue$1(success1.next(), p$lzy, elems, bitmap$0);
                } else
                {
                    if(!(parseresult instanceof NoSuccess))
                        break label0;
                    NoSuccess nosuccess = (NoSuccess)parseresult;
                    obj = nosuccess;
                }
                return ((ParseResult) (obj));
            }
            throw new MatchError(parseresult);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final Parser p$lzycompute$5(ObjectRef p$lzy$5, VolatileByteRef bitmap$0$5)
        {
            .anonfun.rep1._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0$5.elem & 1) == 0)
            {
                p$lzy$5.elem = (Parser)p0$4.apply();
                bitmap$0$5.elem = (byte)(bitmap$0$5.elem | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return (Parser)p$lzy$5.elem;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        private final Parser p$7(ObjectRef p$lzy$5, VolatileByteRef bitmap$0$5)
        {
            return (byte)(bitmap$0$5.elem & 1) != 0 ? (Parser)p$lzy$5.elem : p$lzycompute$5(p$lzy$5, bitmap$0$5);
        }

        private final ParseResult applyp$1(Reader in0, ListBuffer elems$1, Parser p0$2)
        {
            ParseResult parseresult;
            do
            {
                parseresult = p0$2.apply(in0);
                if(!(parseresult instanceof Success))
                    break;
                Success success1 = (Success)parseresult;
                elems$1.$plus$eq(success1.result());
                in0 = success1.next();
            } while(true);
            Object obj;
            if(parseresult instanceof Error)
            {
                Error error = (Error)parseresult;
                obj = error;
            } else
            {
                obj = $outer. new Success(elems$1.toList(), in0);
            }
            return ((ParseResult) (obj));
        }

        private final ParseResult continue$1(Reader in, ObjectRef p$lzy$5, ListBuffer elems$1, VolatileByteRef bitmap$0$5)
        {
            Parser p0 = p$7(p$lzy$5, bitmap$0$5);
            return applyp$1(in, elems$1, p0);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function0 first$1;
        private final Function0 p0$4;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.first$1 = first$1;
                    this.p0$4 = p0$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$repN$1

/* anonymous class */
    public class .anonfun.repN._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ListBuffer elems = new ListBuffer();
            Parser p0 = (Parser)p$11.apply();
            return applyp$2(in, elems, p0);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final ParseResult applyp$2(Reader in0, ListBuffer elems$2, Parser p0$3)
        {
            ParseResult parseresult;
            do
            {
                if(elems$2.length() == num$1)
                    return $outer. new Success(elems$2.toList(), in0);
                parseresult = p0$3.apply(in0);
                if(!(parseresult instanceof Success))
                    break;
                Success success1 = (Success)parseresult;
                elems$2.$plus$eq(success1.result());
                in0 = success1.next();
            } while(true);
            if(parseresult instanceof NoSuccess)
            {
                NoSuccess nosuccess = (NoSuccess)parseresult;
                return nosuccess;
            } else
            {
                throw new MatchError(parseresult);
            }
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final int num$1;
        private final Function0 p$11;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.num$1 = num$1;
                    this.p$11 = p$11;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$guard$1

/* anonymous class */
    public class .anonfun.guard._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ParseResult parseresult = ((Parser)p$16.apply()).apply(in);
            Object obj;
            if(parseresult instanceof Success)
            {
                Success success1 = (Success)parseresult;
                obj = $outer. new Success(success1.result(), in);
            } else
            {
                obj = parseresult;
            }
            return ((ParseResult) (obj));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function0 p$16;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$16 = p$16;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$commit$1

/* anonymous class */
    public class .anonfun.commit._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ParseResult parseresult;
label0:
            {
                parseresult = ((Parser)p$8.apply()).apply(in);
                Object obj;
                if(parseresult instanceof Success)
                {
                    Success success1 = (Success)parseresult;
                    obj = success1;
                } else
                if(parseresult instanceof Error)
                {
                    Error error = (Error)parseresult;
                    obj = error;
                } else
                {
                    if(!(parseresult instanceof Failure))
                        break label0;
                    Failure failure1 = (Failure)parseresult;
                    obj = $outer. new Error(failure1.msg(), failure1.next());
                }
                return ((ParseResult) (obj));
            }
            throw new MatchError(parseresult);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function0 p$8;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$8 = p$8;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$accept$1

/* anonymous class */
    public class .anonfun.accept._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$2)
        {
            Object obj = e$1;
            return x$2 != obj ? x$2 != null ? (x$2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)x$2, obj) : (x$2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)x$2, obj) : !x$2.equals(obj) : true : false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Object e$1;

            public 
            {
                this.e$1 = e$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$accept$2

/* anonymous class */
    public class .anonfun.accept._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object x$3)
        {
            return (new StringBuilder()).append("`").append(e$1).append("' expected but ").append(x$3).append(" found").toString();
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Object e$1;

            public 
            {
                this.e$1 = e$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$repsep$1

/* anonymous class */
    public class .anonfun.repsep._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.success(Nil$.MODULE$);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$mkList$1

/* anonymous class */
    public class .anonfun.mkList._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(.tilde x$7)
        {
            if(x$7 != null)
            {
                Object obj = x$7._1();
                return ((List)x$7._2()).$colon$colon(obj);
            } else
            {
                throw new MatchError(x$7);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply((.tilde)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$failure$1

/* anonymous class */
    public class .anonfun.failure._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Failure apply(Reader in)
        {
            return $outer. new Failure(msg$3, in);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final String msg$3;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.msg$3 = msg$3;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$success$1

/* anonymous class */
    public class .anonfun.success._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Success apply(Reader in)
        {
            return $outer. new Success(v$2, in);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Object v$2;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.v$2 = v$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$rep1sep$1

/* anonymous class */
    public class .anonfun.rep1sep._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable() {

                public final Parser apply()
                {
    public class .anonfun.rep1sep._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable()                     return ((Parser)$outer._fld4.apply()).greater($outer._fld12);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.rep1sep._cls1 $outer;

                    public 
                    {
                        if(.anonfun.rep1sep._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.rep1sep._cls1.this;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        public final Function0 p$12;
        public final Function0 q$4;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$12 = p$12;
                    this.q$4 = q$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$rep1sep$2

/* anonymous class */
    public class .anonfun.rep1sep._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(.tilde x0$1)
        {
            if(x0$1 != null)
            {
                Object obj = x0$1._1();
                return ((List)x0$1._2()).$colon$colon(obj);
            } else
            {
                throw new MatchError(x0$1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply((.tilde)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$chainl1$1

/* anonymous class */
    public class .anonfun.chainl1._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable() {

                public final Parser apply()
                {
    public class .anonfun.chainl1._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable()                     return ((Parser)$outer._fld5.apply()).tilde($outer._fld13);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.chainl1._cls1 $outer;

                    public 
                    {
                        if(.anonfun.chainl1._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.chainl1._cls1.this;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        public final Function0 p$13;
        public final Function0 q$5;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$13 = p$13;
                    this.q$5 = q$5;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$chainl1$2

/* anonymous class */
    public class .anonfun.chainl1._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(.tilde x0$2)
        {
            if(x0$2 != null)
                return ((LinearSeqOptimized)x0$2._2()).foldLeft(x0$2._1(), new Serializable() {

                    public final Object apply(Object x0$3, .tilde x1$1)
                    {
                        Tuple2 tuple2 = new Tuple2(x0$3, x1$1);
                        if(tuple2 != null && tuple2._2() != null)
                            return ((Function2)((.tilde)tuple2._2())._1()).apply(tuple2._1(), ((.tilde)tuple2._2())._2());
                        else
                            throw new MatchError(tuple2);
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply(v1, (.tilde)v2);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            else
                throw new MatchError(x0$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((.tilde)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$chainr1$1

/* anonymous class */
    public class .anonfun.chainr1._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable() {

                public final Parser apply()
                {
    public class .anonfun.chainr1._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parser apply()
        {
            return $outer.rep(new Serializable()                     return ((Parser)$outer._fld6.apply()).tilde($outer._fld14);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.chainr1._cls1 $outer;

                    public 
                    {
                        if(.anonfun.chainr1._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.chainr1._cls1.this;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        public final Function0 p$14;
        public final Function0 q$6;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$14 = p$14;
                    this.q$6 = q$6;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$chainr1$2

/* anonymous class */
    public class .anonfun.chainr1._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(.tilde x0$4)
        {
            if(x0$4 != null)
            {
                .tilde tilde1 = $outer. new .tilde(combine$1, x0$4._1());
                return ((List)x0$4._2()).$colon$colon(tilde1).foldRight(first$2, new Serializable() {

                    public final Object apply(.tilde x0$5, Object x1$2)
                    {
                        Tuple2 tuple2 = new Tuple2(x0$5, x1$2);
                        if(tuple2 != null && tuple2._1() != null)
                            return ((Function2)((.tilde)tuple2._1())._1()).apply(((.tilde)tuple2._1())._2(), tuple2._2());
                        else
                            throw new MatchError(tuple2);
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply((.tilde)v1, v2);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            } else
            {
                throw new MatchError(x0$4);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply((.tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function2 combine$1;
        private final Object first$2;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.combine$1 = combine$1;
                    this.first$2 = first$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$acceptIf$1

/* anonymous class */
    public class .anonfun.acceptIf._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            return ((ParseResult) (in.atEnd() ? $outer. new Failure("end of input", in) : BoxesRunTime.unboxToBoolean(p$9.apply(in.first())) ? $outer. new Success(in.first(), in.rest()) : $outer. new Failure((String)err$1.apply(in.first()), in)));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function1 p$9;
        private final Function1 err$1;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$9 = p$9;
                    this.err$1 = err$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$acceptSeq$1

/* anonymous class */
    public class .anonfun.acceptSeq._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Parser apply(Object x, Parser pxs)
        {
            return $outer.accept(x).tilde(new Serializable(pxs) {

                public final Parser apply()
                {
                    return pxs$1;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser pxs$1;

                    public 
                    {
                        this.pxs$1 = pxs$1;
                        super();
                    }
            }
).up($outer.mkList());
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply(v1, (Parser)v2);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$positioned$1

/* anonymous class */
    public class .anonfun.positioned._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            ParseResult parseresult;
            Success success1;
            parseresult = ((Parser)p$17.apply()).apply(in);
            if(!(parseresult instanceof Success))
                break MISSING_BLOCK_LABEL_110;
            success1 = (Success)parseresult;
            JVM INSTR new #36  <Class Parsers$Success>;
            JVM INSTR dup ;
            $outer;
            NoPosition$ noposition$;
            Position position = ((Positional)success1.result()).pos();
            position;
            position;
            noposition$ = NoPosition$.MODULE$;
            JVM INSTR ifnonnull 67;
               goto _L1 _L2
_L1:
            JVM INSTR pop ;
            if(noposition$ == null) goto _L4; else goto _L3
_L2:
            noposition$;
            equals();
            JVM INSTR ifeq 94;
               goto _L4 _L3
_L4:
            ((Positional)success1.result()).setPos(in.pos());
              goto _L5
_L3:
            success1.result();
_L5:
            success1.next();
            Success();
            Object obj;
            obj;
            break MISSING_BLOCK_LABEL_127;
            if(!(parseresult instanceof NoSuccess))
                break MISSING_BLOCK_LABEL_130;
            NoSuccess nosuccess = (NoSuccess)parseresult;
            obj = nosuccess;
            return ((ParseResult) (obj));
            throw new MatchError(parseresult);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final Function0 p$17;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.p$17 = p$17;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/Parsers$$anonfun$acceptMatch$1

/* anonymous class */
    public class .anonfun.acceptMatch._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ParseResult apply(Reader in)
        {
            return ((ParseResult) (in.atEnd() ? $outer. new Failure("end of input", in) : f$6.isDefinedAt(in.first()) ? $outer. new Success(f$6.apply(in.first()), in.rest()) : $outer. new Failure((new StringBuilder()).append(expected$1).append(" expected").toString(), in)));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Parsers $outer;
        private final String expected$1;
        private final PartialFunction f$6;

            public 
            {
                if(Parsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Parsers.this;
                    this.expected$1 = expected$1;
                    this.f$6 = f$6;
                    super();
                    return;
                }
            }
    }

}
