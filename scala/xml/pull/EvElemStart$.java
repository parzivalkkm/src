// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.runtime.AbstractFunction4;
import scala.xml.MetaData;
import scala.xml.NamespaceBinding;

// Referenced classes of package scala.xml.pull:
//            EvElemStart

public final class EvElemStart$ extends AbstractFunction4
    implements Serializable
{

    public final String toString()
    {
        return "EvElemStart";
    }

    public EvElemStart apply(String pre, String label, MetaData attrs, NamespaceBinding scope)
    {
        return new EvElemStart(pre, label, attrs, scope);
    }

    public Option unapply(EvElemStart x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple4(x$0.pre(), x$0.label(), x$0.attrs(), x$0.scope())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2, Object v3, Object v4)
    {
        return apply((String)v1, (String)v2, (MetaData)v3, (NamespaceBinding)v4);
    }

    private EvElemStart$()
    {
    }

    public static final EvElemStart$ MODULE$ = this;

    static 
    {
        new EvElemStart$();
    }
}
