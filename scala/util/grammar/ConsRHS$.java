// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HedgeRHS.scala

package scala.util.grammar;

import scala.*;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.grammar:
//            ConsRHS

/**
 * @deprecated Class ConsRHS$ is deprecated
 */

public final class ConsRHS$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "ConsRHS";
    }

    public ConsRHS apply(int tnt, int hnt)
    {
        return new ConsRHS(tnt, hnt);
    }

    public Option unapply(ConsRHS x$0)
    {
        return ((Option) (x$0 != null ? new Some(new scala.Tuple2.mcII.sp(x$0.tnt(), x$0.hnt())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2));
    }

    private ConsRHS$()
    {
    }

    public static final ConsRHS$ MODULE$ = this;

    static 
    {
        new ConsRHS$();
    }
}
