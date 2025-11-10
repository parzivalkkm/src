// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.util.hashing;


public final class package$
{

    public int byteswap32(int v)
    {
        int hc = v * 0x9e3775cd;
        return Integer.reverseBytes(hc) * 0x9e3775cd;
    }

    public long byteswap64(long v)
    {
        long hc = v * 0x9e3775cd9e3775cdL;
        return Long.reverseBytes(hc) * 0x9e3775cd9e3775cdL;
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}
