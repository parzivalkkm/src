// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteswapHashing.scala

package scala.util.hashing;

import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.hashing:
//            Hashing, ByteswapHashing$, package$

public final class ByteswapHashing
    implements Hashing
{
    public static class Chained
        implements Hashing
    {

        public int hash(Object v)
        {
            return package$.MODULE$.byteswap32(h.hash(v));
        }

        private final Hashing h;

        public Chained(Hashing h)
        {
            this.h = h;
            super();
        }
    }


    public static Hashing chain(Hashing hashing)
    {
        return ByteswapHashing$.MODULE$.chain(hashing);
    }

    public int hash(Object v)
    {
        return package$.MODULE$.byteswap32(ScalaRunTime$.MODULE$.hash(v));
    }

    public ByteswapHashing()
    {
    }
}
