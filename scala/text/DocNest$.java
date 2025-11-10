// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.text:
//            DocNest, Document

public final class DocNest$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "DocNest";
    }

    public DocNest apply(int indent, Document doc)
    {
        return new DocNest(indent, doc);
    }

    public Option unapply(DocNest x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(BoxesRunTime.boxToInteger(x$0.indent()), x$0.doc())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply(BoxesRunTime.unboxToInt(v1), (Document)v2);
    }

    private DocNest$()
    {
    }

    public static final DocNest$ MODULE$ = this;

    static 
    {
        new DocNest$();
    }
}
