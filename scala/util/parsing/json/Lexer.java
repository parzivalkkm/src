// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexer.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.SetLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.*;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag$;
import scala.runtime.*;
import scala.util.parsing.combinator.ImplicitConversions;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.lexical.Lexical;
import scala.util.parsing.combinator.lexical.StdLexical;
import scala.util.parsing.combinator.token.StdTokens;
import scala.util.parsing.combinator.token.Tokens;

public class Lexer extends StdLexical
    implements ImplicitConversions
{

    public Function1 flatten2(Function2 f)
    {
        return scala.util.parsing.combinator.ImplicitConversions.class.flatten2(this, f);
    }

    public Function1 flatten3(Function3 f)
    {
        return scala.util.parsing.combinator.ImplicitConversions.class.flatten3(this, f);
    }

    public Function1 flatten4(Function4 f)
    {
        return scala.util.parsing.combinator.ImplicitConversions.class.flatten4(this, f);
    }

    public Function1 flatten5(Function5 f)
    {
        return scala.util.parsing.combinator.ImplicitConversions.class.flatten5(this, f);
    }

    public Function1 headOptionTailToFunList(Function1 f)
    {
        return scala.util.parsing.combinator.ImplicitConversions.class.headOptionTailToFunList(this, f);
    }

    public scala.util.parsing.combinator.Parsers.Parser token()
    {
        return string().$up$up(StringLit()).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.number().$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.letter();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls1 $outer;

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
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.Tokens.ErrorToken apply(scala.util.parsing.combinator.Parsers..tilde x0$4)
                    {
                        if(x0$4 != null)
                            return new scala.util.parsing.combinator.token.Tokens.ErrorToken($outer.outer, (new StringBuilder()).append("Invalid number format : ").append(x0$4._1()).append(x0$4._2()).toString());
                        else
                            throw new MatchError(x0$4);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls1 $outer;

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

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('-')).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.whitespace();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls2 $outer;

                    public 
                    {
                        if(.anonfun.token._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls2.this;
                            super();
                            return;
                        }
                    }
                }
).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.number();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls2 $outer;

                    public 
                    {
                        if(.anonfun.token._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls2.this;
                            super();
                            return;
                        }
                    }
                }
).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.letter();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls2 $outer;

                    public 
                    {
                        if(.anonfun.token._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls2.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.Tokens.ErrorToken apply(scala.util.parsing.combinator.Parsers..tilde x0$5)
                    {
                        if(x0$5 != null && x0$5._1() != null)
                            return new scala.util.parsing.combinator.token.Tokens.ErrorToken($outer.outer, (new StringBuilder()).append("Invalid number format : -").append(((scala.util.parsing.combinator.Parsers..tilde)x0$5._1())._2()).append(x0$5._2()).toString());
                        else
                            throw new MatchError(x0$5);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.token._cls2 $outer;

                    public 
                    {
                        if(.anonfun.token._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.token._cls2.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('-')).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.whitespace();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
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
).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.number();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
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
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.StdTokens.NumericLit apply(scala.util.parsing.combinator.Parsers..tilde x0$6)
                    {
                        if(x0$6 != null)
                            return new scala.util.parsing.combinator.token.StdTokens.NumericLit($outer.outer, (new StringBuilder()).append("-").append(x0$6._2()).toString());
                        else
                            throw new MatchError(x0$6);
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

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.number().$up$up($outer.NumericLit());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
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

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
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
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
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
                        return $outer.outer.failure("Unterminated string");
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

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.letter();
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
).$up$up(new Serializable() {

                    public final scala.util.parsing.combinator.token.Tokens.Token apply(List xs)
                    {
                        return $outer.outer.checkKeyword(xs);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((List)v1);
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

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.failure("Illegal character");
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.token.Tokens.Token checkKeyword(List xs)
    {
        String strRep = xs.mkString("");
        return ((scala.util.parsing.combinator.token.Tokens.Token) (reserved().contains(strRep) ? new scala.util.parsing.combinator.token.StdTokens.Keyword(this, strRep) : new scala.util.parsing.combinator.token.Tokens.ErrorToken(this, (new StringBuilder()).append("Not a keyword: ").append(strRep).toString())));
    }

    public scala.util.parsing.combinator.Parsers.Parser string()
    {
        return accept(BoxesRunTime.boxToCharacter('"')).$tilde$greater(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.charSeq().$bar(new Serializable() {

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
                            private final .anonfun.apply._cls14 $outer;

                        public 
                        {
                            if(.anonfun.apply._cls14.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls14.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anonfun.string._cls1 scala$util$parsing$json$Lexer$$anonfun$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anonfun.string._cls1 $outer;

                    public 
                    {
                        if(.anonfun.string._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.string._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$less$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('"'));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(List x$1)
            {
                return x$1.mkString("");
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser whitespace()
    {
        return rep(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.whitespaceChar();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser number()
    {
        return intPart().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.opt(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.fracPart();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.number._cls1 $outer;

                    public 
                    {
                        if(.anonfun.number._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.number._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.opt(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.expPart();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.number._cls2 $outer;

                    public 
                    {
                        if(.anonfun.number._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.number._cls2.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(scala.util.parsing.combinator.Parsers..tilde x0$3)
            {
                if(x0$3 != null && x0$3._1() != null)
                    return (new StringBuilder()).append((String)((scala.util.parsing.combinator.Parsers..tilde)x0$3._1())._1()).append($outer.scala$util$parsing$json$Lexer$$optString(".", (Option)((scala.util.parsing.combinator.Parsers..tilde)x0$3._1())._2())).append($outer.scala$util$parsing$json$Lexer$$optString("", (Option)x0$3._2())).toString();
                else
                    throw new MatchError(x0$3);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser intPart()
    {
        return zero().$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.intList();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser intList()
    {
        return nonzero().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.digit();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.intList._cls1 $outer;

                    public 
                    {
                        if(.anonfun.intList._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.intList._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(scala.util.parsing.combinator.Parsers..tilde x0$1)
            {
                if(x0$1 != null)
                {
                    char c = BoxesRunTime.unboxToChar(x0$1._1());
                    return ((List)x0$1._2()).$colon$colon(BoxesRunTime.boxToCharacter(c)).mkString("");
                } else
                {
                    throw new MatchError(x0$1);
                }
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser fracPart()
    {
        return accept(BoxesRunTime.boxToCharacter('.')).$tilde$greater(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.digit();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.fracPart._cls1 $outer;

                    public 
                    {
                        if(.anonfun.fracPart._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.fracPart._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(List x$3)
            {
                return x$3.mkString("");
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser expPart()
    {
        return exponent().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.opt(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.sign();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.expPart._cls1 $outer;

                    public 
                    {
                        if(.anonfun.expPart._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.expPart._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.rep1(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.digit();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.expPart._cls2 $outer;

                    public 
                    {
                        if(.anonfun.expPart._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.expPart._cls2.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(scala.util.parsing.combinator.Parsers..tilde x0$2)
            {
                if(x0$2 != null && x0$2._1() != null)
                    return (new StringBuilder()).append(BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)x0$2._1())._1())).append($outer.scala$util$parsing$json$Lexer$$optString("", (Option)((scala.util.parsing.combinator.Parsers..tilde)x0$2._1())._2())).append(((TraversableOnce)x0$2._2()).mkString("")).toString();
                else
                    throw new MatchError(x0$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public String scala$util$parsing$json$Lexer$$optString(String pre, Option a)
    {
        String s;
        if(a instanceof Some)
        {
            Some some = (Some)a;
            s = (new StringBuilder()).append(pre).append(some.x().toString()).toString();
            break MISSING_BLOCK_LABEL_67;
        }
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_56;
        JVM INSTR pop ;
        if(a != null)
            break MISSING_BLOCK_LABEL_70;
        break MISSING_BLOCK_LABEL_63;
        a;
        equals();
        JVM INSTR ifeq 70;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_63;
_L2:
        break MISSING_BLOCK_LABEL_70;
        s = "";
        return s;
        throw new MatchError(a);
    }

    public scala.util.parsing.combinator.Parsers.Parser zero()
    {
        return accept(BoxesRunTime.boxToCharacter('0')).$up$up$up(new Serializable() {

            public final String apply()
            {
                return "0";
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser nonzero()
    {
        return elem("nonzero digit", new Serializable() {

            public final boolean apply(char d)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return RichChar$.MODULE$.isDigit$extension(d) && d != '0';
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser exponent()
    {
        return elem("exponent character", new Serializable() {

            public final boolean apply(char d)
            {
                return d == 'e' || d == 'E';
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser sign()
    {
        return elem("sign character", new Serializable() {

            public final boolean apply(char d)
            {
                return d == '-' || d == '+';
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser charSeq()
    {
        return accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('"'));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up$up(new Serializable() {

            public final String apply()
            {
                return "\"";
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('\\'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls3 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls3.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\\";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('/'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls4 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls4.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "/";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('b'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls5 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls5.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls5.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\b";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('f'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls6 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls6.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls6.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\f";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('n'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls7 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls7.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls7.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\n";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('r'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls8 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls8.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls8.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\r";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('t'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls9 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls9.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls9.this;
                            super();
                            return;
                        }
                    }
                }
).$up$up$up(new Serializable() {

                    public final String apply()
                    {
                        return "\t";
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.accept(BoxesRunTime.boxToCharacter('\\')).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.accept(BoxesRunTime.boxToCharacter('u'));
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls10 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls10.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls10.this;
                            super();
                            return;
                        }
                    }
                }
).$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.scala$util$parsing$json$Lexer$$unicodeBlock();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.charSeq._cls10 $outer;

                    public 
                    {
                        if(.anonfun.charSeq._cls10.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.charSeq._cls10.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Lexer scala$util$parsing$json$Lexer$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public Set hexDigits()
    {
        return hexDigits;
    }

    public scala.util.parsing.combinator.Parsers.Parser hexDigit()
    {
        return elem("hex digit", new Serializable() {

            public final boolean apply(char x$4)
            {
                return $outer.hexDigits().contains(BoxesRunTime.boxToCharacter(x$4));
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser scala$util$parsing$json$Lexer$$unicodeBlock()
    {
        return hexDigit().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.hexDigit();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.hexDigit();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.hexDigit();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Lexer $outer;

            public 
            {
                if(Lexer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Lexer.this;
                    super();
                    return;
                }
            }
        }
).$up$up(new Serializable() {

            public final String apply(scala.util.parsing.combinator.Parsers..tilde x0$7)
            {
                if(x0$7 != null && x0$7._1() != null && ((scala.util.parsing.combinator.Parsers..tilde)x0$7._1())._1() != null)
                    return new String(new int[] {
                        Integer.parseInt(List$.MODULE$.apply(Predef$.MODULE$.wrapCharArray(new char[] {
                            BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)((scala.util.parsing.combinator.Parsers..tilde)x0$7._1())._1())._1()), BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)((scala.util.parsing.combinator.Parsers..tilde)x0$7._1())._1())._2()), BoxesRunTime.unboxToChar(((scala.util.parsing.combinator.Parsers..tilde)x0$7._1())._2()), BoxesRunTime.unboxToChar(x0$7._2())
                        })).mkString(""), 16)
                    }, 0, 1);
                else
                    throw new MatchError(x0$7);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Lexer()
    {
        scala.util.parsing.combinator.ImplicitConversions.class.$init$(this);
        Predef$ predef$ = Predef$.MODULE$;
        hexDigits = (Set)((SetLike)Predef$.MODULE$.Set().apply(Nil$.MODULE$)).$plus$plus(Predef$.MODULE$.charArrayOps((char[])(new StringOps("0123456789abcdefABCDEF")).toArray(ClassTag$.MODULE$.Char())));
    }

    private final Set hexDigits;
}
