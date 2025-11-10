// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexical.scala

package scala.util.parsing.combinator.lexical;

import scala.*;
import scala.collection.Seq;
import scala.runtime.*;
import scala.util.DynamicVariable;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.token.Tokens;

// Referenced classes of package scala.util.parsing.combinator.lexical:
//            Scanners

public abstract class Lexical
    implements Scanners, Tokens
{

    private scala.util.parsing.combinator.token.Tokens.ErrorToken. ErrorToken$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(ErrorToken$module == null)
            ErrorToken$module = new scala.util.parsing.combinator.token.Tokens.ErrorToken.(this);
        this;
        JVM INSTR monitorexit ;
        return ErrorToken$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.Tokens.ErrorToken. ErrorToken()
    {
        return ErrorToken$module != null ? ErrorToken$module : ErrorToken$lzycompute();
    }

    private scala.util.parsing.combinator.token.Tokens.EOF. EOF$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(EOF$module == null)
            EOF$module = new scala.util.parsing.combinator.token.Tokens.EOF.(this);
        this;
        JVM INSTR monitorexit ;
        return EOF$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.token.Tokens.EOF. EOF()
    {
        return EOF$module != null ? EOF$module : EOF$lzycompute();
    }

    public scala.util.parsing.combinator.token.Tokens.Token errorToken(String msg)
    {
        return scala.util.parsing.combinator.token.Tokens.class.errorToken(this, msg);
    }

    private scala.util.parsing.combinator.Parsers.Success. Success$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(Success$module == null)
            Success$module = new scala.util.parsing.combinator.Parsers.Success.(this);
        this;
        JVM INSTR monitorexit ;
        return Success$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Success. Success()
    {
        return Success$module != null ? Success$module : Success$lzycompute();
    }

    private DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scala$util$parsing$combinator$Parsers$$lastNoSuccessVar = scala.util.parsing.combinator.Parsers.class.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar(this);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar()
    {
        return bitmap$0 ? scala$util$parsing$combinator$Parsers$$lastNoSuccessVar : scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(NoSuccess$module == null)
            NoSuccess$module = new scala.util.parsing.combinator.Parsers.NoSuccess.(this);
        this;
        JVM INSTR monitorexit ;
        return NoSuccess$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess()
    {
        return NoSuccess$module != null ? NoSuccess$module : NoSuccess$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Failure. Failure$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(Failure$module == null)
            Failure$module = new scala.util.parsing.combinator.Parsers.Failure.(this);
        this;
        JVM INSTR monitorexit ;
        return Failure$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Failure. Failure()
    {
        return Failure$module != null ? Failure$module : Failure$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Error. Error$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if(Error$module == null)
            Error$module = new scala.util.parsing.combinator.Parsers.Error.(this);
        this;
        JVM INSTR monitorexit ;
        return Error$module;
        lexical;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Error. Error()
    {
        return Error$module != null ? Error$module : Error$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers..tilde. $tilde$lzycompute()
    {
        Lexical lexical = this;
        JVM INSTR monitorenter ;
        if($tilde$module == null)
            $tilde$module = new scala.util.parsing.combinator.Parsers..tilde.(this);
        this;
        JVM INSTR monitorexit ;
        return $tilde$module;
        lexical;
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

    public scala.util.parsing.combinator.Parsers.Parser letter()
    {
        return elem("letter", new Serializable() {

            public final boolean apply(char x$1)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return RichChar$.MODULE$.isLetter$extension(x$1);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser digit()
    {
        return elem("digit", new Serializable() {

            public final boolean apply(char x$2)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return RichChar$.MODULE$.isDigit$extension(x$2);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser chrExcept(Seq cs)
    {
        return elem("", new Serializable(cs) {

            public final boolean apply(char ch)
            {
                return cs$1.forall(new Serializable(ch) {

                    public final boolean apply(char x$3)
                    {
                        return ch$1 != x$3;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
                    }

                    public static final long serialVersionUID = 0L;
                    private final char ch$1;

                    public 
                    {
                        this.ch$1 = ch$1;
                        super();
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final Seq cs$1;

            public 
            {
                this.cs$1 = cs$1;
                super();
            }
        }
);
    }

    public scala.util.parsing.combinator.Parsers.Parser whitespaceChar()
    {
        return elem("space char", new Serializable() {

            public final boolean apply(char ch)
            {
                return ch <= ' ' && ch != '\032';
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public volatile Object errorToken(String msg)
    {
        return errorToken(msg);
    }

    public Lexical()
    {
        scala.util.parsing.combinator.Parsers.class.$init$(this);
        Scanners.class.$init$(this);
        scala.util.parsing.combinator.token.Tokens.class.$init$(this);
    }

    private final DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
    private volatile scala.util.parsing.combinator.token.Tokens.ErrorToken. ErrorToken$module;
    private volatile scala.util.parsing.combinator.token.Tokens.EOF. EOF$module;
    private volatile scala.util.parsing.combinator.Parsers.Success. Success$module;
    private volatile boolean bitmap$0;
    private volatile scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$module;
    private volatile scala.util.parsing.combinator.Parsers.Failure. Failure$module;
    private volatile scala.util.parsing.combinator.Parsers.Error. Error$module;
    private volatile scala.util.parsing.combinator.Parsers..tilde. $tilde$module;
}
