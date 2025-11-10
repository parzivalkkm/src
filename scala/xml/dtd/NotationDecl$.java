// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.dtd:
//            NotationDecl, ExternalID

public final class NotationDecl$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "NotationDecl";
    }

    public NotationDecl apply(String name, ExternalID extID)
    {
        return new NotationDecl(name, extID);
    }

    public Option unapply(NotationDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.name(), x$0.extID())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (ExternalID)v2);
    }

    private NotationDecl$()
    {
    }

    public static final NotationDecl$ MODULE$ = this;

    static 
    {
        new NotationDecl$();
    }
}
