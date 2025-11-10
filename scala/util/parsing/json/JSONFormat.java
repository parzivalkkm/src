// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.json:
//            JSONFormat$, JSONObject, JSONArray

public final class JSONFormat
{

    public static String quoteString(String s)
    {
        return JSONFormat$.MODULE$.quoteString(s);
    }

    public static Function1 defaultFormatter()
    {
        return JSONFormat$.MODULE$.defaultFormatter();
    }

    // Unreferenced inner class scala/util/parsing/json/JSONFormat$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object x)
        {
            String s1;
            if(x instanceof String)
            {
                String s = (String)x;
                s1 = (new StringBuilder()).append("\"").append(JSONFormat$.MODULE$.quoteString(s)).append("\"").toString();
            } else
            if(x instanceof JSONObject)
            {
                JSONObject jsonobject = (JSONObject)x;
                s1 = jsonobject.toString(JSONFormat$.MODULE$.defaultFormatter());
            } else
            if(x instanceof JSONArray)
            {
                JSONArray jsonarray = (JSONArray)x;
                s1 = jsonarray.toString(JSONFormat$.MODULE$.defaultFormatter());
            } else
            {
                s1 = x.toString();
            }
            return s1;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/json/JSONFormat$$anonfun$quoteString$1

/* anonymous class */
    public static class .anonfun.quoteString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(char x0$5)
        {
            x0$5;
            JVM INSTR lookupswitch 8: default 76
        //                       8: 165
        //                       9: 145
        //                       10: 155
        //                       12: 160
        //                       13: 150
        //                       34: 180
        //                       47: 170
        //                       92: 175;
               goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9
_L1:
            if((x0$5 < '\0' || x0$5 > '\037') && (x0$5 < '\177' || x0$5 > '\237')) goto _L11; else goto _L10
_L10:
            Predef$ predef$ = Predef$.MODULE$;
            (new StringOps("\\u%04x")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                BoxesRunTime.boxToInteger(x0$5)
            }))));
              goto _L12
_L11:
            BoxesRunTime.boxToCharacter(x0$5);
              goto _L12
_L3:
            "\\t";
              goto _L12
_L6:
            "\\r";
              goto _L12
_L4:
            "\\n";
              goto _L12
_L5:
            "\\f";
              goto _L12
_L2:
            "\\b";
              goto _L12
_L8:
            "\\/";
              goto _L12
_L9:
            "\\\\";
              goto _L12
_L7:
            "\\\"";
_L12:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToChar(v1));
        }

        public static final long serialVersionUID = 0L;

    }

}
