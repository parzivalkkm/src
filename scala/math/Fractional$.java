// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Fractional.scala

package scala.math;

import scala.Serializable;

// Referenced classes of package scala.math:
//            Fractional

public final class Fractional$
    implements Serializable
{

    private Object readResolve()
    {
        return MODULE$;
    }

    private Fractional$()
    {
    }

    public static final Fractional$ MODULE$ = this;

    static 
    {
        new Fractional$();
    }
}
