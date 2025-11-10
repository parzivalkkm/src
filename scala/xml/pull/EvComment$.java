// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.pull:
//            EvComment

public final class EvComment$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "EvComment";
    }

    public EvComment apply(String text)
    {
        return new EvComment(text);
    }

    public Option unapply(EvComment x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.text()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private EvComment$()
    {
    }

    public static final EvComment$ MODULE$ = this;

    static 
    {
        new EvComment$();
    }
}
