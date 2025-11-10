// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Some, None$, Option

public final class Some$
    implements Serializable
{

    public final String toString()
    {
        return "Some";
    }

    public Some apply(Object x)
    {
        return new Some(x);
    }

    public Option unapply(Some x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.x()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Some$()
    {
    }

    public static final Some$ MODULE$ = this;

    static 
    {
        new Some$();
    }
}
