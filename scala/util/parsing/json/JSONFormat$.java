// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.TraversableOnce;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.json:
//            JSONFormat

public final class JSONFormat$
{

    public Function1 defaultFormatter()
    {
        return defaultFormatter;
    }

    public String quoteString(String s)
    {
        Predef$ predef$ = Predef$.MODULE$;
        Predef$ predef$1;
        return ((TraversableOnce)scala.collection.TraversableLike.class.map(new StringOps(s), new Serializable() {

            public final Object apply(char x0$5)
            {
                x0$5;
                JVM INSTR lookupswitch 8: default 76
            //                           8: 165
            //                           9: 145
            //                           10: 155
            //                           12: 160
            //                           13: 150
            //                           34: 180
            //                           47: 170
            //                           92: 175;
                   goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9
_L1:
                if((x0$5 < '\0' || x0$5 > '\037') && (x0$5 < '\177' || x0$5 > '\237')) goto _L11; else goto _L10
_L10:
                Predef$ predef$2 = Predef$.MODULE$;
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
, new scala.LowPriorityImplicits..anon._cls1(predef$1 = Predef$.MODULE$))).mkString();
    }

    private JSONFormat$()
    {
    }

    public static final JSONFormat$ MODULE$ = this;
    private final Function1 defaultFormatter = new anonfun._cls1();

    static 
    {
        new JSONFormat$();
    }
}
