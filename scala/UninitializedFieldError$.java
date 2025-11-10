// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UninitializedFieldError.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Serializable, UninitializedFieldError, None$, Some, 
//            Option

public final class UninitializedFieldError$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "UninitializedFieldError";
    }

    public UninitializedFieldError apply(String msg)
    {
        return new UninitializedFieldError(msg);
    }

    public Option unapply(UninitializedFieldError x$0)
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

    private UninitializedFieldError$()
    {
    }

    public static final UninitializedFieldError$ MODULE$ = this;

    static 
    {
        new UninitializedFieldError$();
    }
}
