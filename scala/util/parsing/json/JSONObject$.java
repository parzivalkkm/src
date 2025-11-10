// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.immutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.util.parsing.json:
//            JSONObject

public final class JSONObject$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "JSONObject";
    }

    public JSONObject apply(Map obj)
    {
        return new JSONObject(obj);
    }

    public Option unapply(JSONObject x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.obj()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((Map)v1);
    }

    private JSONObject$()
    {
    }

    public static final JSONObject$ MODULE$ = this;

    static 
    {
        new JSONObject$();
    }

    // Unreferenced inner class scala/util/parsing/json/JSONObject$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
