// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.pull:
//            EvElemEnd

public final class EvElemEnd$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "EvElemEnd";
    }

    public EvElemEnd apply(String pre, String label)
    {
        return new EvElemEnd(pre, label);
    }

    public Option unapply(EvElemEnd x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.pre(), x$0.label())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (String)v2);
    }

    private EvElemEnd$()
    {
    }

    public static final EvElemEnd$ MODULE$ = this;

    static 
    {
        new EvElemEnd$();
    }
}
