// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple11.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple11, None$, Some, 
//            Option

public final class Tuple11$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple11";
    }

    public Tuple11 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9, Object _10, Object _11)
    {
        return new Tuple11(_1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11);
    }

    public Option unapply(Tuple11 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple11(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6(), x$0._7(), x$0._8(), x$0._9(), x$0._10(), x$0._11())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple11$()
    {
    }

    public static final Tuple11$ MODULE$ = this;

    static 
    {
        new Tuple11$();
    }
}
