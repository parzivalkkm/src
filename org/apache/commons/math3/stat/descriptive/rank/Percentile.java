// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Percentile.java

package org.apache.commons.math3.stat.descriptive.rank;

import java.io.Serializable;
import java.util.Arrays;
import java.util.BitSet;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.AbstractUnivariateStatistic;
import org.apache.commons.math3.stat.descriptive.UnivariateStatistic;
import org.apache.commons.math3.stat.ranking.NaNStrategy;
import org.apache.commons.math3.util.*;

public class Percentile extends AbstractUnivariateStatistic
    implements Serializable
{
    public static abstract class EstimationType extends Enum
    {

        public static EstimationType[] values()
        {
            return (EstimationType[])$VALUES.clone();
        }

        public static EstimationType valueOf(String name)
        {
            return (EstimationType)Enum.valueOf(org/apache/commons/math3/stat/descriptive/rank/Percentile$EstimationType, name);
        }

        protected abstract double index(double d, int i);

        protected double estimate(double work[], int pivotsHeap[], double pos, int length, KthSelector kthSelector)
        {
            double fpos = FastMath.floor(pos);
            int intPos = (int)fpos;
            double dif = pos - fpos;
            if(pos < 1.0D)
                return kthSelector.select(work, pivotsHeap, 0);
            if(pos >= (double)length)
            {
                return kthSelector.select(work, pivotsHeap, length - 1);
            } else
            {
                double lower = kthSelector.select(work, pivotsHeap, intPos - 1);
                double upper = kthSelector.select(work, pivotsHeap, intPos);
                return lower + dif * (upper - lower);
            }
        }

        protected double evaluate(double work[], int pivotsHeap[], double p, KthSelector kthSelector)
        {
            MathUtils.checkNotNull(work);
            if(p > 100D || p <= 0.0D)
                throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUNDS_QUANTILE_VALUE, Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(100));
            else
                return estimate(work, pivotsHeap, index(p / 100D, work.length), work.length, kthSelector);
        }

        public double evaluate(double work[], double p, KthSelector kthSelector)
        {
            return evaluate(work, null, p, kthSelector);
        }

        String getName()
        {
            return name;
        }

        public static final EstimationType LEGACY;
        public static final EstimationType R_1;
        public static final EstimationType R_2;
        public static final EstimationType R_3;
        public static final EstimationType R_4;
        public static final EstimationType R_5;
        public static final EstimationType R_6;
        public static final EstimationType R_7;
        public static final EstimationType R_8;
        public static final EstimationType R_9;
        private final String name;
        private static final EstimationType $VALUES[];

        static 
        {
            LEGACY = new EstimationType("LEGACY", 0, "Legacy Apache Commons Math") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.0D;
                    double maxLimit = 1.0D;
                    return Double.compare(p, 0.0D) != 0 ? Double.compare(p, 1.0D) != 0 ? p * (double)(length + 1) : length : 0.0D;
                }

            }
;
            R_1 = new EstimationType("R_1", 1, "R-1") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.0D;
                    return Double.compare(p, 0.0D) != 0 ? (double)length * p + 0.5D : 0.0D;
                }

                protected double estimate(double values[], int pivotsHeap[], double pos, int length, KthSelector kthSelector)
                {
                    return estimate(values, pivotsHeap, FastMath.ceil(pos - 0.5D), length, kthSelector);
                }

            }
;
            R_2 = new EstimationType("R_2", 2, "R-2") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.0D;
                    double maxLimit = 1.0D;
                    return Double.compare(p, 1.0D) != 0 ? Double.compare(p, 0.0D) != 0 ? (double)length * p + 0.5D : 0.0D : length;
                }

                protected double estimate(double values[], int pivotsHeap[], double pos, int length, KthSelector kthSelector)
                {
                    double low = estimate(values, pivotsHeap, FastMath.ceil(pos - 0.5D), length, kthSelector);
                    double high = estimate(values, pivotsHeap, FastMath.floor(pos + 0.5D), length, kthSelector);
                    return (low + high) / 2D;
                }

            }
;
            R_3 = new EstimationType("R_3", 3, "R-3") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.5D / (double)length;
                    return Double.compare(p, minLimit) > 0 ? FastMath.rint((double)length * p) : 0.0D;
                }

            }
;
            R_4 = new EstimationType("R_4", 4, "R-4") {

                protected double index(double p, int length)
                {
                    double minLimit = 1.0D / (double)length;
                    double maxLimit = 1.0D;
                    return Double.compare(p, minLimit) >= 0 ? Double.compare(p, 1.0D) != 0 ? (double)length * p : length : 0.0D;
                }

            }
;
            R_5 = new EstimationType("R_5", 5, "R-5") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.5D / (double)length;
                    double maxLimit = ((double)length - 0.5D) / (double)length;
                    return Double.compare(p, minLimit) >= 0 ? Double.compare(p, maxLimit) < 0 ? (double)length * p + 0.5D : length : 0.0D;
                }

            }
;
            R_6 = new EstimationType("R_6", 6, "R-6") {

                protected double index(double p, int length)
                {
                    double minLimit = 1.0D / (double)(length + 1);
                    double maxLimit = (1.0D * (double)length) / (double)(length + 1);
                    return Double.compare(p, minLimit) >= 0 ? Double.compare(p, maxLimit) < 0 ? (double)(length + 1) * p : length : 0.0D;
                }

            }
;
            R_7 = new EstimationType("R_7", 7, "R-7") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.0D;
                    double maxLimit = 1.0D;
                    return Double.compare(p, 0.0D) != 0 ? Double.compare(p, 1.0D) != 0 ? 1.0D + (double)(length - 1) * p : length : 0.0D;
                }

            }
;
            R_8 = new EstimationType("R_8", 8, "R-8") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.66666666666666663D / ((double)length + 0.33333333333333331D);
                    double maxLimit = ((double)length - 0.33333333333333331D) / ((double)length + 0.33333333333333331D);
                    return Double.compare(p, minLimit) >= 0 ? Double.compare(p, maxLimit) < 0 ? ((double)length + 0.33333333333333331D) * p + 0.33333333333333331D : length : 0.0D;
                }

            }
;
            R_9 = new EstimationType("R_9", 9, "R-9") {

                protected double index(double p, int length)
                {
                    double minLimit = 0.625D / ((double)length + 0.25D);
                    double maxLimit = ((double)length - 0.375D) / ((double)length + 0.25D);
                    return Double.compare(p, minLimit) >= 0 ? Double.compare(p, maxLimit) < 0 ? ((double)length + 0.25D) * p + 0.375D : length : 0.0D;
                }

            }
;
            $VALUES = (new EstimationType[] {
                LEGACY, R_1, R_2, R_3, R_4, R_5, R_6, R_7, R_8, R_9
            });
        }

        private EstimationType(String s, int i, String type)
        {
            super(s, i);
            name = type;
        }

    }


    public Percentile()
    {
        this(50D);
    }

    public Percentile(double quantile)
        throws MathIllegalArgumentException
    {
        this(quantile, EstimationType.LEGACY, NaNStrategy.REMOVED, new KthSelector(new MedianOf3PivotingStrategy()));
    }

    public Percentile(Percentile original)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(original);
        estimationType = original.getEstimationType();
        nanStrategy = original.getNaNStrategy();
        kthSelector = original.getKthSelector();
        setData(original.getDataRef());
        if(original.cachedPivots != null)
            System.arraycopy(original.cachedPivots, 0, cachedPivots, 0, original.cachedPivots.length);
        setQuantile(original.quantile);
    }

    protected Percentile(double quantile, EstimationType estimationType, NaNStrategy nanStrategy, KthSelector kthSelector)
        throws MathIllegalArgumentException
    {
        setQuantile(quantile);
        cachedPivots = null;
        MathUtils.checkNotNull(estimationType);
        MathUtils.checkNotNull(nanStrategy);
        MathUtils.checkNotNull(kthSelector);
        this.estimationType = estimationType;
        this.nanStrategy = nanStrategy;
        this.kthSelector = kthSelector;
    }

    public void setData(double values[])
    {
        if(values == null)
        {
            cachedPivots = null;
        } else
        {
            cachedPivots = new int[512];
            Arrays.fill(cachedPivots, -1);
        }
        super.setData(values);
    }

    public void setData(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        if(values == null)
        {
            cachedPivots = null;
        } else
        {
            cachedPivots = new int[512];
            Arrays.fill(cachedPivots, -1);
        }
        super.setData(values, begin, length);
    }

    public double evaluate(double p)
        throws MathIllegalArgumentException
    {
        return evaluate(getDataRef(), p);
    }

    public double evaluate(double values[], double p)
        throws MathIllegalArgumentException
    {
        test(values, 0, 0);
        return evaluate(values, 0, values.length, p);
    }

    public double evaluate(double values[], int start, int length)
        throws MathIllegalArgumentException
    {
        return evaluate(values, start, length, quantile);
    }

    public double evaluate(double values[], int begin, int length, double p)
        throws MathIllegalArgumentException
    {
        test(values, begin, length);
        if(p > 100D || p <= 0.0D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUNDS_QUANTILE_VALUE, Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(100));
        if(length == 0)
            return (0.0D / 0.0D);
        if(length == 1)
        {
            return values[begin];
        } else
        {
            double work[] = getWorkArray(values, begin, length);
            int pivotsHeap[] = getPivots(values);
            return work.length != 0 ? estimationType.evaluate(work, pivotsHeap, p, kthSelector) : (0.0D / 0.0D);
        }
    }

    /**
     * @deprecated Method medianOf3 is deprecated
     */

    int medianOf3(double work[], int begin, int end)
    {
        return (new MedianOf3PivotingStrategy()).pivotIndex(work, begin, end);
    }

    public double getQuantile()
    {
        return quantile;
    }

    public void setQuantile(double p)
        throws MathIllegalArgumentException
    {
        if(p <= 0.0D || p > 100D)
        {
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUNDS_QUANTILE_VALUE, Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(100));
        } else
        {
            quantile = p;
            return;
        }
    }

    public Percentile copy()
    {
        return new Percentile(this);
    }

    /**
     * @deprecated Method copy is deprecated
     */

    public static void copy(Percentile source, Percentile dest)
        throws MathUnsupportedOperationException
    {
        throw new MathUnsupportedOperationException();
    }

    protected double[] getWorkArray(double values[], int begin, int length)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy = new int[NaNStrategy.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.MAXIMAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.MINIMAL.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.REMOVED.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.FAILED.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        double work[];
        if(values == getDataRef())
            work = getDataRef();
        else
            switch(_cls1..SwitchMap.org.apache.commons.math3.stat.ranking.NaNStrategy[nanStrategy.ordinal()])
            {
            case 1: // '\001'
                work = replaceAndSlice(values, begin, length, (0.0D / 0.0D), (1.0D / 0.0D));
                break;

            case 2: // '\002'
                work = replaceAndSlice(values, begin, length, (0.0D / 0.0D), (-1.0D / 0.0D));
                break;

            case 3: // '\003'
                work = removeAndSlice(values, begin, length, (0.0D / 0.0D));
                break;

            case 4: // '\004'
                work = copyOf(values, begin, length);
                MathArrays.checkNotNaN(work);
                break;

            default:
                work = copyOf(values, begin, length);
                break;
            }
        return work;
    }

    private static double[] copyOf(double values[], int begin, int length)
    {
        MathArrays.verifyValues(values, begin, length);
        return MathArrays.copyOfRange(values, begin, begin + length);
    }

    private static double[] replaceAndSlice(double values[], int begin, int length, double original, double replacement)
    {
        double temp[] = copyOf(values, begin, length);
        for(int i = 0; i < length; i++)
            temp[i] = Precision.equalsIncludingNaN(original, temp[i]) ? replacement : temp[i];

        return temp;
    }

    private static double[] removeAndSlice(double values[], int begin, int length, double removedValue)
    {
        MathArrays.verifyValues(values, begin, length);
        BitSet bits = new BitSet(length);
        for(int i = begin; i < begin + length; i++)
            if(Precision.equalsIncludingNaN(removedValue, values[i]))
                bits.set(i - begin);

        double temp[];
        if(bits.isEmpty())
            temp = copyOf(values, begin, length);
        else
        if(bits.cardinality() == length)
        {
            temp = new double[0];
        } else
        {
            temp = new double[length - bits.cardinality()];
            int start = begin;
            int dest = 0;
            int nextOne = -1;
            int bitSetPtr = 0;
            while((nextOne = bits.nextSetBit(bitSetPtr)) != -1) 
            {
                int lengthToCopy = nextOne - bitSetPtr;
                System.arraycopy(values, start, temp, dest, lengthToCopy);
                dest += lengthToCopy;
                start = begin + (bitSetPtr = bits.nextClearBit(nextOne));
            }
            if(start < begin + length)
                System.arraycopy(values, start, temp, dest, (begin + length) - start);
        }
        return temp;
    }

    private int[] getPivots(double values[])
    {
        int pivotsHeap[];
        if(values == getDataRef())
        {
            pivotsHeap = cachedPivots;
        } else
        {
            pivotsHeap = new int[512];
            Arrays.fill(pivotsHeap, -1);
        }
        return pivotsHeap;
    }

    public EstimationType getEstimationType()
    {
        return estimationType;
    }

    public Percentile withEstimationType(EstimationType newEstimationType)
    {
        return new Percentile(quantile, newEstimationType, nanStrategy, kthSelector);
    }

    public NaNStrategy getNaNStrategy()
    {
        return nanStrategy;
    }

    public Percentile withNaNStrategy(NaNStrategy newNaNStrategy)
    {
        return new Percentile(quantile, estimationType, newNaNStrategy, kthSelector);
    }

    public KthSelector getKthSelector()
    {
        return kthSelector;
    }

    public PivotingStrategyInterface getPivotingStrategy()
    {
        return kthSelector.getPivotingStrategy();
    }

    public Percentile withKthSelector(KthSelector newKthSelector)
    {
        return new Percentile(quantile, estimationType, nanStrategy, newKthSelector);
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x8fb63979d51ebad0L;
    private static final int MAX_CACHED_LEVELS = 10;
    private static final int PIVOTS_HEAP_LENGTH = 512;
    private final KthSelector kthSelector;
    private final EstimationType estimationType;
    private final NaNStrategy nanStrategy;
    private double quantile;
    private int cachedPivots[];
}
