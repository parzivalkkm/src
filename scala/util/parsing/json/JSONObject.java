// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.Iterator;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Iterable$;
import scala.collection.immutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.util.parsing.json:
//            JSONType, JSONObject$

public class JSONObject extends JSONType
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return JSONObject$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return JSONObject$.MODULE$.compose(function1);
    }

    public Map obj()
    {
        return obj;
    }

    public String toString(Function1 formatter)
    {
        return (new StringBuilder()).append("{").append(((TraversableOnce)obj().map(new Serializable(formatter) {

            public final String apply(Tuple2 x0$4)
            {
                if(x0$4 != null)
                    return (new StringBuilder()).append((String)formatter$1.apply(((String)x0$4._1()).toString())).append(" : ").append(formatter$1.apply(x0$4._2())).toString();
                else
                    throw new MatchError(x0$4);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 formatter$1;

            public 
            {
                this.formatter$1 = formatter$1;
                super();
            }
        }
, Iterable$.MODULE$.canBuildFrom())).mkString(", ")).append("}").toString();
    }

    public JSONObject copy(Map obj)
    {
        return new JSONObject(obj);
    }

    public Map copy$default$1()
    {
        return obj();
    }

    public String productPrefix()
    {
        return "JSONObject";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return obj();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof JSONObject;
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
        if(x$1 instanceof JSONObject)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Map map;
        JSONObject jsonobject;
        Map map1;
        jsonobject = (JSONObject)x$1;
        map1 = obj();
        map1;
        map1;
        map = jsonobject.obj();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(map == null) goto _L8; else goto _L7
_L6:
        map;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!jsonobject.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public JSONObject(Map obj)
    {
        this.obj = obj;
        super();
        scala.Product.class.$init$(this);
    }

    private final Map obj;
}
