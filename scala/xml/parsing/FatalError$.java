// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FatalError.scala

package scala.xml.parsing;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.parsing:
//            FatalError

public final class FatalError$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "FatalError";
    }

    public FatalError apply(String msg)
    {
        return new FatalError(msg);
    }

    public Option unapply(FatalError x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.msg()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private FatalError$()
    {
    }

    public static final FatalError$ MODULE$ = this;

    static 
    {
        new FatalError$();
    }
}
