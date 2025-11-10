// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalID.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.dtd:
//            PublicID

public final class PublicID$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "PublicID";
    }

    public PublicID apply(String publicId, String systemId)
    {
        return new PublicID(publicId, systemId);
    }

    public Option unapply(PublicID x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.publicId(), x$0.systemId())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (String)v2);
    }

    private PublicID$()
    {
    }

    public static final PublicID$ MODULE$ = this;

    static 
    {
        new PublicID$();
    }
}
