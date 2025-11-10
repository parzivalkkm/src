// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple9.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple9, None$, Some, 
//            Option

public final class Tuple9$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple9";
    }

    public Tuple9 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9)
    {
        return new Tuple9(_1, _2, _3, _4, _5, _6, _7, _8, _9);
    }

    public Option unapply(Tuple9 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple9(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6(), x$0._7(), x$0._8(), x$0._9())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple9$()
    {
    }

    public static final Tuple9$ MODULE$ = this;

    static 
    {
        new Tuple9$();
    }
}
