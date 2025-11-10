// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StdLexical.scala

package scala.util.parsing.combinator.lexical;

import scala.*;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.HashSet;
import scala.math.Ordering;
import scala.runtime.*;
import scala.util.Sorting$;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.token.StdTokens;
import scala.util.parsing.combinator.token.Tokens;

// Referenced classes of package scala.util.parsing.combinator.lexical:
//            Lexical

public class StdLexical extends Lexical
    implements StdTokens
{

    private scala.util.parsing.combinator.Parsers.Parser _delim$lzycompute()
    {
        StdLexical stdlexical = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            String d[] = new String[delimiters().size()];
            delimiters().copyToArray(d, 0);
            Sorting$.MODULE$.quickSort(d, scala.math.Ordering.String..MODULE$);
            _delim = (scala.util.parsing.combinator.Parsers.Parser)((List)Predef$.MODULE$.refArrayOps((Object[])d).toList().map(new Serializable() {

                public final scala.util.parsing.combinator.Parsers.Parser apply(String s)
                {
                    return $outer.scala$util$parsing$combinator$lexical$StdLexical$$parseDelim$1(s);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((String)v1);
                }

                public static final long serialVersionUID = 0L;
                private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
            }
, List$.MODULE$.canBuildFrom())).foldRight(failure("no matching delimiter"), new Serializable() {

                public final scala.util.parsing.combinator.Parsers.Parser apply(scala.util.parsing.combinator.Parsers.Parser x, scala.util.parsing.combinator.Parsers.Parser y)
                {
                    return y.$bar(new Serializable(x) {

                        public final scala.util.parsing.combinator.Parsers.Parser apply()
                        {
                            return x$3;
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final scala.util.parsing.combinator.Parsers.Parser x$3;

                    public 
                    {
                        this.x$3 = x$3;
                        super();
                    }
                    }
);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((scala.util.parsing.combinator.Parsers.Parser)v1, (scala.util.parsing.combinator.Parsers.Parser)v2);
                }

                public static final long serialVersionUID = 0L;

            }
);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return _delim;
        stdlexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    private scala.util.parsing.combinator.token.StdTokens.Keyword. Keyword$lzycompute()
    {
        StdLexical stdlexical = this;
        JVM INSTR monitorenter ;
        if(Keyword$module == null)
            Keyword$module = new scala.util.parsing.combinator.token.StdTokens.Keyword.(this);
        this;
        JVM INSTR monitorexit ;
        return Keyword$module;
        stdlexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.StdTokens.Keyword. Keyword()
    {
        return Keyword$module != null ? Keyword$module : Keyword$lzycompute();
    }

    private scala.util.parsing.combinator.token.StdTokens.NumericLit. NumericLit$lzycompute()
    {
        StdLexical stdlexical = this;
        JVM INSTR monitorenter ;
        if(NumericLit$module == null)
            NumericLit$module = new scala.util.parsing.combinator.token.StdTokens.NumericLit.(this);
        this;
        JVM INSTR monitorexit ;
        return NumericLit$module;
        stdlexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.StdTokens.NumericLit. NumericLit()
    {
        return NumericLit$module != null ? NumericLit$module : NumericLit$lzycompute();
    }

    private scala.util.parsing.combinator.token.StdTokens.StringLit. StringLit$lzycompute()
    {
        StdLexical stdlexical = this;
        JVM INSTR monitorenter ;
        if(StringLit$module == null)
            StringLit$module = new scala.util.parsing.combinator.token.StdTokens.StringLit.(this);
        this;
        JVM INSTR monitorexit ;
        return StringLit$module;
        stdlexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.StdTokens.StringLit. StringLit()
    {
        return StringLit$module != null ? StringLit$module : StringLit$lzycompute();
    }

    private scala.util.parsing.combinator.token.StdTokens.Identifier. Identifier$lzycompute()
    {
        StdLexical stdlexical = this;
        JVM INSTR monitorenter ;
        if(Identifier$module == null)
            Identifier$module = new scala.util.parsing.combinator.token.StdTokens.Identifier.(this);
        this;
        JVM INSTR monitorexit ;
        return Identifier$module;
        stdlexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.StdTokens.Identifier. Identifier()
    {
        return Identifier$module != null ? Identifier$module : Identifier$lzycompute();
    }

    public scala.util.parsing.combinator.Parsers.Parser token()
    {
        return identChar().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.identChar().$bar(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.digit();
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls1 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls1.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.token._cls1 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.token._cls1 $outer;

                    public 
                    {
                        if(.anonfun.token._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final scala.util.parsing.combinator.token.Tokens.Token apply(scala.util.parsing.combinator.Parsers..tilde x0$1)
            {
                char c;
                if(x0$1 != null)
                    return $outer.processIdent(((List)x0$1._2()).$colon$colon(BoxesRunTime.boxToCharacter(c = BoxesRunTime.unboxToChar(x0$1._1()))).mkString(""));
                else
                    throw new MatchError(x0$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.digit().$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.rep(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.digit();
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls3 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls3.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls3.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.token._cls3 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.token._cls3 $outer;

                    public 
                    {
                        if(.anonfun.token._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls3.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.StdTokens.NumericLit apply(scala.util.parsing.combinator.Parsers..tilde x0$2)
                    {
                        char c;
                        if(x0$2 != null)
                            return new scala.util.parsing.combinator.token.StdTokens.NumericLit($outer.outer, ((List)x0$2._2()).$colon$colon(BoxesRunTime.boxToCharacter(c = BoxesRunTime.unboxToChar(x0$2._1()))).mkString(""));
                        else
                            throw new MatchError(x0$2);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls3 $outer;

                    public 
                    {
                        if(.anonfun.token._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls3.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\'')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.rep(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.chrExcept(Predef$.MODULE$.wrapCharArray(new char[] {
                                    '\'', '\n', '\032'
                                }));
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls6 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls6.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls6.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.token._cls4 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.token._cls4 $outer;

                    public 
                    {
                        if(.anonfun.token._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls4.this;
                            super();
                            return;
                        }
                    }
                }
).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('\''));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls4 $outer;

                    public 
                    {
                        if(.anonfun.token._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls4.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.StdTokens.StringLit apply(scala.util.parsing.combinator.Parsers..tilde x0$3)
                    {
                        if(x0$3 != null && x0$3._1() != null && '\'' == BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)x0$3._1())._1()) && '\'' == BoxesRunTime.unboxToChar(x0$3._2()))
                            return new scala.util.parsing.combinator.token.StdTokens.StringLit($outer.outer, ((TraversableOnce)((scala.util.parsing.combinator.Parsers..tilde)x0$3._1())._2()).mkString(""));
                        else
                            throw new MatchError(x0$3);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls4 $outer;

                    public 
                    {
                        if(.anonfun.token._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls4.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('"')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.rep(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.chrExcept(Predef$.MODULE$.wrapCharArray(new char[] {
                                    '"', '\n', '\032'
                                }));
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls10 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls10.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls10.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.token._cls5 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.token._cls5 $outer;

                    public 
                    {
                        if(.anonfun.token._cls5.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls5.this;
                            super();
                            return;
                        }
                    }
                }
).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('"'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls5 $outer;

                    public 
                    {
                        if(.anonfun.token._cls5.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls5.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.StdTokens.StringLit apply(scala.util.parsing.combinator.Parsers..tilde x0$4)
                    {
                        if(x0$4 != null && x0$4._1() != null && '"' == BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)x0$4._1())._1()) && '"' == BoxesRunTime.unboxToChar(x0$4._2()))
                            return new scala.util.parsing.combinator.token.StdTokens.StringLit($outer.outer, ((TraversableOnce)((scala.util.parsing.combinator.Parsers..tilde)x0$4._1())._2()).mkString(""));
                        else
                            throw new MatchError(x0$4);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls5 $outer;

                    public 
                    {
                        if(.anonfun.token._cls5.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls5.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\032')).$up$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.Tokens.EOF. apply()
                    {
                        return $outer.outer.EOF();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls6 $outer;

                    public 
                    {
                        if(.anonfun.token._cls6.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls6.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\'')).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.failure("unclosed string literal");
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls7 $outer;

                    public 
                    {
                        if(.anonfun.token._cls7.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls7.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('"')).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.failure("unclosed string literal");
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls8 $outer;

                    public 
                    {
                        if(.anonfun.token._cls8.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls8.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.delim();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.failure("illegal character");
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser identChar()
    {
        return letter().$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.elem(BoxesRunTime.boxToCharacter('_'));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser whitespace()
    {
        return rep(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.whitespaceChar().$bar(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('/')).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.accept(BoxesRunTime.boxToCharacter('*'));
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls17 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls17.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls17.this;
                                super();
                                return;
                            }
                        }
                        }
).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.comment();
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls17 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls17.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls17.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.whitespace._cls1 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.whitespace._cls1 $outer;

                    public 
                    {
                        if(.anonfun.whitespace._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.whitespace._cls1.this;
                            super();
                            return;
                        }
                    }
                }
).$bar(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('/')).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.accept(BoxesRunTime.boxToCharacter('/'));
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls20 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls20.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls20.this;
                                super();
                                return;
                            }
                        }
                        }
).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.rep(new Serializable() {

                                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                                    {
                                        return $outer.outer.outer.outer.chrExcept(Predef$.MODULE$.wrapCharArray(new char[] {
                                            '\032', '\n'
                                        }));
                                    }

                                    public final volatile Object apply()
                                    {
                                        return apply();
                                    }

                                    public static final long serialVersionUID = 0L;
                                    private final .anonfun.apply._cls22 $outer;

                            public 
                            {
                                if(.anonfun.apply._cls22.this == null)
                                {
                                    throw new NullPointerException();
                                } else
                                {
                                    this.$outer = .anonfun.apply._cls22.this;
                                    super();
                                    return;
                                }
                            }
                                }
);
                            }

                            public .anonfun.apply._cls20 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$anonfun$$$outer()
                            {
                                return $outer;
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            public final .anonfun.apply._cls20 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls20.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls20.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.whitespace._cls1 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.whitespace._cls1 $outer;

                    public 
                    {
                        if(.anonfun.whitespace._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.whitespace._cls1.this;
                            super();
                            return;
                        }
                    }
                }
).$bar(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('/')).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.accept(BoxesRunTime.boxToCharacter('*'));
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls24 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls24.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls24.this;
                                super();
                                return;
                            }
                        }
                        }
).$tilde(new Serializable() {

                            public final scala.util.parsing.combinator.Parsers.Parser apply()
                            {
                                return $outer.outer.outer.failure("unclosed comment");
                            }

                            public final volatile Object apply()
                            {
                                return apply();
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls24 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls24.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls24.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.whitespace._cls1 scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.whitespace._cls1 $outer;

                    public 
                    {
                        if(.anonfun.whitespace._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.whitespace._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser comment()
    {
        return accept(BoxesRunTime.boxToCharacter('*')).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('/'));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final char apply(scala.util.parsing.combinator.Parsers..tilde x0$5)
            {
                return ' ';
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToCharacter(apply((scala.util.parsing.combinator.Parsers..tilde)v1));
            }

            public static final long serialVersionUID = 0L;

        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.chrExcept(Predef$.MODULE$.wrapCharArray(new char[] {
                    '\032'
                })).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.comment();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.comment._cls3 $outer;

                    public 
                    {
                        if(.anonfun.comment._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.comment._cls3.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public StdLexical scala$util$parsing$combinator$lexical$StdLexical$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final StdLexical $outer;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public HashSet reserved()
    {
        return reserved;
    }

    public HashSet delimiters()
    {
        return delimiters;
    }

    public scala.util.parsing.combinator.token.Tokens.Token processIdent(String name)
    {
        return ((scala.util.parsing.combinator.token.Tokens.Token) (reserved().contains(name) ? new scala.util.parsing.combinator.token.StdTokens.Keyword(this, name) : new scala.util.parsing.combinator.token.StdTokens.Identifier(this, name)));
    }

    private scala.util.parsing.combinator.Parsers.Parser _delim()
    {
        return bitmap$0 ? _delim : _delim$lzycompute();
    }

    public scala.util.parsing.combinator.Parsers.Parser delim()
    {
        return _delim();
    }

    public final scala.util.parsing.combinator.Parsers.Parser scala$util$parsing$combinator$lexical$StdLexical$$parseDelim$1(String s)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return accept((new StringOps(s)).toList(), Predef$.MODULE$.conforms()).$up$up(new Serializable(s) {

            public final scala.util.parsing.combinator.token.StdTokens.Keyword apply(List x)
            {
                return new scala.util.parsing.combinator.token.StdTokens.Keyword($outer, s$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;
            private final StdLexical $outer;
            private final String s$1;

            public 
            {
                if(StdLexical.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdLexical.this;
                    this.s$1 = s$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public StdLexical()
    {
        scala.util.parsing.combinator.token.StdTokens.class.$init$(this);
    }

    private final HashSet reserved = new HashSet();
    private final HashSet delimiters = new HashSet();
    private scala.util.parsing.combinator.Parsers.Parser _delim;
    private volatile boolean bitmap$0;
    private volatile scala.util.parsing.combinator.token.StdTokens.Keyword. Keyword$module;
    private volatile scala.util.parsing.combinator.token.StdTokens.NumericLit. NumericLit$module;
    private volatile scala.util.parsing.combinator.token.StdTokens.StringLit. StringLit$module;
    private volatile scala.util.parsing.combinator.token.StdTokens.Identifier. Identifier$module;
}
