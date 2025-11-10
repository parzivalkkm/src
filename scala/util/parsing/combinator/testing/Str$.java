// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            Str

/**
 * @deprecated Class Str$ is deprecated
 */

public final class Str$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Str";
    }

    public Str apply(String s)
    {
        return new Str(s);
    }

    public Option unapply(Str x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.s()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private Str$()
    {
    }

    public static final Str$ MODULE$ = this;

    static 
    {
        new Str$();
    }
}
