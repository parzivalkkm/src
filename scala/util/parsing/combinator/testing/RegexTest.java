// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import java.io.Reader;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.PartialFunction;
import scala.Predef$;
import scala.Serializable;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.util.matching.Regex;
import scala.util.parsing.combinator.Parsers;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            RegexTest$, Ident, Number, Str

public final class RegexTest
{

    public static Function1 mkList()
    {
        return RegexTest$.MODULE$.mkList();
    }

    public static scala.util.parsing.combinator.Parsers.Parser guard(Function0 function0)
    {
        return RegexTest$.MODULE$.guard(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser not(Function0 function0)
    {
        return RegexTest$.MODULE$.not(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser opt(Function0 function0)
    {
        return RegexTest$.MODULE$.opt(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainr1(Function0 function0, Function0 function0_1, Function2 function2, Object obj)
    {
        return RegexTest$.MODULE$.chainr1(function0, function0_1, function2, obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 function0, Function0 function0_1, Function0 function0_2)
    {
        return RegexTest$.MODULE$.chainl1(function0, function0_1, function0_2);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 function0, Function0 function0_1)
    {
        return RegexTest$.MODULE$.chainl1(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1sep(Function0 function0, Function0 function0_1)
    {
        return RegexTest$.MODULE$.rep1sep(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser repN(int i, Function0 function0)
    {
        return RegexTest$.MODULE$.repN(i, function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1(Function0 function0, Function0 function0_1)
    {
        return RegexTest$.MODULE$.rep1(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1(Function0 function0)
    {
        return RegexTest$.MODULE$.rep1(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser repsep(Function0 function0, Function0 function0_1)
    {
        return RegexTest$.MODULE$.repsep(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep(Function0 function0)
    {
        return RegexTest$.MODULE$.rep(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser log(Function0 function0, String s)
    {
        return RegexTest$.MODULE$.log(function0, s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser success(Object obj)
    {
        return RegexTest$.MODULE$.success(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser err(String s)
    {
        return RegexTest$.MODULE$.err(s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser failure(String s)
    {
        return RegexTest$.MODULE$.failure(s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptSeq(Object obj, Function1 function1)
    {
        return RegexTest$.MODULE$.acceptSeq(obj, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptMatch(String s, PartialFunction partialfunction)
    {
        return RegexTest$.MODULE$.acceptMatch(s, partialfunction);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptIf(Function1 function1, Function1 function1_1)
    {
        return RegexTest$.MODULE$.acceptIf(function1, function1_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(String s, PartialFunction partialfunction)
    {
        return RegexTest$.MODULE$.accept(s, partialfunction);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(Object obj, Function1 function1)
    {
        return RegexTest$.MODULE$.accept(obj, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(Object obj)
    {
        return RegexTest$.MODULE$.accept(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser elem(Object obj)
    {
        return RegexTest$.MODULE$.elem(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser elem(String s, Function1 function1)
    {
        return RegexTest$.MODULE$.elem(s, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser commit(Function0 function0)
    {
        return RegexTest$.MODULE$.commit(function0);
    }

    public static scala.util.parsing.combinator.Parsers.OnceParser OnceParser(Function1 function1)
    {
        return RegexTest$.MODULE$.OnceParser(function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser Parser(Function1 function1)
    {
        return RegexTest$.MODULE$.Parser(function1);
    }

    public static void lastNoSuccess_$eq(scala.util.parsing.combinator.Parsers.NoSuccess nosuccess)
    {
        RegexTest$.MODULE$.lastNoSuccess_$eq(nosuccess);
    }

    public static scala.util.parsing.combinator.Parsers.NoSuccess lastNoSuccess()
    {
        return RegexTest$.MODULE$.lastNoSuccess();
    }

    public static scala.util.parsing.combinator.Parsers..tilde. $tilde()
    {
        return RegexTest$.MODULE$.$tilde();
    }

    public static scala.util.parsing.combinator.Parsers.Error. Error()
    {
        return RegexTest$.MODULE$.Error();
    }

    public static scala.util.parsing.combinator.Parsers.Failure. Failure()
    {
        return RegexTest$.MODULE$.Failure();
    }

    public static scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess()
    {
        return RegexTest$.MODULE$.NoSuccess();
    }

    public static scala.util.parsing.combinator.Parsers.Success. Success()
    {
        return RegexTest$.MODULE$.Success();
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser parser1, CharSequence charsequence)
    {
        return RegexTest$.MODULE$.parseAll(parser1, charsequence);
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser parser1, Reader reader)
    {
        return RegexTest$.MODULE$.parseAll(parser1, reader);
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parseAll(scala.util.parsing.combinator.Parsers.Parser parser1, scala.util.parsing.input.Reader reader)
    {
        return RegexTest$.MODULE$.parseAll(parser1, reader);
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser parser1, Reader reader)
    {
        return RegexTest$.MODULE$.parse(parser1, reader);
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser parser1, CharSequence charsequence)
    {
        return RegexTest$.MODULE$.parse(parser1, charsequence);
    }

    public static scala.util.parsing.combinator.Parsers.ParseResult parse(scala.util.parsing.combinator.Parsers.Parser parser1, scala.util.parsing.input.Reader reader)
    {
        return RegexTest$.MODULE$.parse(parser1, reader);
    }

    public static scala.util.parsing.combinator.Parsers.Parser phrase(scala.util.parsing.combinator.Parsers.Parser parser1)
    {
        return RegexTest$.MODULE$.phrase(parser1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser positioned(Function0 function0)
    {
        return RegexTest$.MODULE$.positioned(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser regex(Regex regex1)
    {
        return RegexTest$.MODULE$.regex(regex1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser literal(String s)
    {
        return RegexTest$.MODULE$.literal(s);
    }

    public static int handleWhiteSpace(CharSequence charsequence, int i)
    {
        return RegexTest$.MODULE$.handleWhiteSpace(charsequence, i);
    }

    public static boolean skipWhitespace()
    {
        return RegexTest$.MODULE$.skipWhitespace();
    }

    public static void scala$util$parsing$combinator$RegexParsers$_setter_$whiteSpace_$eq(Regex regex1)
    {
        RegexTest$.MODULE$.scala$util$parsing$combinator$RegexParsers$_setter_$whiteSpace_$eq(regex1);
    }

    public static Regex whiteSpace()
    {
        return RegexTest$.MODULE$.whiteSpace();
    }

    public static void main(String args[])
    {
        RegexTest$.MODULE$.main(args);
    }

    public static scala.util.parsing.combinator.Parsers.Parser parser()
    {
        return RegexTest$.MODULE$.parser();
    }

    public static scala.util.parsing.combinator.Parsers.Parser string()
    {
        return RegexTest$.MODULE$.string();
    }

    public static scala.util.parsing.combinator.Parsers.Parser number()
    {
        return RegexTest$.MODULE$.number();
    }

    public static scala.util.parsing.combinator.Parsers.Parser ident()
    {
        return RegexTest$.MODULE$.ident();
    }

    // Unreferenced inner class scala/util/parsing/combinator/testing/RegexTest$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Ident apply(String s)
        {
            return new Ident(s);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/testing/RegexTest$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Number apply(String s)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return new Number((new StringOps(s)).toInt());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/testing/RegexTest$$anonfun$3

/* anonymous class */
    public static class .anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final Str apply(String s)
        {
            return new Str(s.substring(1, s.length() - 1));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/testing/RegexTest$$anonfun$4

/* anonymous class */
    public static class .anonfun._cls4 extends AbstractFunction0
        implements Serializable
    {

        public final scala.util.parsing.combinator.Parsers.Parser apply()
        {
            return RegexTest$.MODULE$.number();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/testing/RegexTest$$anonfun$5

/* anonymous class */
    public static class .anonfun._cls5 extends AbstractFunction0
        implements Serializable
    {

        public final scala.util.parsing.combinator.Parsers.Parser apply()
        {
            return RegexTest$.MODULE$.string();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }

}
