// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Integral.scala

package scala.math;

import scala.Serializable;

// Referenced classes of package scala.math:
//            Integral

public final class Integral$
    implements Serializable
{

    private Object readResolve()
    {
        return MODULE$;
    }

    private Integral$()
    {
    }

    public static final Integral$ MODULE$ = this;

    static 
    {
        new Integral$();
    }
}
