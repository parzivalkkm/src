// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceBinding.scala

package scala.xml;

import scala.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            NamespaceBinding, TopScope$

public final class NamespaceBinding$ extends AbstractFunction3
    implements Serializable
{

    public final String toString()
    {
        return "NamespaceBinding";
    }

    public NamespaceBinding apply(String prefix, String uri, NamespaceBinding parent)
    {
        return new NamespaceBinding(prefix, uri, parent);
    }

    public Option unapply(NamespaceBinding x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.prefix(), x$0.uri(), x$0.parent())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2, Object v3)
    {
        return apply((String)v1, (String)v2, (NamespaceBinding)v3);
    }

    private NamespaceBinding$()
    {
    }

    public static final NamespaceBinding$ MODULE$ = this;

    static 
    {
        new NamespaceBinding$();
    }

    // Unreferenced inner class scala/xml/NamespaceBinding$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder x$1)
        {
            $outer.buildString(x$1, TopScope$.MODULE$);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final NamespaceBinding $outer;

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


    // Unreferenced inner class scala/xml/NamespaceBinding$$anonfun$buildString$1

/* anonymous class */
    public class anonfun.buildString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder x$2)
        {
            $outer.buildString(x$2, stop$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final NamespaceBinding $outer;
        private final NamespaceBinding stop$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.stop$1 = stop$1;
                    super();
                    return;
                }
            }
    }

}
