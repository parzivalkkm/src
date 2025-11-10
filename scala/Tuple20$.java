// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple20.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple20, None$, Some, 
//            Option

public final class Tuple20$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple20";
    }

    public Tuple20 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9, Object _10, Object _11, Object _12, Object _13, Object _14, 
            Object _15, Object _16, Object _17, Object _18, Object _19, Object _20)
    {
        return new Tuple20(_1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20);
    }

    public Option unapply(Tuple20 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple20(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6(), x$0._7(), x$0._8(), x$0._9(), x$0._10(), x$0._11(), x$0._12(), x$0._13(), x$0._14(), x$0._15(), x$0._16(), x$0._17(), x$0._18(), x$0._19(), x$0._20())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple20$()
    {
    }

    public static final Tuple20$ MODULE$ = this;

    static 
    {
        new Tuple20$();
    }
}
