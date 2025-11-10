// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Float.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Float$
    implements AnyValCompanion
{

    public final float MinPositiveValue()
    {
        return 1.401298E-045F;
    }

    public final float NaN()
    {
        return (0.0F / 0.0F);
    }

    public final float PositiveInfinity()
    {
        return (1.0F / 0.0F);
    }

    public final float NegativeInfinity()
    {
        return (-1.0F / 0.0F);
    }

    public final float MinValue()
    {
        return MinValue;
    }

    public final float MaxValue()
    {
        return 3.402823E+038F;
    }

    public Float box(float x)
    {
        return Float.valueOf(x);
    }

    public float unbox(Object x)
    {
        return ((Float)x).floatValue();
    }

    public String toString()
    {
        return "object scala.Float";
    }

    public double float2double(float x)
    {
        return (double)x;
    }

    private Float$()
    {
    }

    public static final Float$ MODULE$ = this;
    private final float MinPositiveValue;
    private final float NaN;
    private final float PositiveInfinity;
    private final float NegativeInfinity;
    private final float MinValue = -3.402823E+038F;
    private final float MaxValue;

    static 
    {
        new Float$();
    }
}
