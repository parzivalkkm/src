// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            ExtDef, ExternalID

public final class ExtDef$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "ExtDef";
    }

    public ExtDef apply(ExternalID extID)
    {
        return new ExtDef(extID);
    }

    public Option unapply(ExtDef x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.extID()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((ExternalID)v1);
    }

    private ExtDef$()
    {
    }

    public static final ExtDef$ MODULE$ = this;

    static 
    {
        new ExtDef$();
    }
}
