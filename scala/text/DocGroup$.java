// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.text:
//            DocGroup, Document

public final class DocGroup$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "DocGroup";
    }

    public DocGroup apply(Document doc)
    {
        return new DocGroup(doc);
    }

    public Option unapply(DocGroup x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.doc()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((Document)v1);
    }

    private DocGroup$()
    {
    }

    public static final DocGroup$ MODULE$ = this;

    static 
    {
        new DocGroup$();
    }
}
