// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Double.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Double$
    implements AnyValCompanion
{

    public final double MinPositiveValue()
    {
        return 4.9406564584124654E-324D;
    }

    public final double NaN()
    {
        return (0.0D / 0.0D);
    }

    public final double PositiveInfinity()
    {
        return (1.0D / 0.0D);
    }

    public final double NegativeInfinity()
    {
        return (-1.0D / 0.0D);
    }

    public final double MinValue()
    {
        return MinValue;
    }

    public final double MaxValue()
    {
        return 1.7976931348623157E+308D;
    }

    public Double box(double x)
    {
        return Double.valueOf(x);
    }

    public double unbox(Object x)
    {
        return ((Double)x).doubleValue();
    }

    public String toString()
    {
        return "object scala.Double";
    }

    private Double$()
    {
    }

    public static final Double$ MODULE$ = this;
    private final double MinPositiveValue;
    private final double NaN;
    private final double PositiveInfinity;
    private final double NegativeInfinity;
    private final double MinValue = -1.7976931348623157E+308D;
    private final double MaxValue;

    static 
    {
        new Double$();
    }
}
