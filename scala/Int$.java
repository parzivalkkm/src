// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Int.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Int$
    implements AnyValCompanion
{

    public final int MinValue()
    {
        return 0x80000000;
    }

    public final int MaxValue()
    {
        return 0x7fffffff;
    }

    public Integer box(int x)
    {
        return Integer.valueOf(x);
    }

    public int unbox(Object x)
    {
        return ((Integer)x).intValue();
    }

    public String toString()
    {
        return "object scala.Int";
    }

    public long int2long(int x)
    {
        return (long)x;
    }

    public float int2float(int x)
    {
        return (float)x;
    }

    public double int2double(int x)
    {
        return (double)x;
    }

    private Int$()
    {
    }

    public static final Int$ MODULE$ = this;
    private final int MinValue;
    private final int MaxValue;

    static 
    {
        new Int$();
    }
}
