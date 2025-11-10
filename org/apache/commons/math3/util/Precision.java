// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Precision.java

package org.apache.commons.math3.util;

import java.math.BigDecimal;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            FastMath

public class Precision
{

    private Precision()
    {
    }

    public static int compareTo(double x, double y, double eps)
    {
        if(equals(x, y, eps))
            return 0;
        return x >= y ? 1 : -1;
    }

    public static int compareTo(double x, double y, int maxUlps)
    {
        if(equals(x, y, maxUlps))
            return 0;
        return x >= y ? 1 : -1;
    }

    public static boolean equals(float x, float y)
    {
        return equals(x, y, 1);
    }

    public static boolean equalsIncludingNaN(float x, float y)
    {
        return x == x && y == y ? equals(x, y, 1) : !((x != x) ^ (y != y));
    }

    public static boolean equals(float x, float y, float eps)
    {
        return equals(x, y, 1) || FastMath.abs(y - x) <= eps;
    }

    public static boolean equalsIncludingNaN(float x, float y, float eps)
    {
        return equalsIncludingNaN(x, y) || FastMath.abs(y - x) <= eps;
    }

    public static boolean equals(float x, float y, int maxUlps)
    {
        int xInt = Float.floatToRawIntBits(x);
        int yInt = Float.floatToRawIntBits(y);
        boolean isEqual;
        if(((xInt ^ yInt) & 0x80000000) == 0)
        {
            isEqual = FastMath.abs(xInt - yInt) <= maxUlps;
        } else
        {
            int deltaPlus;
            int deltaMinus;
            if(xInt < yInt)
            {
                deltaPlus = yInt - POSITIVE_ZERO_FLOAT_BITS;
                deltaMinus = xInt - NEGATIVE_ZERO_FLOAT_BITS;
            } else
            {
                deltaPlus = xInt - POSITIVE_ZERO_FLOAT_BITS;
                deltaMinus = yInt - NEGATIVE_ZERO_FLOAT_BITS;
            }
            if(deltaPlus > maxUlps)
                isEqual = false;
            else
                isEqual = deltaMinus <= maxUlps - deltaPlus;
        }
        return isEqual && !Float.isNaN(x) && !Float.isNaN(y);
    }

    public static boolean equalsIncludingNaN(float x, float y, int maxUlps)
    {
        return x == x && y == y ? equals(x, y, maxUlps) : !((x != x) ^ (y != y));
    }

    public static boolean equals(double x, double y)
    {
        return equals(x, y, 1);
    }

    public static boolean equalsIncludingNaN(double x, double y)
    {
        return x == x && y == y ? equals(x, y, 1) : !((x != x) ^ (y != y));
    }

    public static boolean equals(double x, double y, double eps)
    {
        return equals(x, y, 1) || FastMath.abs(y - x) <= eps;
    }

    public static boolean equalsWithRelativeTolerance(double x, double y, double eps)
    {
        if(equals(x, y, 1))
        {
            return true;
        } else
        {
            double absoluteMax = FastMath.max(FastMath.abs(x), FastMath.abs(y));
            double relativeDifference = FastMath.abs((x - y) / absoluteMax);
            return relativeDifference <= eps;
        }
    }

    public static boolean equalsIncludingNaN(double x, double y, double eps)
    {
        return equalsIncludingNaN(x, y) || FastMath.abs(y - x) <= eps;
    }

    public static boolean equals(double x, double y, int maxUlps)
    {
        long xInt = Double.doubleToRawLongBits(x);
        long yInt = Double.doubleToRawLongBits(y);
        boolean isEqual;
        if(((xInt ^ yInt) & 0x8000000000000000L) == 0L)
        {
            isEqual = FastMath.abs(xInt - yInt) <= (long)maxUlps;
        } else
        {
            long deltaPlus;
            long deltaMinus;
            if(xInt < yInt)
            {
                deltaPlus = yInt - POSITIVE_ZERO_DOUBLE_BITS;
                deltaMinus = xInt - NEGATIVE_ZERO_DOUBLE_BITS;
            } else
            {
                deltaPlus = xInt - POSITIVE_ZERO_DOUBLE_BITS;
                deltaMinus = yInt - NEGATIVE_ZERO_DOUBLE_BITS;
            }
            if(deltaPlus > (long)maxUlps)
                isEqual = false;
            else
                isEqual = deltaMinus <= (long)maxUlps - deltaPlus;
        }
        return isEqual && !Double.isNaN(x) && !Double.isNaN(y);
    }

    public static boolean equalsIncludingNaN(double x, double y, int maxUlps)
    {
        return x == x && y == y ? equals(x, y, maxUlps) : !((x != x) ^ (y != y));
    }

    public static double round(double x, int scale)
    {
        return round(x, scale, 4);
    }

    public static double round(double x, int scale, int roundingMethod)
    {
        try
        {
            double rounded = (new BigDecimal(Double.toString(x))).setScale(scale, roundingMethod).doubleValue();
            return rounded != 0.0D ? rounded : 0.0D * x;
        }
        catch(NumberFormatException ex) { }
        if(Double.isInfinite(x))
            return x;
        else
            return (0.0D / 0.0D);
    }

    public static float round(float x, int scale)
    {
        return round(x, scale, 4);
    }

    public static float round(float x, int scale, int roundingMethod)
        throws MathArithmeticException, MathIllegalArgumentException
    {
        float sign = FastMath.copySign(1.0F, x);
        float factor = (float)FastMath.pow(10D, scale) * sign;
        return (float)roundUnscaled(x * factor, sign, roundingMethod) / factor;
    }

    private static double roundUnscaled(double unscaled, double sign, int roundingMethod)
        throws MathArithmeticException, MathIllegalArgumentException
    {
        switch(roundingMethod)
        {
        case 2: // '\002'
        {
            if(sign == -1D)
                unscaled = FastMath.floor(FastMath.nextAfter(unscaled, (-1.0D / 0.0D)));
            else
                unscaled = FastMath.ceil(FastMath.nextAfter(unscaled, (1.0D / 0.0D)));
            break;
        }

        case 1: // '\001'
        {
            unscaled = FastMath.floor(FastMath.nextAfter(unscaled, (-1.0D / 0.0D)));
            break;
        }

        case 3: // '\003'
        {
            if(sign == -1D)
                unscaled = FastMath.ceil(FastMath.nextAfter(unscaled, (1.0D / 0.0D)));
            else
                unscaled = FastMath.floor(FastMath.nextAfter(unscaled, (-1.0D / 0.0D)));
            break;
        }

        case 5: // '\005'
        {
            unscaled = FastMath.nextAfter(unscaled, (-1.0D / 0.0D));
            double fraction = unscaled - FastMath.floor(unscaled);
            if(fraction > 0.5D)
                unscaled = FastMath.ceil(unscaled);
            else
                unscaled = FastMath.floor(unscaled);
            break;
        }

        case 6: // '\006'
        {
            double fraction = unscaled - FastMath.floor(unscaled);
            if(fraction > 0.5D)
            {
                unscaled = FastMath.ceil(unscaled);
                break;
            }
            if(fraction < 0.5D)
            {
                unscaled = FastMath.floor(unscaled);
                break;
            }
            if(FastMath.floor(unscaled) / 2D == FastMath.floor(FastMath.floor(unscaled) / 2D))
                unscaled = FastMath.floor(unscaled);
            else
                unscaled = FastMath.ceil(unscaled);
            break;
        }

        case 4: // '\004'
        {
            unscaled = FastMath.nextAfter(unscaled, (1.0D / 0.0D));
            double fraction = unscaled - FastMath.floor(unscaled);
            if(fraction >= 0.5D)
                unscaled = FastMath.ceil(unscaled);
            else
                unscaled = FastMath.floor(unscaled);
            break;
        }

        case 7: // '\007'
        {
            if(unscaled != FastMath.floor(unscaled))
                throw new MathArithmeticException();
            break;
        }

        case 0: // '\0'
        {
            if(unscaled != FastMath.floor(unscaled))
                unscaled = FastMath.ceil(FastMath.nextAfter(unscaled, (1.0D / 0.0D)));
            break;
        }

        default:
        {
            throw new MathIllegalArgumentException(LocalizedFormats.INVALID_ROUNDING_METHOD, new Object[] {
                Integer.valueOf(roundingMethod), "ROUND_CEILING", Integer.valueOf(2), "ROUND_DOWN", Integer.valueOf(1), "ROUND_FLOOR", Integer.valueOf(3), "ROUND_HALF_DOWN", Integer.valueOf(5), "ROUND_HALF_EVEN", 
                Integer.valueOf(6), "ROUND_HALF_UP", Integer.valueOf(4), "ROUND_UNNECESSARY", Integer.valueOf(7), "ROUND_UP", Integer.valueOf(0)
            });
        }
        }
        return unscaled;
    }

    public static double representableDelta(double x, double originalDelta)
    {
        return (x + originalDelta) - x;
    }

    public static final double EPSILON = Double.longBitsToDouble(0x3ca0000000000000L);
    public static final double SAFE_MIN = Double.longBitsToDouble(0x10000000000000L);
    private static final long EXPONENT_OFFSET = 1023L;
    private static final long SGN_MASK = 0x8000000000000000L;
    private static final int SGN_MASK_FLOAT = 0x80000000;
    private static final double POSITIVE_ZERO = 0D;
    private static final long POSITIVE_ZERO_DOUBLE_BITS = Double.doubleToRawLongBits(0.0D);
    private static final long NEGATIVE_ZERO_DOUBLE_BITS = Double.doubleToRawLongBits(-0D);
    private static final int POSITIVE_ZERO_FLOAT_BITS = Float.floatToRawIntBits(0.0F);
    private static final int NEGATIVE_ZERO_FLOAT_BITS = Float.floatToRawIntBits(-0F);

}
