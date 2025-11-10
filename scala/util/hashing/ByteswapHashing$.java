// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteswapHashing.scala

package scala.util.hashing;

import scala.Serializable;

// Referenced classes of package scala.util.hashing:
//            ByteswapHashing, Hashing

public final class ByteswapHashing$
    implements Serializable
{

    public Hashing chain(Hashing h)
    {
        return new ByteswapHashing.Chained(h);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ByteswapHashing$()
    {
    }

    public static final ByteswapHashing$ MODULE$ = this;

    static 
    {
        new ByteswapHashing$();
    }
}
