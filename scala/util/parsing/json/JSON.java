// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JSON.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.mutable.HashMap;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.util.parsing.combinator.Parsers;

// Referenced classes of package scala.util.parsing.json:
//            JSON$, Lexer

public final class JSON
{

    public static Function1 perThreadNumberParser()
    {
        return JSON$.MODULE$.perThreadNumberParser();
    }

    public static void perThreadNumberParser_$eq(Function1 function1)
    {
        JSON$.MODULE$.perThreadNumberParser_$eq(function1);
    }

    public static Function1 globalNumberParser()
    {
        return JSON$.MODULE$.globalNumberParser();
    }

    public static void globalNumberParser_$eq(Function1 function1)
    {
        JSON$.MODULE$.globalNumberParser_$eq(function1);
    }

    public static Object resolveType(Object obj)
    {
        return JSON$.MODULE$.resolveType(obj);
    }

    public static Option parseFull(String s)
    {
        return JSON$.MODULE$.parseFull(s);
    }

    public static Option parseRaw(String s)
    {
        return JSON$.MODULE$.parseRaw(s);
    }

    public static Function1 mkList()
    {
        return JSON$.MODULE$.mkList();
    }

    public static scala.util.parsing.combinator.Parsers.Parser phrase(scala.util.parsing.combinator.Parsers.Parser parser)
    {
        return JSON$.MODULE$.phrase(parser);
    }

    public static scala.util.parsing.combinator.Parsers.Parser positioned(Function0 function0)
    {
        return JSON$.MODULE$.positioned(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser guard(Function0 function0)
    {
        return JSON$.MODULE$.guard(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser not(Function0 function0)
    {
        return JSON$.MODULE$.not(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser opt(Function0 function0)
    {
        return JSON$.MODULE$.opt(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainr1(Function0 function0, Function0 function0_1, Function2 function2, Object obj)
    {
        return JSON$.MODULE$.chainr1(function0, function0_1, function2, obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 function0, Function0 function0_1, Function0 function0_2)
    {
        return JSON$.MODULE$.chainl1(function0, function0_1, function0_2);
    }

    public static scala.util.parsing.combinator.Parsers.Parser chainl1(Function0 function0, Function0 function0_1)
    {
        return JSON$.MODULE$.chainl1(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1sep(Function0 function0, Function0 function0_1)
    {
        return JSON$.MODULE$.rep1sep(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser repN(int i, Function0 function0)
    {
        return JSON$.MODULE$.repN(i, function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1(Function0 function0, Function0 function0_1)
    {
        return JSON$.MODULE$.rep1(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep1(Function0 function0)
    {
        return JSON$.MODULE$.rep1(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser repsep(Function0 function0, Function0 function0_1)
    {
        return JSON$.MODULE$.repsep(function0, function0_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser rep(Function0 function0)
    {
        return JSON$.MODULE$.rep(function0);
    }

    public static scala.util.parsing.combinator.Parsers.Parser log(Function0 function0, String s)
    {
        return JSON$.MODULE$.log(function0, s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser success(Object obj)
    {
        return JSON$.MODULE$.success(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser err(String s)
    {
        return JSON$.MODULE$.err(s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser failure(String s)
    {
        return JSON$.MODULE$.failure(s);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptSeq(Object obj, Function1 function1)
    {
        return JSON$.MODULE$.acceptSeq(obj, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptMatch(String s, PartialFunction partialfunction)
    {
        return JSON$.MODULE$.acceptMatch(s, partialfunction);
    }

    public static scala.util.parsing.combinator.Parsers.Parser acceptIf(Function1 function1, Function1 function1_1)
    {
        return JSON$.MODULE$.acceptIf(function1, function1_1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(String s, PartialFunction partialfunction)
    {
        return JSON$.MODULE$.accept(s, partialfunction);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(Object obj, Function1 function1)
    {
        return JSON$.MODULE$.accept(obj, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser accept(Object obj)
    {
        return JSON$.MODULE$.accept(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser elem(Object obj)
    {
        return JSON$.MODULE$.elem(obj);
    }

    public static scala.util.parsing.combinator.Parsers.Parser elem(String s, Function1 function1)
    {
        return JSON$.MODULE$.elem(s, function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser commit(Function0 function0)
    {
        return JSON$.MODULE$.commit(function0);
    }

    public static scala.util.parsing.combinator.Parsers.OnceParser OnceParser(Function1 function1)
    {
        return JSON$.MODULE$.OnceParser(function1);
    }

    public static scala.util.parsing.combinator.Parsers.Parser Parser(Function1 function1)
    {
        return JSON$.MODULE$.Parser(function1);
    }

    public static void lastNoSuccess_$eq(scala.util.parsing.combinator.Parsers.NoSuccess nosuccess)
    {
        JSON$.MODULE$.lastNoSuccess_$eq(nosuccess);
    }

    public static scala.util.parsing.combinator.Parsers.NoSuccess lastNoSuccess()
    {
        return JSON$.MODULE$.lastNoSuccess();
    }

    public static scala.util.parsing.combinator.Parsers..tilde. $tilde()
    {
        return JSON$.MODULE$.$tilde();
    }

    public static scala.util.parsing.combinator.Parsers.Error. Error()
    {
        return JSON$.MODULE$.Error();
    }

    public static scala.util.parsing.combinator.Parsers.Failure. Failure()
    {
        return JSON$.MODULE$.Failure();
    }

    public static scala.util.parsing.combinator.Parsers.NoSuccess. NoSuccess()
    {
        return JSON$.MODULE$.NoSuccess();
    }

    public static scala.util.parsing.combinator.Parsers.Success. Success()
    {
        return JSON$.MODULE$.Success();
    }

    public static scala.util.parsing.combinator.Parsers.Parser ident()
    {
        return JSON$.MODULE$.ident();
    }

    public static scala.util.parsing.combinator.Parsers.Parser stringLit()
    {
        return JSON$.MODULE$.stringLit();
    }

    public static scala.util.parsing.combinator.Parsers.Parser numericLit()
    {
        return JSON$.MODULE$.numericLit();
    }

    public static scala.util.parsing.combinator.Parsers.Parser keyword(String s)
    {
        return JSON$.MODULE$.keyword(s);
    }

    public static void scala$util$parsing$combinator$syntactical$StdTokenParsers$_setter_$keywordCache_$eq(HashMap hashmap)
    {
        JSON$.MODULE$.scala$util$parsing$combinator$syntactical$StdTokenParsers$_setter_$keywordCache_$eq(hashmap);
    }

    public static HashMap keywordCache()
    {
        return JSON$.MODULE$.keywordCache();
    }

    public static Function1 headOptionTailToFunList(Function1 function1)
    {
        return JSON$.MODULE$.headOptionTailToFunList(function1);
    }

    public static Function1 flatten5(Function5 function5)
    {
        return JSON$.MODULE$.flatten5(function5);
    }

    public static Function1 flatten4(Function4 function4)
    {
        return JSON$.MODULE$.flatten4(function4);
    }

    public static Function1 flatten3(Function3 function3)
    {
        return JSON$.MODULE$.flatten3(function3);
    }

    public static Function1 flatten2(Function2 function2)
    {
        return JSON$.MODULE$.flatten2(function2);
    }

    public static scala.util.parsing.combinator.Parsers.Parser number()
    {
        return JSON$.MODULE$.number();
    }

    public static scala.util.parsing.combinator.Parsers.Parser stringVal()
    {
        return JSON$.MODULE$.stringVal();
    }

    public static scala.util.parsing.combinator.Parsers.Parser value()
    {
        return JSON$.MODULE$.value();
    }

    public static scala.util.parsing.combinator.Parsers.Parser objEntry()
    {
        return JSON$.MODULE$.objEntry();
    }

    public static scala.util.parsing.combinator.Parsers.Parser jsonArray()
    {
        return JSON$.MODULE$.jsonArray();
    }

    public static scala.util.parsing.combinator.Parsers.Parser jsonObj()
    {
        return JSON$.MODULE$.jsonObj();
    }

    public static scala.util.parsing.combinator.Parsers.Parser root()
    {
        return JSON$.MODULE$.root();
    }

    public static ThreadLocal numberParser()
    {
        return JSON$.MODULE$.numberParser();
    }

    public static Function1 defaultNumberParser()
    {
        return JSON$.MODULE$.defaultNumberParser();
    }

    public static Lexer lexical()
    {
        return JSON$.MODULE$.lexical();
    }

    // Unreferenced inner class scala/util/parsing/json/JSON$$anonfun$resolveType$1

/* anonymous class */
    public static class .anonfun.resolveType._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(String x0$2, Object x1$1)
        {
            Tuple2 tuple2 = new Tuple2(x0$2, x1$1);
            if(tuple2 != null)
                return JSON$.MODULE$.resolveType(tuple2._2());
            else
                throw new MatchError(tuple2);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((String)v1, v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/json/JSON$$anonfun$resolveType$2

/* anonymous class */
    public static class .anonfun.resolveType._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object input)
        {
            return JSON$.MODULE$.resolveType(input);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/json/JSON$$anonfun$scala$util$parsing$json$JSON$$unRaw$1

/* anonymous class */
    public static class .anonfun.scala.util.parsing.json.JSON..unRaw._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return new Tuple2(x0$1._1(), JSON$.MODULE$.scala$util$parsing$json$JSON$$unRaw(x0$1._2()));
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/json/JSON$$anonfun$scala$util$parsing$json$JSON$$unRaw$2

/* anonymous class */
    public static class .anonfun.scala.util.parsing.json.JSON..unRaw._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object in)
        {
            return JSON$.MODULE$.scala$util$parsing$json$JSON$$unRaw(in);
        }

        public static final long serialVersionUID = 0L;

    }

}
