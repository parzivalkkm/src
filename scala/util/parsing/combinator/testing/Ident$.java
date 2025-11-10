// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            Ident

/**
 * @deprecated Class Ident$ is deprecated
 */

public final class Ident$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Ident";
    }

    public Ident apply(String s)
    {
        return new Ident(s);
    }

    public Option unapply(Ident x$0)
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

    private Ident$()
    {
    }

    public static final Ident$ MODULE$ = this;

    static 
    {
        new Ident$();
    }
}
