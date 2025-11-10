// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MalformedAttributeException.scala

package scala.xml;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml:
//            MalformedAttributeException

public final class MalformedAttributeException$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "MalformedAttributeException";
    }

    public MalformedAttributeException apply(String msg)
    {
        return new MalformedAttributeException(msg);
    }

    public Option unapply(MalformedAttributeException x$0)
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

    private MalformedAttributeException$()
    {
    }

    public static final MalformedAttributeException$ MODULE$ = this;

    static 
    {
        new MalformedAttributeException$();
    }
}
