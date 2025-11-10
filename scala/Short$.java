// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Short.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Short$
    implements AnyValCompanion
{

    public final short MinValue()
    {
        return -32768;
    }

    public final short MaxValue()
    {
        return 32767;
    }

    public Short box(short x)
    {
        return Short.valueOf(x);
    }

    public short unbox(Object x)
    {
        return ((Short)x).shortValue();
    }

    public String toString()
    {
        return "object scala.Short";
    }

    public int short2int(short x)
    {
        return x;
    }

    public long short2long(short x)
    {
        return (long)x;
    }

    public float short2float(short x)
    {
        return (float)x;
    }

    public double short2double(short x)
    {
        return (double)x;
    }

    private Short$()
    {
    }

    public static final Short$ MODULE$ = this;
    private final short MinValue;
    private final short MaxValue;

    static 
    {
        new Short$();
    }
}
