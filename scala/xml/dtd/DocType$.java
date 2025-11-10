// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DocType.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Seq;
import scala.runtime.AbstractFunction3;

// Referenced classes of package scala.xml.dtd:
//            DocType, ExternalID

public final class DocType$ extends AbstractFunction3
    implements Serializable
{

    public final String toString()
    {
        return "DocType";
    }

    public DocType apply(String name, ExternalID extID, Seq intSubset)
    {
        return new DocType(name, extID, intSubset);
    }

    public Option unapply(DocType x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.name(), x$0.extID(), x$0.intSubset())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2, Object v3)
    {
        return apply((String)v1, (ExternalID)v2, (Seq)v3);
    }

    private DocType$()
    {
    }

    public static final DocType$ MODULE$ = this;

    static 
    {
        new DocType$();
    }
}
