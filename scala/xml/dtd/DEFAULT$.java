// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml.dtd:
//            DEFAULT

public final class DEFAULT$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "DEFAULT";
    }

    public DEFAULT apply(boolean fixed, String attValue)
    {
        return new DEFAULT(fixed, attValue);
    }

    public Option unapply(DEFAULT x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(BoxesRunTime.boxToBoolean(x$0.fixed()), x$0.attValue())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply(BoxesRunTime.unboxToBoolean(v1), (String)v2);
    }

    private DEFAULT$()
    {
    }

    public static final DEFAULT$ MODULE$ = this;

    static 
    {
        new DEFAULT$();
    }

    // Unreferenced inner class scala/xml/dtd/DEFAULT$$anonfun$toString$2

/* anonymous class */
    public class anonfun.toString._cls2 extends AbstractFunction1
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
        private final DEFAULT $outer;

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
