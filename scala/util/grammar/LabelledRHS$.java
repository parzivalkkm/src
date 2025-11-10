// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeRHS.scala

package scala.util.grammar;

import scala.*;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.grammar:
//            LabelledRHS

/**
 * @deprecated Class LabelledRHS$ is deprecated
 */

public final class LabelledRHS$
    implements Serializable
{

    public final String toString()
    {
        return "LabelledRHS";
    }

    public LabelledRHS apply(Object label, int hnt)
    {
        return new LabelledRHS(label, hnt);
    }

    public Option unapply(LabelledRHS x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.label(), BoxesRunTime.boxToInteger(x$0.hnt()))) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private LabelledRHS$()
    {
    }

    public static final LabelledRHS$ MODULE$ = this;

    static 
    {
        new LabelledRHS$();
    }
}
