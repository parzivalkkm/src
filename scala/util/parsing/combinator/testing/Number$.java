// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            Number

/**
 * @deprecated Class Number$ is deprecated
 */

public final class Number$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Number";
    }

    public Number apply(int n)
    {
        return new Number(n);
    }

    public Option unapply(Number x$0)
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

    private Number$()
    {
    }

    public static final Number$ MODULE$ = this;

    static 
    {
        new Number$();
    }
}
