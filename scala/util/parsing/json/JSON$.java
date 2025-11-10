// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JSON.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.lexical.Scanners;

// Referenced classes of package scala.util.parsing.json:
//            Parser, JSONObject, JSONArray

public final class JSON$ extends Parser
{

    public Object scala$util$parsing$json$JSON$$unRaw(Object in)
    {
        Object obj;
        if(in instanceof JSONObject)
        {
            JSONObject jsonobject = (JSONObject)in;
            obj = ((TraversableOnce)jsonobject.obj().map(new Serializable() {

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
, Map$.MODULE$.canBuildFrom())).toList();
        } else
        if(in instanceof JSONArray)
        {
            JSONArray jsonarray = (JSONArray)in;
            obj = jsonarray.list().map(new Serializable() {

                public final Object apply(Object in)
                {
                    return JSON$.MODULE$.scala$util$parsing$json$JSON$$unRaw(in);
                }

                public static final long serialVersionUID = 0L;

            }
, List$.MODULE$.canBuildFrom());
        } else
        {
            obj = in;
        }
        return obj;
    }

    public Option parseRaw(String input)
    {
        scala.util.parsing.combinator.Parsers.ParseResult parseresult = phrase(root()).apply(new scala.util.parsing.combinator.lexical.Scanners.Scanner(lexical(), input));
        Object obj;
        if(parseresult instanceof scala.util.parsing.combinator.Parsers.Success)
        {
            scala.util.parsing.combinator.Parsers.Success success = (scala.util.parsing.combinator.Parsers.Success)parseresult;
            obj = new Some(success.result());
        } else
        {
            obj = None$.MODULE$;
        }
        return ((Option) (obj));
    }

    public Option parseFull(String input)
    {
        Object obj;
        Option option;
        option = parseRaw(input);
        if(option instanceof Some)
        {
            Some some = (Some)option;
            obj = new Some(resolveType(some.x()));
            break MISSING_BLOCK_LABEL_68;
        }
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_56;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_70;
        break MISSING_BLOCK_LABEL_64;
        option;
        equals();
        JVM INSTR ifeq 70;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_64;
_L2:
        break MISSING_BLOCK_LABEL_70;
        obj = None$.MODULE$;
        return ((Option) (obj));
        throw new MatchError(option);
    }

    public Object resolveType(Object input)
    {
        Object obj;
        if(input instanceof JSONObject)
        {
            JSONObject jsonobject = (JSONObject)input;
            obj = jsonobject.obj().transform(new Serializable() {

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
, Map$.MODULE$.canBuildFrom());
        } else
        if(input instanceof JSONArray)
        {
            JSONArray jsonarray = (JSONArray)input;
            obj = jsonarray.list().map(new Serializable() {

                public final Object apply(Object input)
                {
                    return JSON$.MODULE$.resolveType(input);
                }

                public static final long serialVersionUID = 0L;

            }
, List$.MODULE$.canBuildFrom());
        } else
        {
            obj = input;
        }
        return obj;
    }

    public void globalNumberParser_$eq(Function1 f)
    {
        defaultNumberParser_$eq(f);
    }

    public Function1 globalNumberParser()
    {
        return defaultNumberParser();
    }

    public void perThreadNumberParser_$eq(Function1 f)
    {
        numberParser().set(f);
    }

    public Function1 perThreadNumberParser()
    {
        return (Function1)numberParser().get();
    }

    private JSON$()
    {
    }

    public static final JSON$ MODULE$ = this;

    static 
    {
        new JSON$();
    }
}
