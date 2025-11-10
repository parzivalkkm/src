// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.scala

package scala.util;

import scala.*;

// Referenced classes of package scala.util:
//            Right

public final class Right$
    implements Serializable
{

    public final String toString()
    {
        return "Right";
    }

    public Right apply(Object b)
    {
        return new Right(b);
    }

    public Option unapply(Right x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.b()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Right$()
    {
    }

    public static final Right$ MODULE$ = this;

    static 
    {
        new Right$();
    }
}
