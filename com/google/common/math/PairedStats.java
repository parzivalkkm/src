// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PairedStats.java

package com.google.common.math;

import com.google.common.base.*;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// Referenced classes of package com.google.common.math:
//            Stats, LinearTransformation

public final class PairedStats
    implements Serializable
{

    PairedStats(Stats xStats, Stats yStats, double sumOfProductsOfDeltas)
    {
        this.xStats = xStats;
        this.yStats = yStats;
        this.sumOfProductsOfDeltas = sumOfProductsOfDeltas;
    }

    public long count()
    {
        return xStats.count();
    }

    public Stats xStats()
    {
        return xStats;
    }

    public Stats yStats()
    {
        return yStats;
    }

    public double populationCovariance()
    {
        Preconditions.checkState(count() != 0L);
        return sumOfProductsOfDeltas / (double)count();
    }

    public double sampleCovariance()
    {
        Preconditions.checkState(count() > 1L);
        return sumOfProductsOfDeltas / (double)(count() - 1L);
    }

    public double pearsonsCorrelationCoefficient()
    {
        Preconditions.checkState(count() > 1L);
        if(Double.isNaN(sumOfProductsOfDeltas))
        {
            return (0.0D / 0.0D);
        } else
        {
            double xSumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
            double ySumOfSquaresOfDeltas = yStats().sumOfSquaresOfDeltas();
            Preconditions.checkState(xSumOfSquaresOfDeltas > 0.0D);
            Preconditions.checkState(ySumOfSquaresOfDeltas > 0.0D);
            double productOfSumsOfSquaresOfDeltas = ensurePositive(xSumOfSquaresOfDeltas * ySumOfSquaresOfDeltas);
            return ensureInUnitRange(sumOfProductsOfDeltas / Math.sqrt(productOfSumsOfSquaresOfDeltas));
        }
    }

    public LinearTransformation leastSquaresFit()
    {
        Preconditions.checkState(count() > 1L);
        if(Double.isNaN(sumOfProductsOfDeltas))
            return LinearTransformation.forNaN();
        double xSumOfSquaresOfDeltas = xStats.sumOfSquaresOfDeltas();
        if(xSumOfSquaresOfDeltas > 0.0D)
        {
            if(yStats.sumOfSquaresOfDeltas() > 0.0D)
                return LinearTransformation.mapping(xStats.mean(), yStats.mean()).withSlope(sumOfProductsOfDeltas / xSumOfSquaresOfDeltas);
            else
                return LinearTransformation.horizontal(yStats.mean());
        } else
        {
            Preconditions.checkState(yStats.sumOfSquaresOfDeltas() > 0.0D);
            return LinearTransformation.vertical(xStats.mean());
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            PairedStats other = (PairedStats)obj;
            return xStats.equals(other.xStats) && yStats.equals(other.yStats) && Double.doubleToLongBits(sumOfProductsOfDeltas) == Double.doubleToLongBits(other.sumOfProductsOfDeltas);
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            xStats, yStats, Double.valueOf(sumOfProductsOfDeltas)
        });
    }

    public String toString()
    {
        if(count() > 0L)
            return MoreObjects.toStringHelper(this).add("xStats", xStats).add("yStats", yStats).add("populationCovariance", populationCovariance()).toString();
        else
            return MoreObjects.toStringHelper(this).add("xStats", xStats).add("yStats", yStats).toString();
    }

    double sumOfProductsOfDeltas()
    {
        return sumOfProductsOfDeltas;
    }

    private static double ensurePositive(double value)
    {
        if(value > 0.0D)
            return value;
        else
            return 4.9406564584124654E-324D;
    }

    private static double ensureInUnitRange(double value)
    {
        if(value >= 1.0D)
            return 1.0D;
        if(value <= -1D)
            return -1D;
        else
            return value;
    }

    public byte[] toByteArray()
    {
        ByteBuffer buffer = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        xStats.writeTo(buffer);
        yStats.writeTo(buffer);
        buffer.putDouble(sumOfProductsOfDeltas);
        return buffer.array();
    }

    public static PairedStats fromByteArray(byte byteArray[])
    {
        Preconditions.checkNotNull(byteArray);
        Preconditions.checkArgument(byteArray.length == 88, "Expected PairedStats.BYTES = %s, got %s", 88, byteArray.length);
        ByteBuffer buffer = ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN);
        Stats xStats = Stats.readFrom(buffer);
        Stats yStats = Stats.readFrom(buffer);
        double sumOfProductsOfDeltas = buffer.getDouble();
        return new PairedStats(xStats, yStats, sumOfProductsOfDeltas);
    }

    private final Stats xStats;
    private final Stats yStats;
    private final double sumOfProductsOfDeltas;
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0L;
}
