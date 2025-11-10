// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple7.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple7, None$, Some, 
//            Option

public final class Tuple7$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple7";
    }

    public Tuple7 apply(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7)
    {
        return new Tuple7(_1, _2, _3, _4, _5, _6, _7);
    }

    public Option unapply(Tuple7 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple7(x$0._1(), x$0._2(), x$0._3(), x$0._4(), x$0._5(), x$0._6(), x$0._7())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple7$()
    {
    }

    public static final Tuple7$ MODULE$ = this;

    static 
    {
        new Tuple7$();
    }
}
