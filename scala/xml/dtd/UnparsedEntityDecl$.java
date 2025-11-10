// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction3;

// Referenced classes of package scala.xml.dtd:
//            UnparsedEntityDecl, ExternalID

public final class UnparsedEntityDecl$ extends AbstractFunction3
    implements Serializable
{

    public final String toString()
    {
        return "UnparsedEntityDecl";
    }

    public UnparsedEntityDecl apply(String name, ExternalID extID, String notation)
    {
        return new UnparsedEntityDecl(name, extID, notation);
    }

    public Option unapply(UnparsedEntityDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.name(), x$0.extID(), x$0.notation())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2, Object v3)
    {
        return apply((String)v1, (ExternalID)v2, (String)v3);
    }

    private UnparsedEntityDecl$()
    {
    }

    public static final UnparsedEntityDecl$ MODULE$ = this;

    static 
    {
        new UnparsedEntityDecl$();
    }
}
