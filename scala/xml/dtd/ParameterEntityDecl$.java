// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.dtd:
//            ParameterEntityDecl, EntityDef

public final class ParameterEntityDecl$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "ParameterEntityDecl";
    }

    public ParameterEntityDecl apply(String name, EntityDef entdef)
    {
        return new ParameterEntityDecl(name, entdef);
    }

    public Option unapply(ParameterEntityDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.name(), x$0.entdef())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (EntityDef)v2);
    }

    private ParameterEntityDecl$()
    {
    }

    public static final ParameterEntityDecl$ MODULE$ = this;

    static 
    {
        new ParameterEntityDecl$();
    }
}
