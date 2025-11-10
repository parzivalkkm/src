// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalID.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            SystemID

public final class SystemID$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "SystemID";
    }

    public SystemID apply(String systemId)
    {
        return new SystemID(systemId);
    }

    public Option unapply(SystemID x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.systemId()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private SystemID$()
    {
    }

    public static final SystemID$ MODULE$ = this;

    static 
    {
        new SystemID$();
    }
}
