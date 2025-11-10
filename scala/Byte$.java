// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Byte.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Byte$
    implements AnyValCompanion
{

    public final byte MinValue()
    {
        return -128;
    }

    public final byte MaxValue()
    {
        return 127;
    }

    public Byte box(byte x)
    {
        return Byte.valueOf(x);
    }

    public byte unbox(Object x)
    {
        return ((Byte)x).byteValue();
    }

    public String toString()
    {
        return "object scala.Byte";
    }

    public short byte2short(byte x)
    {
        return x;
    }

    public int byte2int(byte x)
    {
        return x;
    }

    public long byte2long(byte x)
    {
        return (long)x;
    }

    public float byte2float(byte x)
    {
        return (float)x;
    }

    public double byte2double(byte x)
    {
        return (double)x;
    }

    private Byte$()
    {
    }

    public static final Byte$ MODULE$ = this;
    private final byte MinValue;
    private final byte MaxValue;

    static 
    {
        new Byte$();
    }
}
