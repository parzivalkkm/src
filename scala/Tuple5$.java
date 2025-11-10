// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple5.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple5, None$, Some, 
//            Option

public final class Tuple5$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple5";
    }

    public Tuple5 apply(Object _1, Object _2, Object _3, Object _4, Object _5)
    {
        return new Tuple5(_1, _2, _3, _4, _5);
    }

    public Option unapply(Tuple5 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple5(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple5$()
    {
    }

    public static final Tuple5$ MODULE$ = this;

    static 
    {
        new Tuple5$();
    }
}
