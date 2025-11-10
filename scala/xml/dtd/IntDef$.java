// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            IntDef

public final class IntDef$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "IntDef";
    }

    public IntDef apply(String value)
    {
        return new IntDef(value);
    }

    public Option unapply(IntDef x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.value()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private IntDef$()
    {
    }

    public static final IntDef$ MODULE$ = this;

    static 
    {
        new IntDef$();
    }
}
