// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml.dtd:
//            AttrDecl, DefaultDecl

public final class AttrDecl$ extends AbstractFunction3
    implements Serializable
{

    public final String toString()
    {
        return "AttrDecl";
    }

    public AttrDecl apply(String name, String tpe, DefaultDecl default)
    {
        return new AttrDecl(name, tpe, default);
    }

    public Option unapply(AttrDecl x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.name(), x$0.tpe(), x$0._mthdefault())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2, Object v3)
    {
        return apply((String)v1, (String)v2, (DefaultDecl)v3);
    }

    private AttrDecl$()
    {
    }

    public static final AttrDecl$ MODULE$ = this;

    static 
    {
        new AttrDecl$();
    }

    // Unreferenced inner class scala/xml/dtd/AttrDecl$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            $outer.buildString(sb);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final AttrDecl $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
