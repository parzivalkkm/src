// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Location.scala

package scala.collection.script;

import scala.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.script:
//            Index

public final class Index$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Index";
    }

    public Index apply(int n)
    {
        return new Index(n);
    }

    public Option unapply(Index x$0)
    {
        return ((Option) (x$0 != null ? new Some(BoxesRunTime.boxToInteger(x$0.n())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    private Index$()
    {
    }

    public static final Index$ MODULE$ = this;

    static 
    {
        new Index$();
    }
}
