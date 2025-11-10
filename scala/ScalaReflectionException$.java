// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Serializable, ScalaReflectionException, None$, Some, 
//            Option

public final class ScalaReflectionException$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "ScalaReflectionException";
    }

    public ScalaReflectionException apply(String msg)
    {
        return new ScalaReflectionException(msg);
    }

    public Option unapply(ScalaReflectionException x$0)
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

    private ScalaReflectionException$()
    {
    }

    public static final ScalaReflectionException$ MODULE$ = this;

    static 
    {
        new ScalaReflectionException$();
    }
}
