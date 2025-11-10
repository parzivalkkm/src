// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.pull:
//            EvProcInstr

public final class EvProcInstr$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "EvProcInstr";
    }

    public EvProcInstr apply(String target, String text)
    {
        return new EvProcInstr(target, text);
    }

    public Option unapply(EvProcInstr x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.target(), x$0.text())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (String)v2);
    }

    private EvProcInstr$()
    {
    }

    public static final EvProcInstr$ MODULE$ = this;

    static 
    {
        new EvProcInstr$();
    }
}
