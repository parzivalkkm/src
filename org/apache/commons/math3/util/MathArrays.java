// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathArrays.java

package org.apache.commons.math3.util;

import java.lang.reflect.Array;
import java.util.*;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.distribution.UniformIntegerDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;

// Referenced classes of package org.apache.commons.math3.util:
//            Pair, FastMath, MathUtils, Precision

public class MathArrays
{
    public static final class Position extends Enum
    {

        public static Position[] values()
        {
            return (Position[])$VALUES.clone();
        }

        public static Position valueOf(String name)
        {
            return (Position)Enum.valueOf(org/apache/commons/math3/util/MathArrays$Position, name);
        }

        public static final Position HEAD;
        public static final Position TAIL;
        private static final Position $VALUES[];

        static 
        {
            HEAD = new Position("HEAD", 0);
            TAIL = new Position("TAIL", 1);
            $VALUES = (new Position[] {
                HEAD, TAIL
            });
        }

        private Position(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class OrderDirection extends Enum
    {

        public static OrderDirection[] values()
        {
            return (OrderDirection[])$VALUES.clone();
        }

        public static OrderDirection valueOf(String name)
        {
            return (OrderDirection)Enum.valueOf(org/apache/commons/math3/util/MathArrays$OrderDirection, name);
        }

        public static final OrderDirection INCREASING;
        public static final OrderDirection DECREASING;
        private static final OrderDirection $VALUES[];

        static 
        {
            INCREASING = new OrderDirection("INCREASING", 0);
            DECREASING = new OrderDirection("DECREASING", 1);
            $VALUES = (new OrderDirection[] {
                INCREASING, DECREASING
            });
        }

        private OrderDirection(String s, int i)
        {
            super(s, i);
        }
    }

    public static interface Function
    {

        public abstract double evaluate(double ad[]);

        public abstract double evaluate(double ad[], int i, int j);
    }


    private MathArrays()
    {
    }

    public static double[] scale(double val, double arr[])
    {
        double newArr[] = new double[arr.length];
        for(int i = 0; i < arr.length; i++)
            newArr[i] = arr[i] * val;

        return newArr;
    }

    public static void scaleInPlace(double val, double arr[])
    {
        for(int i = 0; i < arr.length; i++)
            arr[i] *= val;

    }

    public static double[] ebeAdd(double a[], double b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double result[] = (double[])a.clone();
        for(int i = 0; i < a.length; i++)
            result[i] += b[i];

        return result;
    }

    public static double[] ebeSubtract(double a[], double b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double result[] = (double[])a.clone();
        for(int i = 0; i < a.length; i++)
            result[i] -= b[i];

        return result;
    }

    public static double[] ebeMultiply(double a[], double b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double result[] = (double[])a.clone();
        for(int i = 0; i < a.length; i++)
            result[i] *= b[i];

        return result;
    }

    public static double[] ebeDivide(double a[], double b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double result[] = (double[])a.clone();
        for(int i = 0; i < a.length; i++)
            result[i] /= b[i];

        return result;
    }

    public static double distance1(double p1[], double p2[])
    {
        double sum = 0.0D;
        for(int i = 0; i < p1.length; i++)
            sum += FastMath.abs(p1[i] - p2[i]);

        return sum;
    }

    public static int distance1(int p1[], int p2[])
    {
        int sum = 0;
        for(int i = 0; i < p1.length; i++)
            sum += FastMath.abs(p1[i] - p2[i]);

        return sum;
    }

    public static double distance(double p1[], double p2[])
    {
        double sum = 0.0D;
        for(int i = 0; i < p1.length; i++)
        {
            double dp = p1[i] - p2[i];
            sum += dp * dp;
        }

        return FastMath.sqrt(sum);
    }

    public static double distance(int p1[], int p2[])
    {
        double sum = 0.0D;
        for(int i = 0; i < p1.length; i++)
        {
            double dp = p1[i] - p2[i];
            sum += dp * dp;
        }

        return FastMath.sqrt(sum);
    }

    public static double distanceInf(double p1[], double p2[])
    {
        double max = 0.0D;
        for(int i = 0; i < p1.length; i++)
            max = FastMath.max(max, FastMath.abs(p1[i] - p2[i]));

        return max;
    }

    public static int distanceInf(int p1[], int p2[])
    {
        int max = 0;
        for(int i = 0; i < p1.length; i++)
            max = FastMath.max(max, FastMath.abs(p1[i] - p2[i]));

        return max;
    }

    public static boolean isMonotonic(Comparable val[], OrderDirection dir, boolean strict)
    {
        Comparable previous = val[0];
        int max = val.length;
        for(int i = 1; i < max; i++)
        {
            static class _cls3
            {

                static final int $SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection[];
                static final int $SwitchMap$org$apache$commons$math3$util$MathArrays$Position[];

                static 
                {
                    $SwitchMap$org$apache$commons$math3$util$MathArrays$Position = new int[Position.values().length];
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$util$MathArrays$Position[Position.TAIL.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$util$MathArrays$Position[Position.HEAD.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection = new int[OrderDirection.values().length];
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection[OrderDirection.INCREASING.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection[OrderDirection.DECREASING.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls3..SwitchMap.org.apache.commons.math3.util.MathArrays.OrderDirection[dir.ordinal()])
            {
            case 1: // '\001'
            {
                int comp = previous.compareTo(val[i]);
                if(strict)
                {
                    if(comp >= 0)
                        return false;
                } else
                if(comp > 0)
                    return false;
                break;
            }

            case 2: // '\002'
            {
                int comp = val[i].compareTo(previous);
                if(strict)
                {
                    if(comp >= 0)
                        return false;
                    break;
                }
                if(comp > 0)
                    return false;
                break;
            }

            default:
            {
                throw new MathInternalError();
            }
            }
            previous = val[i];
        }

        return true;
    }

    public static boolean isMonotonic(double val[], OrderDirection dir, boolean strict)
    {
        return checkOrder(val, dir, strict, false);
    }

    public static boolean checkOrder(double val[], OrderDirection dir, boolean strict, boolean abort)
        throws NonMonotonicSequenceException
    {
        double previous = val[0];
        int max = val.length;
        int index;
label0:
        for(index = 1; index < max; index++)
        {
            switch(_cls3..SwitchMap.org.apache.commons.math3.util.MathArrays.OrderDirection[dir.ordinal()])
            {
            case 1: // '\001'
                if(strict ? val[index] <= previous : val[index] < previous)
                    break label0;
                else
                    break;

            case 2: // '\002'
                if(strict ? val[index] >= previous : val[index] > previous)
                    break label0;
                else
                    break;

            default:
                throw new MathInternalError();
            }
            previous = val[index];
        }

        if(index == max)
            return true;
        if(abort)
            throw new NonMonotonicSequenceException(Double.valueOf(val[index]), Double.valueOf(previous), index, dir, strict);
        else
            return false;
    }

    public static void checkOrder(double val[], OrderDirection dir, boolean strict)
        throws NonMonotonicSequenceException
    {
        checkOrder(val, dir, strict, true);
    }

    public static void checkOrder(double val[])
        throws NonMonotonicSequenceException
    {
        checkOrder(val, OrderDirection.INCREASING, true);
    }

    public static void checkRectangular(long in[][])
        throws NullArgumentException, DimensionMismatchException
    {
        MathUtils.checkNotNull(in);
        for(int i = 1; i < in.length; i++)
            if(in[i].length != in[0].length)
                throw new DimensionMismatchException(LocalizedFormats.DIFFERENT_ROWS_LENGTHS, in[i].length, in[0].length);

    }

    public static void checkPositive(double in[])
        throws NotStrictlyPositiveException
    {
        for(int i = 0; i < in.length; i++)
            if(in[i] <= 0.0D)
                throw new NotStrictlyPositiveException(Double.valueOf(in[i]));

    }

    public static void checkNotNaN(double in[])
        throws NotANumberException
    {
        for(int i = 0; i < in.length; i++)
            if(Double.isNaN(in[i]))
                throw new NotANumberException();

    }

    public static void checkNonNegative(long in[])
        throws NotPositiveException
    {
        for(int i = 0; i < in.length; i++)
            if(in[i] < 0L)
                throw new NotPositiveException(Long.valueOf(in[i]));

    }

    public static void checkNonNegative(long in[][])
        throws NotPositiveException
    {
        for(int i = 0; i < in.length; i++)
        {
            for(int j = 0; j < in[i].length; j++)
                if(in[i][j] < 0L)
                    throw new NotPositiveException(Long.valueOf(in[i][j]));

        }

    }

    public static double safeNorm(double v[])
    {
        double rdwarf = 3.8339999999999998E-020D;
        double rgiant = 1.304E+019D;
        double s1 = 0.0D;
        double s2 = 0.0D;
        double s3 = 0.0D;
        double x1max = 0.0D;
        double x3max = 0.0D;
        double floatn = v.length;
        double agiant = rgiant / floatn;
        for(int i = 0; i < v.length; i++)
        {
            double xabs = FastMath.abs(v[i]);
            if(xabs < rdwarf || xabs > agiant)
            {
                if(xabs > rdwarf)
                {
                    if(xabs > x1max)
                    {
                        double r = x1max / xabs;
                        s1 = 1.0D + s1 * r * r;
                        x1max = xabs;
                    } else
                    {
                        double r = xabs / x1max;
                        s1 += r * r;
                    }
                    continue;
                }
                if(xabs > x3max)
                {
                    double r = x3max / xabs;
                    s3 = 1.0D + s3 * r * r;
                    x3max = xabs;
                    continue;
                }
                if(xabs != 0.0D)
                {
                    double r = xabs / x3max;
                    s3 += r * r;
                }
            } else
            {
                s2 += xabs * xabs;
            }
        }

        double norm;
        if(s1 != 0.0D)
            norm = x1max * Math.sqrt(s1 + s2 / x1max / x1max);
        else
        if(s2 == 0.0D)
            norm = x3max * Math.sqrt(s3);
        else
        if(s2 >= x3max)
            norm = Math.sqrt(s2 * (1.0D + (x3max / s2) * (x3max * s3)));
        else
            norm = Math.sqrt(x3max * (s2 / x3max + x3max * s3));
        return norm;
    }

    public static transient void sortInPlace(double x[], double yList[][])
        throws DimensionMismatchException, NullArgumentException
    {
        sortInPlace(x, OrderDirection.INCREASING, yList);
    }

    public static transient void sortInPlace(double x[], OrderDirection dir, double yList[][])
        throws NullArgumentException, DimensionMismatchException
    {
        if(x == null)
            throw new NullArgumentException();
        int yListLen = yList.length;
        int len = x.length;
        for(int j = 0; j < yListLen; j++)
        {
            double y[] = yList[j];
            if(y == null)
                throw new NullArgumentException();
            if(y.length != len)
                throw new DimensionMismatchException(y.length, len);
        }

        List list = new ArrayList(len);
        for(int i = 0; i < len; i++)
            list.add(new Pair(Double.valueOf(x[i]), Integer.valueOf(i)));

        Comparator comp = dir != OrderDirection.INCREASING ? new Comparator() {

            public int compare(Pair o1, Pair o2)
            {
                return ((Double)o2.getKey()).compareTo((Double)o1.getKey());
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Pair)x0, (Pair)x1);
            }

        }
 : new Comparator() {

            public int compare(Pair o1, Pair o2)
            {
                return ((Double)o1.getKey()).compareTo((Double)o2.getKey());
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Pair)x0, (Pair)x1);
            }

        }
;
        Collections.sort(list, comp);
        int indices[] = new int[len];
        for(int i = 0; i < len; i++)
        {
            Pair e = (Pair)list.get(i);
            x[i] = ((Double)e.getKey()).doubleValue();
            indices[i] = ((Integer)e.getValue()).intValue();
        }

        for(int j = 0; j < yListLen; j++)
        {
            double yInPlace[] = yList[j];
            double yOrig[] = (double[])yInPlace.clone();
            for(int i = 0; i < len; i++)
                yInPlace[i] = yOrig[indices[i]];

        }

    }

    public static int[] copyOf(int source[])
    {
        return copyOf(source, source.length);
    }

    public static double[] copyOf(double source[])
    {
        return copyOf(source, source.length);
    }

    public static int[] copyOf(int source[], int len)
    {
        int output[] = new int[len];
        System.arraycopy(source, 0, output, 0, FastMath.min(len, source.length));
        return output;
    }

    public static double[] copyOf(double source[], int len)
    {
        double output[] = new double[len];
        System.arraycopy(source, 0, output, 0, FastMath.min(len, source.length));
        return output;
    }

    public static double[] copyOfRange(double source[], int from, int to)
    {
        int len = to - from;
        double output[] = new double[len];
        System.arraycopy(source, from, output, 0, FastMath.min(len, source.length - from));
        return output;
    }

    public static double linearCombination(double a[], double b[])
        throws DimensionMismatchException
    {
        int len = a.length;
        if(len != b.length)
            throw new DimensionMismatchException(len, b.length);
        if(len == 1)
            return a[0] * b[0];
        double prodHigh[] = new double[len];
        double prodLowSum = 0.0D;
        for(int i = 0; i < len; i++)
        {
            double ai = a[i];
            double ca = 134217729D * ai;
            double aHigh = ca - (ca - ai);
            double aLow = ai - aHigh;
            double bi = b[i];
            double cb = 134217729D * bi;
            double bHigh = cb - (cb - bi);
            double bLow = bi - bHigh;
            prodHigh[i] = ai * bi;
            double prodLow = aLow * bLow - (prodHigh[i] - aHigh * bHigh - aLow * bHigh - aHigh * bLow);
            prodLowSum += prodLow;
        }

        double prodHighCur = prodHigh[0];
        double prodHighNext = prodHigh[1];
        double sHighPrev = prodHighCur + prodHighNext;
        double sPrime = sHighPrev - prodHighNext;
        double sLowSum = (prodHighNext - (sHighPrev - sPrime)) + (prodHighCur - sPrime);
        int lenMinusOne = len - 1;
        for(int i = 1; i < lenMinusOne; i++)
        {
            prodHighNext = prodHigh[i + 1];
            double sHighCur = sHighPrev + prodHighNext;
            sPrime = sHighCur - prodHighNext;
            sLowSum += (prodHighNext - (sHighCur - sPrime)) + (sHighPrev - sPrime);
            sHighPrev = sHighCur;
        }

        double result = sHighPrev + (prodLowSum + sLowSum);
        if(Double.isNaN(result))
        {
            result = 0.0D;
            for(int i = 0; i < len; i++)
                result += a[i] * b[i];

        }
        return result;
    }

    public static double linearCombination(double a1, double b1, double a2, double b2)
    {
        double ca1 = 134217729D * a1;
        double a1High = ca1 - (ca1 - a1);
        double a1Low = a1 - a1High;
        double cb1 = 134217729D * b1;
        double b1High = cb1 - (cb1 - b1);
        double b1Low = b1 - b1High;
        double prod1High = a1 * b1;
        double prod1Low = a1Low * b1Low - (prod1High - a1High * b1High - a1Low * b1High - a1High * b1Low);
        double ca2 = 134217729D * a2;
        double a2High = ca2 - (ca2 - a2);
        double a2Low = a2 - a2High;
        double cb2 = 134217729D * b2;
        double b2High = cb2 - (cb2 - b2);
        double b2Low = b2 - b2High;
        double prod2High = a2 * b2;
        double prod2Low = a2Low * b2Low - (prod2High - a2High * b2High - a2Low * b2High - a2High * b2Low);
        double s12High = prod1High + prod2High;
        double s12Prime = s12High - prod2High;
        double s12Low = (prod2High - (s12High - s12Prime)) + (prod1High - s12Prime);
        double result = s12High + (prod1Low + prod2Low + s12Low);
        if(Double.isNaN(result))
            result = a1 * b1 + a2 * b2;
        return result;
    }

    public static double linearCombination(double a1, double b1, double a2, double b2, 
            double a3, double b3)
    {
        double ca1 = 134217729D * a1;
        double a1High = ca1 - (ca1 - a1);
        double a1Low = a1 - a1High;
        double cb1 = 134217729D * b1;
        double b1High = cb1 - (cb1 - b1);
        double b1Low = b1 - b1High;
        double prod1High = a1 * b1;
        double prod1Low = a1Low * b1Low - (prod1High - a1High * b1High - a1Low * b1High - a1High * b1Low);
        double ca2 = 134217729D * a2;
        double a2High = ca2 - (ca2 - a2);
        double a2Low = a2 - a2High;
        double cb2 = 134217729D * b2;
        double b2High = cb2 - (cb2 - b2);
        double b2Low = b2 - b2High;
        double prod2High = a2 * b2;
        double prod2Low = a2Low * b2Low - (prod2High - a2High * b2High - a2Low * b2High - a2High * b2Low);
        double ca3 = 134217729D * a3;
        double a3High = ca3 - (ca3 - a3);
        double a3Low = a3 - a3High;
        double cb3 = 134217729D * b3;
        double b3High = cb3 - (cb3 - b3);
        double b3Low = b3 - b3High;
        double prod3High = a3 * b3;
        double prod3Low = a3Low * b3Low - (prod3High - a3High * b3High - a3Low * b3High - a3High * b3Low);
        double s12High = prod1High + prod2High;
        double s12Prime = s12High - prod2High;
        double s12Low = (prod2High - (s12High - s12Prime)) + (prod1High - s12Prime);
        double s123High = s12High + prod3High;
        double s123Prime = s123High - prod3High;
        double s123Low = (prod3High - (s123High - s123Prime)) + (s12High - s123Prime);
        double result = s123High + (prod1Low + prod2Low + prod3Low + s12Low + s123Low);
        if(Double.isNaN(result))
            result = a1 * b1 + a2 * b2 + a3 * b3;
        return result;
    }

    public static double linearCombination(double a1, double b1, double a2, double b2, 
            double a3, double b3, double a4, double b4)
    {
        double ca1 = 134217729D * a1;
        double a1High = ca1 - (ca1 - a1);
        double a1Low = a1 - a1High;
        double cb1 = 134217729D * b1;
        double b1High = cb1 - (cb1 - b1);
        double b1Low = b1 - b1High;
        double prod1High = a1 * b1;
        double prod1Low = a1Low * b1Low - (prod1High - a1High * b1High - a1Low * b1High - a1High * b1Low);
        double ca2 = 134217729D * a2;
        double a2High = ca2 - (ca2 - a2);
        double a2Low = a2 - a2High;
        double cb2 = 134217729D * b2;
        double b2High = cb2 - (cb2 - b2);
        double b2Low = b2 - b2High;
        double prod2High = a2 * b2;
        double prod2Low = a2Low * b2Low - (prod2High - a2High * b2High - a2Low * b2High - a2High * b2Low);
        double ca3 = 134217729D * a3;
        double a3High = ca3 - (ca3 - a3);
        double a3Low = a3 - a3High;
        double cb3 = 134217729D * b3;
        double b3High = cb3 - (cb3 - b3);
        double b3Low = b3 - b3High;
        double prod3High = a3 * b3;
        double prod3Low = a3Low * b3Low - (prod3High - a3High * b3High - a3Low * b3High - a3High * b3Low);
        double ca4 = 134217729D * a4;
        double a4High = ca4 - (ca4 - a4);
        double a4Low = a4 - a4High;
        double cb4 = 134217729D * b4;
        double b4High = cb4 - (cb4 - b4);
        double b4Low = b4 - b4High;
        double prod4High = a4 * b4;
        double prod4Low = a4Low * b4Low - (prod4High - a4High * b4High - a4Low * b4High - a4High * b4Low);
        double s12High = prod1High + prod2High;
        double s12Prime = s12High - prod2High;
        double s12Low = (prod2High - (s12High - s12Prime)) + (prod1High - s12Prime);
        double s123High = s12High + prod3High;
        double s123Prime = s123High - prod3High;
        double s123Low = (prod3High - (s123High - s123Prime)) + (s12High - s123Prime);
        double s1234High = s123High + prod4High;
        double s1234Prime = s1234High - prod4High;
        double s1234Low = (prod4High - (s1234High - s1234Prime)) + (s123High - s1234Prime);
        double result = s1234High + (prod1Low + prod2Low + prod3Low + prod4Low + s12Low + s123Low + s1234Low);
        if(Double.isNaN(result))
            result = a1 * b1 + a2 * b2 + a3 * b3 + a4 * b4;
        return result;
    }

    public static boolean equals(float x[], float y[])
    {
        if(x == null || y == null)
            return !((x == null) ^ (y == null));
        if(x.length != y.length)
            return false;
        for(int i = 0; i < x.length; i++)
            if(!Precision.equals(x[i], y[i]))
                return false;

        return true;
    }

    public static boolean equalsIncludingNaN(float x[], float y[])
    {
        if(x == null || y == null)
            return !((x == null) ^ (y == null));
        if(x.length != y.length)
            return false;
        for(int i = 0; i < x.length; i++)
            if(!Precision.equalsIncludingNaN(x[i], y[i]))
                return false;

        return true;
    }

    public static boolean equals(double x[], double y[])
    {
        if(x == null || y == null)
            return !((x == null) ^ (y == null));
        if(x.length != y.length)
            return false;
        for(int i = 0; i < x.length; i++)
            if(!Precision.equals(x[i], y[i]))
                return false;

        return true;
    }

    public static boolean equalsIncludingNaN(double x[], double y[])
    {
        if(x == null || y == null)
            return !((x == null) ^ (y == null));
        if(x.length != y.length)
            return false;
        for(int i = 0; i < x.length; i++)
            if(!Precision.equalsIncludingNaN(x[i], y[i]))
                return false;

        return true;
    }

    public static double[] normalizeArray(double values[], double normalizedSum)
        throws MathIllegalArgumentException, MathArithmeticException
    {
        if(Double.isInfinite(normalizedSum))
            throw new MathIllegalArgumentException(LocalizedFormats.NORMALIZE_INFINITE, new Object[0]);
        if(Double.isNaN(normalizedSum))
            throw new MathIllegalArgumentException(LocalizedFormats.NORMALIZE_NAN, new Object[0]);
        double sum = 0.0D;
        int len = values.length;
        double out[] = new double[len];
        for(int i = 0; i < len; i++)
        {
            if(Double.isInfinite(values[i]))
                throw new MathIllegalArgumentException(LocalizedFormats.INFINITE_ARRAY_ELEMENT, new Object[] {
                    Double.valueOf(values[i]), Integer.valueOf(i)
                });
            if(!Double.isNaN(values[i]))
                sum += values[i];
        }

        if(sum == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ARRAY_SUMS_TO_ZERO, new Object[0]);
        for(int i = 0; i < len; i++)
            if(Double.isNaN(values[i]))
                out[i] = (0.0D / 0.0D);
            else
                out[i] = (values[i] * normalizedSum) / sum;

        return out;
    }

    public static Object[] buildArray(Field field, int length)
    {
        Object array[] = (Object[])(Object[])Array.newInstance(field.getRuntimeClass(), length);
        Arrays.fill(array, field.getZero());
        return array;
    }

    public static Object[][] buildArray(Field field, int rows, int columns)
    {
        Object array[][];
        if(columns < 0)
        {
            Object dummyRow[] = buildArray(field, 0);
            array = (Object[][])(Object[][])Array.newInstance(((Object) (dummyRow)).getClass(), rows);
        } else
        {
            array = (Object[][])(Object[][])Array.newInstance(field.getRuntimeClass(), new int[] {
                rows, columns
            });
            for(int i = 0; i < rows; i++)
                Arrays.fill(array[i], field.getZero());

        }
        return array;
    }

    public static double[] convolve(double x[], double h[])
        throws NullArgumentException, NoDataException
    {
        MathUtils.checkNotNull(x);
        MathUtils.checkNotNull(h);
        int xLen = x.length;
        int hLen = h.length;
        if(xLen == 0 || hLen == 0)
            throw new NoDataException();
        int totalLength = (xLen + hLen) - 1;
        double y[] = new double[totalLength];
        for(int n = 0; n < totalLength; n++)
        {
            double yn = 0.0D;
            int k = FastMath.max(0, (n + 1) - xLen);
            for(int j = n - k; k < hLen && j >= 0;)
                yn += x[j--] * h[k++];

            y[n] = yn;
        }

        return y;
    }

    public static void shuffle(int list[], int start, Position pos)
    {
        shuffle(list, start, pos, ((RandomGenerator) (new Well19937c())));
    }

    public static void shuffle(int list[], int start, Position pos, RandomGenerator rng)
    {
label0:
        switch(_cls3..SwitchMap.org.apache.commons.math3.util.MathArrays.Position[pos.ordinal()])
        {
        case 1: // '\001'
            for(int i = list.length - 1; i >= start; i--)
            {
                int target;
                if(i == start)
                    target = start;
                else
                    target = (new UniformIntegerDistribution(rng, start, i)).sample();
                int temp = list[target];
                list[target] = list[i];
                list[i] = temp;
            }

            break;

        case 2: // '\002'
            int i = 0;
            do
            {
                if(i > start)
                    break label0;
                int target;
                if(i == start)
                    target = start;
                else
                    target = (new UniformIntegerDistribution(rng, i, start)).sample();
                int temp = list[target];
                list[target] = list[i];
                list[i] = temp;
                i++;
            } while(true);

        default:
            throw new MathInternalError();
        }
    }

    public static void shuffle(int list[], RandomGenerator rng)
    {
        shuffle(list, 0, Position.TAIL, rng);
    }

    public static void shuffle(int list[])
    {
        shuffle(list, ((RandomGenerator) (new Well19937c())));
    }

    public static int[] natural(int n)
    {
        return sequence(n, 0, 1);
    }

    public static int[] sequence(int size, int start, int stride)
    {
        int a[] = new int[size];
        for(int i = 0; i < size; i++)
            a[i] = start + i * stride;

        return a;
    }

    public static boolean verifyValues(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        return verifyValues(values, begin, length, false);
    }

    public static boolean verifyValues(double values[], int begin, int length, boolean allowEmpty)
        throws MathIllegalArgumentException
    {
        if(values == null)
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        if(begin < 0)
            throw new NotPositiveException(LocalizedFormats.START_POSITION, Integer.valueOf(begin));
        if(length < 0)
            throw new NotPositiveException(LocalizedFormats.LENGTH, Integer.valueOf(length));
        if(begin + length > values.length)
            throw new NumberIsTooLargeException(LocalizedFormats.SUBARRAY_ENDS_AFTER_ARRAY_END, Integer.valueOf(begin + length), Integer.valueOf(values.length), true);
        return length != 0 || allowEmpty;
    }

    public static boolean verifyValues(double values[], double weights[], int begin, int length)
        throws MathIllegalArgumentException
    {
        return verifyValues(values, weights, begin, length, false);
    }

    public static boolean verifyValues(double values[], double weights[], int begin, int length, boolean allowEmpty)
        throws MathIllegalArgumentException
    {
        if(weights == null || values == null)
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        if(weights.length != values.length)
            throw new DimensionMismatchException(weights.length, values.length);
        boolean containsPositiveWeight = false;
        for(int i = begin; i < begin + length; i++)
        {
            double weight = weights[i];
            if(Double.isNaN(weight))
                throw new MathIllegalArgumentException(LocalizedFormats.NAN_ELEMENT_AT_INDEX, new Object[] {
                    Integer.valueOf(i)
                });
            if(Double.isInfinite(weight))
                throw new MathIllegalArgumentException(LocalizedFormats.INFINITE_ARRAY_ELEMENT, new Object[] {
                    Double.valueOf(weight), Integer.valueOf(i)
                });
            if(weight < 0.0D)
                throw new MathIllegalArgumentException(LocalizedFormats.NEGATIVE_ELEMENT_AT_INDEX, new Object[] {
                    Integer.valueOf(i), Double.valueOf(weight)
                });
            if(!containsPositiveWeight && weight > 0.0D)
                containsPositiveWeight = true;
        }

        if(!containsPositiveWeight)
            throw new MathIllegalArgumentException(LocalizedFormats.WEIGHT_AT_LEAST_ONE_NON_ZERO, new Object[0]);
        else
            return verifyValues(values, begin, length, allowEmpty);
    }

    private static final int SPLIT_FACTOR = 0x8000001;
}
