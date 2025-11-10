// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.text:
//            DocText

public final class DocText$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "DocText";
    }

    public DocText apply(String txt)
    {
        return new DocText(txt);
    }

    public Option unapply(DocText x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.txt()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private DocText$()
    {
    }

    public static final DocText$ MODULE$ = this;

    static 
    {
        new DocText$();
    }
}
