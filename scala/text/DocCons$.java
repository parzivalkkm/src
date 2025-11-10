// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.text:
//            DocCons, Document

public final class DocCons$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "DocCons";
    }

    public DocCons apply(Document hd, Document tl)
    {
        return new DocCons(hd, tl);
    }

    public Option unapply(DocCons x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.hd(), x$0.tl())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((Document)v1, (Document)v2);
    }

    private DocCons$()
    {
    }

    public static final DocCons$ MODULE$ = this;

    static 
    {
        new DocCons$();
    }
}
