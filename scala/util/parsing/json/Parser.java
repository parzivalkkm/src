// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.Growable;
import scala.collection.immutable.*;
import scala.collection.mutable.HashMap;
import scala.runtime.*;
import scala.util.DynamicVariable;
import scala.util.parsing.combinator.ImplicitConversions;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.lexical.StdLexical;
import scala.util.parsing.combinator.syntactical.StdTokenParsers;
import scala.util.parsing.combinator.token.StdTokens;
import scala.util.parsing.combinator.token.Tokens;

// Referenced classes of package scala.util.parsing.json:
//            Lexer, JSONObject, JSONArray

public class Parser
    implements StdTokenParsers, ImplicitConversions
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

    public HashMap keywordCache()
    {
        return keywordCache;
    }

    public void scala$util$parsing$combinator$syntactical$StdTokenParsers$_setter_$keywordCache_$eq(HashMap x$1)
    {
        keywordCache = x$1;
    }

    public scala.util.parsing.combinator.Parsers.Parser keyword(String chars)
    {
        return scala.util.parsing.combinator.syntactical.StdTokenParsers.class.keyword(this, chars);
    }

    public scala.util.parsing.combinator.Parsers.Parser numericLit()
    {
        return scala.util.parsing.combinator.syntactical.StdTokenParsers.class.numericLit(this);
    }

    public scala.util.parsing.combinator.Parsers.Parser stringLit()
    {
        return scala.util.parsing.combinator.syntactical.StdTokenParsers.class.stringLit(this);
    }

    public scala.util.parsing.combinator.Parsers.Parser ident()
    {
        return scala.util.parsing.combinator.syntactical.StdTokenParsers.class.ident(this);
    }

    private scala.util.parsing.combinator.Parsers.Success. Success$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if(Success$module == null)
            Success$module = new scala.util.parsing.combinator.Parsers.Success.(this);
        this;
        JVM INSTR monitorexit ;
        return Success$module;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Success. Success()
    {
        return Success$module != null ? Success$module : Success$lzycompute();
    }

    private DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scala$util$parsing$combinator$Parsers$$lastNoSuccessVar = scala.util.parsing.combinator.Parsers.class.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar(this);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar()
    {
        return bitmap$0 ? scala$util$parsing$combinator$Parsers$$lastNoSuccessVar : scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if(NoSuccess$module == null)
            NoSuccess$module = new scala.util.parsing.combinator.Parsers.NoSuccess.(this);
        this;
        JVM INSTR monitorexit ;
        return NoSuccess$module;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess()
    {
        return NoSuccess$module != null ? NoSuccess$module : NoSuccess$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Failure. Failure$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if(Failure$module == null)
            Failure$module = new scala.util.parsing.combinator.Parsers.Failure.(this);
        this;
        JVM INSTR monitorexit ;
        return Failure$module;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Failure. Failure()
    {
        return Failure$module != null ? Failure$module : Failure$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Error. Error$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if(Error$module == null)
            Error$module = new scala.util.parsing.combinator.Parsers.Error.(this);
        this;
        JVM INSTR monitorexit ;
        return Error$module;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Error. Error()
    {
        return Error$module != null ? Error$module : Error$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers..tilde. $tilde$lzycompute()
    {
        Parser parser = this;
        JVM INSTR monitorenter ;
        if($tilde$module == null)
            $tilde$module = new scala.util.parsing.combinator.Parsers..tilde.(this);
        this;
        JVM INSTR monitorexit ;
        return $tilde$module;
        parser;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers..tilde. $tilde()
    {
        return $tilde$module != null ? $tilde$module : $tilde$lzycompute();
    }

    /**
     * @deprecated Method lastNoSuccess is deprecated
     */

    public scala.util.parsing.combinator.Parsers.NoSuccess lastNoSuccess()
    {
        return scala.util.parsing.combinator.Parsers.class.lastNoSuccess(this);
    }

    /**
     * @deprecated Method lastNoSuccess_$eq is deprecated
     */

    public void lastNoSuccess_$eq(scala.util.parsing.combinator.Parsers.NoSuccess x)
    {
        scala.util.parsing.combinator.Parsers.class.lastNoSuccess_$eq(this, x);
    }

    public scala.util.parsing.combinator.Parsers.Parser Parser(Function1 f)
    {
        return scala.util.parsing.combinator.Parsers.class.Parser(this, f);
    }

    public scala.util.parsing.combinator.Parsers.OnceParser OnceParser(Function1 f)
    {
        return scala.util.parsing.combinator.Parsers.class.OnceParser(this, f);
    }

    public scala.util.parsing.combinator.Parsers.Parser commit(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.commit(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser elem(String kind, Function1 p)
    {
        return scala.util.parsing.combinator.Parsers.class.elem(this, kind, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser elem(Object e)
    {
        return scala.util.parsing.combinator.Parsers.class.elem(this, e);
    }

    public scala.util.parsing.combinator.Parsers.Parser accept(Object e)
    {
        return scala.util.parsing.combinator.Parsers.class.accept(this, e);
    }

    public scala.util.parsing.combinator.Parsers.Parser accept(Object es, Function1 evidence$1)
    {
        return scala.util.parsing.combinator.Parsers.class.accept(this, es, evidence$1);
    }

    public scala.util.parsing.combinator.Parsers.Parser accept(String expected, PartialFunction f)
    {
        return scala.util.parsing.combinator.Parsers.class.accept(this, expected, f);
    }

    public scala.util.parsing.combinator.Parsers.Parser acceptIf(Function1 p, Function1 err)
    {
        return scala.util.parsing.combinator.Parsers.class.acceptIf(this, p, err);
    }

    public scala.util.parsing.combinator.Parsers.Parser acceptMatch(String expected, PartialFunction f)
    {
        return scala.util.parsing.combinator.Parsers.class.acceptMatch(this, expected, f);
    }

    public scala.util.parsing.combinator.Parsers.Parser acceptSeq(Object es, Function1 evidence$2)
    {
        return scala.util.parsing.combinator.Parsers.class.acceptSeq(this, es, evidence$2);
    }

    public scala.util.parsing.combinator.Parsers.Parser failure(String msg)
    {
        return scala.util.parsing.combinator.Parsers.class.failure(this, msg);
    }

    public scala.util.parsing.combinator.Parsers.Parser err(String msg)
    {
        return scala.util.parsing.combinator.Parsers.class.err(this, msg);
    }

    public scala.util.parsing.combinator.Parsers.Parser success(Object v)
    {
        return scala.util.parsing.combinator.Parsers.class.success(this, v);
    }

    public scala.util.parsing.combinator.Parsers.Parser log(Function0 p, String name)
    {
        return scala.util.parsing.combinator.Parsers.class.log(this, p, name);
    }

    public scala.util.parsing.combinator.Parsers.Parser rep(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.rep(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser repsep(Function0 p, Function0 q)
    {
        return scala.util.parsing.combinator.Parsers.class.repsep(this, p, q);
    }

    public scala.util.parsing.combinator.Parsers.Parser rep1(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.rep1(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser rep1(Function0 first, Function0 p0)
    {
        return scala.util.parsing.combinator.Parsers.class.rep1(this, first, p0);
    }

    public scala.util.parsing.combinator.Parsers.Parser repN(int num, Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.repN(this, num, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser rep1sep(Function0 p, Function0 q)
    {
        return scala.util.parsing.combinator.Parsers.class.rep1sep(this, p, q);
    }

    public scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 p, Function0 q)
    {
        return scala.util.parsing.combinator.Parsers.class.chainl1(this, p, q);
    }

    public scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 first, Function0 p, Function0 q)
    {
        return scala.util.parsing.combinator.Parsers.class.chainl1(this, first, p, q);
    }

    public scala.util.parsing.combinator.Parsers.Parser chainr1(Function0 p, Function0 q, Function2 combine, Object first)
    {
        return scala.util.parsing.combinator.Parsers.class.chainr1(this, p, q, combine, first);
    }

    public scala.util.parsing.combinator.Parsers.Parser opt(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.opt(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser not(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.not(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser guard(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.guard(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser positioned(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.positioned(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser phrase(scala.util.parsing.combinator.Parsers.Parser p)
    {
        return scala.util.parsing.combinator.Parsers.class.phrase(this, p);
    }

    public Function1 mkList()
    {
        return scala.util.parsing.combinator.Parsers.class.mkList(this);
    }

    public Lexer lexical()
    {
        return lexical;
    }

    public Function1 defaultNumberParser()
    {
        return defaultNumberParser;
    }

    public void defaultNumberParser_$eq(Function1 x$1)
    {
        defaultNumberParser = x$1;
    }

    public ThreadLocal numberParser()
    {
        return numberParser;
    }

    public scala.util.parsing.combinator.Parsers.Parser root()
    {
        return jsonObj().$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.jsonArray();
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

    public scala.util.parsing.combinator.Parsers.Parser jsonObj()
    {
        return keyword("{").$tilde$greater(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.repsep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.objEntry();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.jsonObj._cls1 $outer;

                    public 
                    {
                        if(.anonfun.jsonObj._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.jsonObj._cls1.this;
                            super();
                            return;
                        }
                    }
                }
, new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.keyword(",");
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.jsonObj._cls1 $outer;

                    public 
                    {
                        if(.anonfun.jsonObj._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.jsonObj._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Parser scala$util$parsing$json$Parser$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Parser $outer;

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
).$less$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword("}");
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
).$up$up(new Serializable() {

            public final JSONObject apply(List x0$2)
            {
                if(x0$2 instanceof List)
                    return new JSONObject((Map)Predef$.MODULE$.Map().apply(x0$2));
                else
                    throw new MatchError(x0$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser jsonArray()
    {
        return keyword("[").$tilde$greater(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.repsep(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.value();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.jsonArray._cls1 $outer;

                    public 
                    {
                        if(.anonfun.jsonArray._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.jsonArray._cls1.this;
                            super();
                            return;
                        }
                    }
                }
, new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.keyword(",");
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.jsonArray._cls1 $outer;

                    public 
                    {
                        if(.anonfun.jsonArray._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.jsonArray._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Parser scala$util$parsing$json$Parser$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Parser $outer;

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
).$less$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword("]");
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
).$up$up(new Serializable() {

            public final JSONArray apply(List x0$3)
            {
                if(x0$3 instanceof List)
                    return new JSONArray(x0$3);
                else
                    throw new MatchError(x0$3);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser objEntry()
    {
        return stringVal().$tilde(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword(":").$tilde$greater(new Serializable() {

                    public final scala.util.parsing.combinator.Parsers.Parser apply()
                    {
                        return $outer.outer.value();
                    }

                    public final volatile Object apply()
                    {
                        return apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.objEntry._cls1 $outer;

                    public 
                    {
                        if(.anonfun.objEntry._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.objEntry._cls1.this;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public Parser scala$util$parsing$json$Parser$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            public final Parser $outer;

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
).$up$up(new Serializable() {

            public final Tuple2 apply(scala.util.parsing.combinator.Parsers..tilde x0$1)
            {
                if(x0$1 != null)
                    return new Tuple2(x0$1._1(), x0$1._2());
                else
                    throw new MatchError(x0$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.parsing.combinator.Parsers..tilde)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser value()
    {
        return jsonObj().$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.jsonArray();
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
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.number();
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
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword("true").$up$up$up(new Serializable() {

                    public final boolean apply()
                    {
                        return true;
                    }

                    public boolean apply$mcZ$sp()
                    {
                        return true;
                    }

                    public final volatile Object apply()
                    {
                        return BoxesRunTime.boxToBoolean(apply());
                    }

                    public static final long serialVersionUID = 0L;

                }
);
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
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword("false").$up$up$up(new Serializable() {

                    public final boolean apply()
                    {
                        return false;
                    }

                    public boolean apply$mcZ$sp()
                    {
                        return false;
                    }

                    public final volatile Object apply()
                    {
                        return BoxesRunTime.boxToBoolean(apply());
                    }

                    public static final long serialVersionUID = 0L;

                }
);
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
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.keyword("null").$up$up$up(new Serializable() {

                    public final Null$ apply()
                    {
                        return null;
                    }

                    public final volatile Object apply()
                    {
                        apply();
                        return null;
                    }

                    public static final long serialVersionUID = 0L;

                }
);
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
).$bar(new Serializable() {

            public final scala.util.parsing.combinator.Parsers.Parser apply()
            {
                return $outer.stringVal();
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

    public scala.util.parsing.combinator.Parsers.Parser stringVal()
    {
        return accept("string", new Serializable() {

            public final Object applyOrElse(scala.util.parsing.combinator.token.Tokens.Token x1, Function1 default)
            {
                Object obj;
                if(x1 instanceof scala.util.parsing.combinator.token.StdTokens.StringLit)
                {
                    scala.util.parsing.combinator.token.StdTokens.StringLit stringlit = (scala.util.parsing.combinator.token.StdTokens.StringLit)x1;
                    obj = stringlit.chars();
                } else
                {
                    obj = default.apply(x1);
                }
                return obj;
            }

            public final boolean isDefinedAt(scala.util.parsing.combinator.token.Tokens.Token x1)
            {
                boolean flag;
                if(x1 instanceof scala.util.parsing.combinator.token.StdTokens.StringLit)
                    flag = true;
                else
                    flag = false;
                return flag;
            }

            public final volatile boolean isDefinedAt(Object x)
            {
                return isDefinedAt((scala.util.parsing.combinator.token.Tokens.Token)x);
            }

            public final volatile Object applyOrElse(Object x, Function1 default)
            {
                return applyOrElse((scala.util.parsing.combinator.token.Tokens.Token)x, default);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser number()
    {
        return accept("number", new Serializable() {

            public final Object applyOrElse(scala.util.parsing.combinator.token.Tokens.Token x2, Function1 default)
            {
                Object obj;
                if(x2 instanceof scala.util.parsing.combinator.token.StdTokens.NumericLit)
                {
                    scala.util.parsing.combinator.token.StdTokens.NumericLit numericlit = (scala.util.parsing.combinator.token.StdTokens.NumericLit)x2;
                    obj = ((Function1)$outer.numberParser().get()).apply(numericlit.chars());
                } else
                {
                    obj = default.apply(x2);
                }
                return obj;
            }

            public final boolean isDefinedAt(scala.util.parsing.combinator.token.Tokens.Token x2)
            {
                boolean flag;
                if(x2 instanceof scala.util.parsing.combinator.token.StdTokens.NumericLit)
                    flag = true;
                else
                    flag = false;
                return flag;
            }

            public final volatile boolean isDefinedAt(Object x)
            {
                return isDefinedAt((scala.util.parsing.combinator.token.Tokens.Token)x);
            }

            public final volatile Object applyOrElse(Object x, Function1 default)
            {
                return applyOrElse((scala.util.parsing.combinator.token.Tokens.Token)x, default);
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

    public volatile Tokens lexical()
    {
        return lexical();
    }

    public Parser()
    {
        scala.util.parsing.combinator.Parsers.class.$init$(this);
        scala.util.parsing.combinator.syntactical.StdTokenParsers.class.$init$(this);
        scala.util.parsing.combinator.ImplicitConversions.class.$init$(this);
        lexical().reserved().$plus$plus$eq(List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
            "true", "false", "null"
        }))));
        lexical().delimiters().$plus$plus$eq(List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
            "{", "}", "[", "]", ":", ","
        }))));
        defaultNumberParser = new Serializable() {

            public final double apply(String x$1)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return (new StringOps(x$1)).toDouble();
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToDouble(apply((String)v1));
            }

            public static final long serialVersionUID = 0L;

        }
;
    }

    private final Lexer lexical = new Lexer();
    private Function1 defaultNumberParser;
    private final ThreadLocal numberParser = new ThreadLocal() {

        public Function1 initialValue()
        {
            return $outer.defaultNumberParser();
        }

        public volatile Object initialValue()
        {
            return initialValue();
        }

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
;
    private final HashMap keywordCache;
    private final DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
    private volatile scala.util.parsing.combinator.Parsers.Success. Success$module;
    private volatile boolean bitmap$0;
    private volatile scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$module;
    private volatile scala.util.parsing.combinator.Parsers.Failure. Failure$module;
    private volatile scala.util.parsing.combinator.Parsers.Error. Error$module;
    private volatile scala.util.parsing.combinator.Parsers..tilde. $tilde$module;
}
