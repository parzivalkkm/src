// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.PartialFunction;
import scala.Predef$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.util.DynamicVariable;
import scala.util.matching.Regex;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.RegexParsers;
import scala.util.parsing.input.CharSequenceReader;
import scala.util.parsing.input.Reader;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            RegexTest

/**
 * @deprecated Class RegexTest$ is deprecated
 */

public final class RegexTest$
    implements RegexParsers
{

    public Regex whiteSpace()
    {
        return whiteSpace;
    }

    public scala.util.parsing.combinator.Parsers.Parser scala$util$parsing$combinator$RegexParsers$$super$positioned(Function0 p)
    {
        return scala.util.parsing.combinator.Parsers.class.positioned(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser scala$util$parsing$combinator$RegexParsers$$super$phrase(scala.util.parsing.combinator.Parsers.Parser p)
    {
        return scala.util.parsing.combinator.Parsers.class.phrase(this, p);
    }

    public void scala$util$parsing$combinator$RegexParsers$_setter_$whiteSpace_$eq(Regex x$1)
    {
        whiteSpace = x$1;
    }

    public boolean skipWhitespace()
    {
        return scala.util.parsing.combinator.RegexParsers.class.skipWhitespace(this);
    }

    public int handleWhiteSpace(CharSequence source, int offset)
    {
        return scala.util.parsing.combinator.RegexParsers.class.handleWhiteSpace(this, source, offset);
    }

    public scala.util.parsing.combinator.Parsers.Parser literal(String s)
    {
        return scala.util.parsing.combinator.RegexParsers.class.literal(this, s);
    }

    public scala.util.parsing.combinator.Parsers.Parser regex(Regex r)
    {
        return scala.util.parsing.combinator.RegexParsers.class.regex(this, r);
    }

    public scala.util.parsing.combinator.Parsers.Parser positioned(Function0 p)
    {
        return scala.util.parsing.combinator.RegexParsers.class.positioned(this, p);
    }

    public scala.util.parsing.combinator.Parsers.Parser phrase(scala.util.parsing.combinator.Parsers.Parser p)
    {
        return scala.util.parsing.combinator.RegexParsers.class.phrase(this, p);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser p, Reader in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parse(this, p, in);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser p, CharSequence in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parse(this, p, in);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser p, java.io.Reader in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parse(this, p, in);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser p, Reader in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parseAll(this, p, in);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser p, java.io.Reader in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parseAll(this, p, in);
    }

    public scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser p, CharSequence in)
    {
        return scala.util.parsing.combinator.RegexParsers.class.parseAll(this, p, in);
    }

    private scala.util.parsing.combinator.Parsers.Success. Success$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if(Success$module == null)
            Success$module = new scala.util.parsing.combinator.Parsers.Success.(this);
        this;
        JVM INSTR monitorexit ;
        return Success$module;
        regextest$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Success. Success()
    {
        return Success$module != null ? Success$module : Success$lzycompute();
    }

    private DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scala$util$parsing$combinator$Parsers$$lastNoSuccessVar = scala.util.parsing.combinator.Parsers.class.scala$util$parsing$combinator$Parsers$$lastNoSuccessVar(this);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
        regextest$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar()
    {
        return bitmap$0 ? scala$util$parsing$combinator$Parsers$$lastNoSuccessVar : scala$util$parsing$combinator$Parsers$$lastNoSuccessVar$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if(NoSuccess$module == null)
            NoSuccess$module = new scala.util.parsing.combinator.Parsers.NoSuccess.(this);
        this;
        JVM INSTR monitorexit ;
        return NoSuccess$module;
        regextest$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess()
    {
        return NoSuccess$module != null ? NoSuccess$module : NoSuccess$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Failure. Failure$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if(Failure$module == null)
            Failure$module = new scala.util.parsing.combinator.Parsers.Failure.(this);
        this;
        JVM INSTR monitorexit ;
        return Failure$module;
        regextest$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Failure. Failure()
    {
        return Failure$module != null ? Failure$module : Failure$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers.Error. Error$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if(Error$module == null)
            Error$module = new scala.util.parsing.combinator.Parsers.Error.(this);
        this;
        JVM INSTR monitorexit ;
        return Error$module;
        regextest$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.util.parsing.combinator.Parsers.Error. Error()
    {
        return Error$module != null ? Error$module : Error$lzycompute();
    }

    private scala.util.parsing.combinator.Parsers..tilde. $tilde$lzycompute()
    {
        RegexTest$ regextest$ = this;
        JVM INSTR monitorenter ;
        if($tilde$module == null)
            $tilde$module = new scala.util.parsing.combinator.Parsers..tilde.(this);
        this;
        JVM INSTR monitorexit ;
        return $tilde$module;
        regextest$;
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

    public Function1 mkList()
    {
        return scala.util.parsing.combinator.Parsers.class.mkList(this);
    }

    public scala.util.parsing.combinator.Parsers.Parser ident()
    {
        return ident;
    }

    public scala.util.parsing.combinator.Parsers.Parser number()
    {
        return number;
    }

    public scala.util.parsing.combinator.Parsers.Parser string()
    {
        return string;
    }

    public scala.util.parsing.combinator.Parsers.Parser parser()
    {
        return parser;
    }

    public void main(String args[])
    {
        String in = Predef$.MODULE$.refArrayOps((Object[])args).mkString(" ");
        Predef$.MODULE$.println((new StringBuilder()).append("\nin : ").append(in).toString());
        Predef$.MODULE$.println(phrase(parser()).apply(new CharSequenceReader(in)));
    }

    private RegexTest$()
    {
        scala.util.parsing.combinator.Parsers.class.$init$(this);
        scala.util.parsing.combinator.RegexParsers.class.$init$(this);
        Predef$ predef$ = Predef$.MODULE$;
        Predef$ predef$1 = Predef$.MODULE$;
        Predef$ predef$2 = Predef$.MODULE$;
    }

    public static final RegexTest$ MODULE$ = this;
    private final scala.util.parsing.combinator.Parsers.Parser ident = regex((new StringOps("[a-zA-Z_]\\w*")).r()).$up$up(new anonfun._cls1());
    private final scala.util.parsing.combinator.Parsers.Parser number = regex((new StringOps("\\d\\d*")).r()).$up$up(new anonfun._cls2());
    private final scala.util.parsing.combinator.Parsers.Parser string = regex((new StringOps("\".*\"")).r()).$up$up(new anonfun._cls3());
    private final scala.util.parsing.combinator.Parsers.Parser parser = ident().$bar(new anonfun._cls4()).$bar(new anonfun._cls5()).$times();
    private final Regex whiteSpace;
    private final DynamicVariable scala$util$parsing$combinator$Parsers$$lastNoSuccessVar;
    private volatile scala.util.parsing.combinator.Parsers.Success. Success$module;
    private volatile boolean bitmap$0;
    private volatile scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess$module;
    private volatile scala.util.parsing.combinator.Parsers.Failure. Failure$module;
    private volatile scala.util.parsing.combinator.Parsers.Error. Error$module;
    private volatile scala.util.parsing.combinator.Parsers..tilde. $tilde$module;

    static 
    {
        new RegexTest$();
    }
}
