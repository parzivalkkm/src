// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Numeric.scala

package scala.math;

import scala.Serializable;

// Referenced classes of package scala.math:
//            Numeric

public final class Numeric$
    implements Serializable
{

    private Object readResolve()
    {
        return MODULE$;
    }

    private Numeric$()
    {
    }

    public static final Numeric$ MODULE$ = this;

    static 
    {
        new Numeric$();
    }
}
