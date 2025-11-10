// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Long.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Long$
    implements AnyValCompanion
{

    public final long MinValue()
    {
        return 0x8000000000000000L;
    }

    public final long MaxValue()
    {
        return 0x7fffffffffffffffL;
    }

    public Long box(long x)
    {
        return Long.valueOf(x);
    }

    public long unbox(Object x)
    {
        return ((Long)x).longValue();
    }

    public String toString()
    {
        return "object scala.Long";
    }

    public float long2float(long x)
    {
        return (float)x;
    }

    public double long2double(long x)
    {
        return (double)x;
    }

    private Long$()
    {
    }

    public static final Long$ MODULE$ = this;
    private final long MinValue;
    private final long MaxValue;

    static 
    {
        new Long$();
    }
}
