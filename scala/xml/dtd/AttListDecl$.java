// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.xml.dtd:
//            AttListDecl

public final class AttListDecl$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "AttListDecl";
    }

    public AttListDecl apply(String name, List attrs)
    {
        return new AttListDecl(name, attrs);
    }

    public Option unapply(AttListDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.name(), x$0.attrs())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((String)v1, (List)v2);
    }

    private AttListDecl$()
    {
    }

    public static final AttListDecl$ MODULE$ = this;

    static 
    {
        new AttListDecl$();
    }
}
