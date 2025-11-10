// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.scala

package scala.util.parsing.json;

import scala.*;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.util.parsing.json:
//            JSONArray

public final class JSONArray$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "JSONArray";
    }

    public JSONArray apply(List list)
    {
        return new JSONArray(list);
    }

    public Option unapply(JSONArray x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.list()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((List)v1);
    }

    private JSONArray$()
    {
    }

    public static final JSONArray$ MODULE$ = this;

    static 
    {
        new JSONArray$();
    }
}
