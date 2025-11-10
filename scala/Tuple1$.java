// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple1.scala

package scala;

import scala.runtime.BoxesRunTime;

// Referenced classes of package scala:
//            Serializable, Tuple1, None$, Some, 
//            Option

public final class Tuple1$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple1";
    }

    public Tuple1 apply(Object _1)
    {
        return new Tuple1(_1);
    }

    public Option unapply(Tuple1 x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0._1()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public Tuple1 apply$mDc$sp(double _1)
    {
        return new Tuple1.mcD.sp(_1);
    }

    public Tuple1 apply$mIc$sp(int _1)
    {
        return new Tuple1.mcI.sp(_1);
    }

    public Tuple1 apply$mJc$sp(long _1)
    {
        return new Tuple1.mcJ.sp(_1);
    }

    public Option unapply$mDc$sp(Tuple1 x$0)
    {
        return ((Option) (x$0 != null ? new Some(BoxesRunTime.boxToDouble(x$0._1$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mIc$sp(Tuple1 x$0)
    {
        return ((Option) (x$0 != null ? new Some(BoxesRunTime.boxToInteger(x$0._1$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mJc$sp(Tuple1 x$0)
    {
        return ((Option) (x$0 != null ? new Some(BoxesRunTime.boxToLong(x$0._1$mcJ$sp())) : None$.MODULE$));
    }

    private Tuple1$()
    {
    }

    public static final Tuple1$ MODULE$ = this;

    static 
    {
        new Tuple1$();
    }
}
