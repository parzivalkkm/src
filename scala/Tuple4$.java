// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple4.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple4, None$, Some, 
//            Option

public final class Tuple4$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple4";
    }

    public Tuple4 apply(Object _1, Object _2, Object _3, Object _4)
    {
        return new Tuple4(_1, _2, _3, _4);
    }

    public Option unapply(Tuple4 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple4(x$0._1(), x$0._2(), x$0._3(), x$0._4())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple4$()
    {
    }

    public static final Tuple4$ MODULE$ = this;

    static 
    {
        new Tuple4$();
    }
}
