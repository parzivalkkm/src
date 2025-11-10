// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple6.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple6, None$, Some, 
//            Option

public final class Tuple6$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple6";
    }

    public Tuple6 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6)
    {
        return new Tuple6(_1, _2, _3, _4, _5, _6);
    }

    public Option unapply(Tuple6 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple6(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple6$()
    {
    }

    public static final Tuple6$ MODULE$ = this;

    static 
    {
        new Tuple6$();
    }
}
