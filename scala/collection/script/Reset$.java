// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.scala

package scala.collection.script;

import scala.Serializable;

// Referenced classes of package scala.collection.script:
//            Reset

public final class Reset$
    implements Serializable
{

    public final String toString()
    {
        return "Reset";
    }

    public Reset apply()
    {
        return new Reset();
    }

    public boolean unapply(Reset x$0)
    {
        return x$0 != null;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Reset$()
    {
    }

    public static final Reset$ MODULE$ = this;

    static 
    {
        new Reset$();
    }
}
