// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            PEReference

public final class PEReference$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "PEReference";
    }

    public PEReference apply(String ent)
    {
        return new PEReference(ent);
    }

    public Option unapply(PEReference x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.ent()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private PEReference$()
    {
    }

    public static final PEReference$ MODULE$ = this;

    static 
    {
        new PEReference$();
    }
}
