// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.parsing.json:
//            JSONType, JSONArray$

public class JSONArray extends JSONType
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return JSONArray$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return JSONArray$.MODULE$.compose(function1);
    }

    public List list()
    {
        return list;
    }

    public String toString(Function1 formatter)
    {
        return (new StringBuilder()).append("[").append(((TraversableOnce)list().map(formatter, List$.MODULE$.canBuildFrom())).mkString(", ")).append("]").toString();
    }

    public JSONArray copy(List list)
    {
        return new JSONArray(list);
    }

    public List copy$default$1()
    {
        return list();
    }

    public String productPrefix()
    {
        return "JSONArray";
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
            return list();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof JSONArray;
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
        if(x$1 instanceof JSONArray)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        List list1;
        JSONArray jsonarray;
        List list2;
        jsonarray = (JSONArray)x$1;
        list2 = list();
        list2;
        list2;
        list1 = jsonarray.list();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(list1 == null) goto _L8; else goto _L7
_L6:
        list1;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!jsonarray.canEqual(this)) goto _L7; else goto _L9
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

    public JSONArray(List list)
    {
        this.list = list;
        super();
        scala.Product.class.$init$(this);
    }

    private final List list;
}
