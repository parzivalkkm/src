// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple13.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple13, None$, Some, 
//            Option

public final class Tuple13$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple13";
    }

    public Tuple13 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9, Object _10, Object _11, Object _12, Object _13)
    {
        return new Tuple13(_1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13);
    }

    public Option unapply(Tuple13 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple13(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6(), x$0._7(), x$0._8(), x$0._9(), x$0._10(), x$0._11(), x$0._12(), x$0._13())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple13$()
    {
    }

    public static final Tuple13$ MODULE$ = this;

    static 
    {
        new Tuple13$();
    }
}
