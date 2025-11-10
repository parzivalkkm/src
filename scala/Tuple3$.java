// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple3.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple3, None$, Some, 
//            Option

public final class Tuple3$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple3";
    }

    public Tuple3 apply(Object _1, Object _2, Object _3)
    {
        return new Tuple3(_1, _2, _3);
    }

    public Option unapply(Tuple3 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0._1(), x$0._2(), x$0._3())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Tuple3$()
    {
    }

    public static final Tuple3$ MODULE$ = this;

    static 
    {
        new Tuple3$();
    }
}
