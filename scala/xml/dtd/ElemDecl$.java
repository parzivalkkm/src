// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.dtd:
//            ElemDecl, ContentModel

public final class ElemDecl$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "ElemDecl";
    }

    public ElemDecl apply(String name, ContentModel contentModel)
    {
        return new ElemDecl(name, contentModel);
    }

    public Option unapply(ElemDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.name(), x$0.contentModel())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (ContentModel)v2);
    }

    private ElemDecl$()
    {
    }

    public static final ElemDecl$ MODULE$ = this;

    static 
    {
        new ElemDecl$();
    }
}
