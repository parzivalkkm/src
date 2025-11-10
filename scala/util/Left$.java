// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.scala

package scala.util;

import scala.*;

// Referenced classes of package scala.util:
//            Left

public final class Left$
    implements Serializable
{

    public final String toString()
    {
        return "Left";
    }

    public Left apply(Object a)
    {
        return new Left(a);
    }

    public Option unapply(Left x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.a()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Left$()
    {
    }

    public static final Left$ MODULE$ = this;

    static 
    {
        new Left$();
    }
}
