// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcInstr.scala

package scala.xml;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml:
//            ProcInstr

public final class ProcInstr$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "ProcInstr";
    }

    public ProcInstr apply(String target, String proctext)
    {
        return new ProcInstr(target, proctext);
    }

    public Option unapply(ProcInstr x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.target(), x$0.proctext())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (String)v2);
    }

    private ProcInstr$()
    {
    }

    public static final ProcInstr$ MODULE$ = this;

    static 
    {
        new ProcInstr$();
    }
}
