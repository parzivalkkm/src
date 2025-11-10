// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationException.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            ValidationException

public final class ValidationException$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "ValidationException";
    }

    public ValidationException apply(String e)
    {
        return new ValidationException(e);
    }

    public Option unapply(ValidationException x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.e()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private ValidationException$()
    {
    }

    public static final ValidationException$ MODULE$ = this;

    static 
    {
        new ValidationException$();
    }
}
