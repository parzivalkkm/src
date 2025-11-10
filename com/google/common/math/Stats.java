// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stats.java

package com.google.common.math;

import com.google.common.base.*;
import com.google.common.primitives.Doubles;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

// Referenced classes of package com.google.common.math:
//            StatsAccumulator, DoubleUtils

public final class Stats
    implements Serializable
{

    Stats(long count, double mean, double sumOfSquaresOfDeltas, double min, double max)
    {
        this.count = count;
        this.mean = mean;
        this.sumOfSquaresOfDeltas = sumOfSquaresOfDeltas;
        this.min = min;
        this.max = max;
    }

    public static Stats of(Iterable values)
    {
        StatsAccumulator accumulator = new StatsAccumulator();
        accumulator.addAll(values);
        return accumulator.snapshot();
    }

    public static Stats of(Iterator values)
    {
        StatsAccumulator accumulator = new StatsAccumulator();
        accumulator.addAll(values);
        return accumulator.snapshot();
    }

    public static transient Stats of(double values[])
    {
        StatsAccumulator acummulator = new StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public static transient Stats of(int values[])
    {
        StatsAccumulator acummulator = new StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public static transient Stats of(long values[])
    {
        StatsAccumulator acummulator = new StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public long count()
    {
        return count;
    }

    public double mean()
    {
        Preconditions.checkState(count != 0L);
        return mean;
    }

    public double sum()
    {
        return mean * (double)count;
    }

    public double populationVariance()
    {
        Preconditions.checkState(count > 0L);
        if(Double.isNaN(sumOfSquaresOfDeltas))
            return (0.0D / 0.0D);
        if(count == 1L)
            return 0.0D;
        else
            return DoubleUtils.ensureNonNegative(sumOfSquaresOfDeltas) / (double)count();
    }

    public double populationStandardDeviation()
    {
        return Math.sqrt(populationVariance());
    }

    public double sampleVariance()
    {
        Preconditions.checkState(count > 1L);
        if(Double.isNaN(sumOfSquaresOfDeltas))
            return (0.0D / 0.0D);
        else
            return DoubleUtils.ensureNonNegative(sumOfSquaresOfDeltas) / (double)(count - 1L);
    }

    public double sampleStandardDeviation()
    {
        return Math.sqrt(sampleVariance());
    }

    public double min()
    {
        Preconditions.checkState(count != 0L);
        return min;
    }

    public double max()
    {
        Preconditions.checkState(count != 0L);
        return max;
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
            Stats other = (Stats)obj;
            return count == other.count && Double.doubleToLongBits(mean) == Double.doubleToLongBits(other.mean) && Double.doubleToLongBits(sumOfSquaresOfDeltas) == Double.doubleToLongBits(other.sumOfSquaresOfDeltas) && Double.doubleToLongBits(min) == Double.doubleToLongBits(other.min) && Double.doubleToLongBits(max) == Double.doubleToLongBits(other.max);
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            Long.valueOf(count), Double.valueOf(mean), Double.valueOf(sumOfSquaresOfDeltas), Double.valueOf(min), Double.valueOf(max)
        });
    }

    public String toString()
    {
        if(count() > 0L)
            return MoreObjects.toStringHelper(this).add("count", count).add("mean", mean).add("populationStandardDeviation", populationStandardDeviation()).add("min", min).add("max", max).toString();
        else
            return MoreObjects.toStringHelper(this).add("count", count).toString();
    }

    double sumOfSquaresOfDeltas()
    {
        return sumOfSquaresOfDeltas;
    }

    public static double meanOf(Iterable values)
    {
        return meanOf(values.iterator());
    }

    public static double meanOf(Iterator values)
    {
        Preconditions.checkArgument(values.hasNext());
        long count = 1L;
        double mean = ((Number)values.next()).doubleValue();
        while(values.hasNext()) 
        {
            double value = ((Number)values.next()).doubleValue();
            count++;
            if(Doubles.isFinite(value) && Doubles.isFinite(mean))
                mean += (value - mean) / (double)count;
            else
                mean = StatsAccumulator.calculateNewMeanNonFinite(mean, value);
        }
        return mean;
    }

    public static transient double meanOf(double values[])
    {
        Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for(int index = 1; index < values.length; index++)
        {
            double value = values[index];
            if(Doubles.isFinite(value) && Doubles.isFinite(mean))
                mean += (value - mean) / (double)(index + 1);
            else
                mean = StatsAccumulator.calculateNewMeanNonFinite(mean, value);
        }

        return mean;
    }

    public static transient double meanOf(int values[])
    {
        Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for(int index = 1; index < values.length; index++)
        {
            double value = values[index];
            if(Doubles.isFinite(value) && Doubles.isFinite(mean))
                mean += (value - mean) / (double)(index + 1);
            else
                mean = StatsAccumulator.calculateNewMeanNonFinite(mean, value);
        }

        return mean;
    }

    public static transient double meanOf(long values[])
    {
        Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for(int index = 1; index < values.length; index++)
        {
            double value = values[index];
            if(Doubles.isFinite(value) && Doubles.isFinite(mean))
                mean += (value - mean) / (double)(index + 1);
            else
                mean = StatsAccumulator.calculateNewMeanNonFinite(mean, value);
        }

        return mean;
    }

    public byte[] toByteArray()
    {
        ByteBuffer buff = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(buff);
        return buff.array();
    }

    void writeTo(ByteBuffer buffer)
    {
        Preconditions.checkNotNull(buffer);
        Preconditions.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        buffer.putLong(count).putDouble(mean).putDouble(sumOfSquaresOfDeltas).putDouble(min).putDouble(max);
    }

    public static Stats fromByteArray(byte byteArray[])
    {
        Preconditions.checkNotNull(byteArray);
        Preconditions.checkArgument(byteArray.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, byteArray.length);
        return readFrom(ByteBuffer.wrap(byteArray).order(ByteOrder.LITTLE_ENDIAN));
    }

    static Stats readFrom(ByteBuffer buffer)
    {
        Preconditions.checkNotNull(buffer);
        Preconditions.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        return new Stats(buffer.getLong(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
    }

    private final long count;
    private final double mean;
    private final double sumOfSquaresOfDeltas;
    private final double min;
    private final double max;
    static final int BYTES = 40;
    private static final long serialVersionUID = 0L;
}
