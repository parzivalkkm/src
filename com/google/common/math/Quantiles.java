// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Quantiles.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import java.util.*;

// Referenced classes of package com.google.common.math:
//            LongMath

public final class Quantiles
{
    public static final class ScaleAndIndexes
    {

        public Map compute(Collection dataset)
        {
            return computeInPlace(Doubles.toArray(dataset));
        }

        public transient Map compute(double dataset[])
        {
            return computeInPlace((double[])dataset.clone());
        }

        public transient Map compute(long dataset[])
        {
            return computeInPlace(Quantiles.longsToDoubles(dataset));
        }

        public transient Map compute(int dataset[])
        {
            return computeInPlace(Quantiles.intsToDoubles(dataset));
        }

        public transient Map computeInPlace(double dataset[])
        {
            Preconditions.checkArgument(dataset.length > 0, "Cannot calculate quantiles of an empty dataset");
            if(Quantiles.containsNaN(dataset))
            {
                Map nanMap = new HashMap();
                int ai[] = indexes;
                int j = ai.length;
                for(int k = 0; k < j; k++)
                {
                    int index = ai[k];
                    nanMap.put(Integer.valueOf(index), Double.valueOf((0.0D / 0.0D)));
                }

                return Collections.unmodifiableMap(nanMap);
            }
            int quotients[] = new int[indexes.length];
            int remainders[] = new int[indexes.length];
            int requiredSelections[] = new int[indexes.length * 2];
            int requiredSelectionsCount = 0;
            for(int i = 0; i < indexes.length; i++)
            {
                long numerator = (long)indexes[i] * (long)(dataset.length - 1);
                int quotient = (int)LongMath.divide(numerator, scale, RoundingMode.DOWN);
                int remainder = (int)(numerator - (long)quotient * (long)scale);
                quotients[i] = quotient;
                remainders[i] = remainder;
                requiredSelections[requiredSelectionsCount] = quotient;
                requiredSelectionsCount++;
                if(remainder != 0)
                {
                    requiredSelections[requiredSelectionsCount] = quotient + 1;
                    requiredSelectionsCount++;
                }
            }

            Arrays.sort(requiredSelections, 0, requiredSelectionsCount);
            Quantiles.selectAllInPlace(requiredSelections, 0, requiredSelectionsCount - 1, dataset, 0, dataset.length - 1);
            Map ret = new HashMap();
            for(int i = 0; i < indexes.length; i++)
            {
                int quotient = quotients[i];
                int remainder = remainders[i];
                if(remainder == 0)
                    ret.put(Integer.valueOf(indexes[i]), Double.valueOf(dataset[quotient]));
                else
                    ret.put(Integer.valueOf(indexes[i]), Double.valueOf(Quantiles.interpolate(dataset[quotient], dataset[quotient + 1], remainder, scale)));
            }

            return Collections.unmodifiableMap(ret);
        }

        private final int scale;
        private final int indexes[];

        private ScaleAndIndexes(int scale, int indexes[])
        {
            int ai[] = indexes;
            int i = ai.length;
            for(int j = 0; j < i; j++)
            {
                int index = ai[j];
                Quantiles.checkIndex(index, scale);
            }

            this.scale = scale;
            this.indexes = indexes;
        }

    }

    public static final class ScaleAndIndex
    {

        public double compute(Collection dataset)
        {
            return computeInPlace(Doubles.toArray(dataset));
        }

        public transient double compute(double dataset[])
        {
            return computeInPlace((double[])dataset.clone());
        }

        public transient double compute(long dataset[])
        {
            return computeInPlace(Quantiles.longsToDoubles(dataset));
        }

        public transient double compute(int dataset[])
        {
            return computeInPlace(Quantiles.intsToDoubles(dataset));
        }

        public transient double computeInPlace(double dataset[])
        {
            Preconditions.checkArgument(dataset.length > 0, "Cannot calculate quantiles of an empty dataset");
            if(Quantiles.containsNaN(dataset))
                return (0.0D / 0.0D);
            long numerator = (long)index * (long)(dataset.length - 1);
            int quotient = (int)LongMath.divide(numerator, scale, RoundingMode.DOWN);
            int remainder = (int)(numerator - (long)quotient * (long)scale);
            Quantiles.selectInPlace(quotient, dataset, 0, dataset.length - 1);
            if(remainder == 0)
            {
                return dataset[quotient];
            } else
            {
                Quantiles.selectInPlace(quotient + 1, dataset, quotient + 1, dataset.length - 1);
                return Quantiles.interpolate(dataset[quotient], dataset[quotient + 1], remainder, scale);
            }
        }

        private final int scale;
        private final int index;

        private ScaleAndIndex(int scale, int index)
        {
            Quantiles.checkIndex(index, scale);
            this.scale = scale;
            this.index = index;
        }

    }

    public static final class Scale
    {

        public ScaleAndIndex index(int index)
        {
            return new ScaleAndIndex(scale, index);
        }

        public transient ScaleAndIndexes indexes(int indexes[])
        {
            return new ScaleAndIndexes(scale, (int[])indexes.clone());
        }

        public ScaleAndIndexes indexes(Collection indexes)
        {
            return new ScaleAndIndexes(scale, Ints.toArray(indexes));
        }

        private final int scale;

        private Scale(int scale)
        {
            Preconditions.checkArgument(scale > 0, "Quantile scale must be positive");
            this.scale = scale;
        }

    }


    public Quantiles()
    {
    }

    public static ScaleAndIndex median()
    {
        return scale(2).index(1);
    }

    public static Scale quartiles()
    {
        return scale(4);
    }

    public static Scale percentiles()
    {
        return scale(100);
    }

    public static Scale scale(int scale)
    {
        return new Scale(scale);
    }

    private static transient boolean containsNaN(double dataset[])
    {
        double ad[] = dataset;
        int i = ad.length;
        for(int j = 0; j < i; j++)
        {
            double value = ad[j];
            if(Double.isNaN(value))
                return true;
        }

        return false;
    }

    private static double interpolate(double lower, double upper, double remainder, double scale)
    {
        if(lower == (-1.0D / 0.0D))
            return upper != (1.0D / 0.0D) ? (-1.0D / 0.0D) : (0.0D / 0.0D);
        if(upper == (1.0D / 0.0D))
            return (1.0D / 0.0D);
        else
            return lower + ((upper - lower) * remainder) / scale;
    }

    private static void checkIndex(int index, int scale)
    {
        if(index < 0 || index > scale)
            throw new IllegalArgumentException((new StringBuilder()).append("Quantile indexes must be between 0 and the scale, which is ").append(scale).toString());
        else
            return;
    }

    private static double[] longsToDoubles(long longs[])
    {
        int len = longs.length;
        double doubles[] = new double[len];
        for(int i = 0; i < len; i++)
            doubles[i] = longs[i];

        return doubles;
    }

    private static double[] intsToDoubles(int ints[])
    {
        int len = ints.length;
        double doubles[] = new double[len];
        for(int i = 0; i < len; i++)
            doubles[i] = ints[i];

        return doubles;
    }

    private static void selectInPlace(int required, double array[], int from, int to)
    {
        if(required == from)
        {
            int min = from;
            for(int index = from + 1; index <= to; index++)
                if(array[min] > array[index])
                    min = index;

            if(min != from)
                swap(array, min, from);
            return;
        }
        do
        {
            if(to <= from)
                break;
            int partitionPoint = partition(array, from, to);
            if(partitionPoint >= required)
                to = partitionPoint - 1;
            if(partitionPoint <= required)
                from = partitionPoint + 1;
        } while(true);
    }

    private static int partition(double array[], int from, int to)
    {
        movePivotToStartOfSlice(array, from, to);
        double pivot = array[from];
        int partitionPoint = to;
        for(int i = to; i > from; i--)
            if(array[i] > pivot)
            {
                swap(array, partitionPoint, i);
                partitionPoint--;
            }

        swap(array, from, partitionPoint);
        return partitionPoint;
    }

    private static void movePivotToStartOfSlice(double array[], int from, int to)
    {
        int mid = from + to >>> 1;
        boolean toLessThanMid = array[to] < array[mid];
        boolean midLessThanFrom = array[mid] < array[from];
        boolean toLessThanFrom = array[to] < array[from];
        if(toLessThanMid == midLessThanFrom)
            swap(array, mid, from);
        else
        if(toLessThanMid != toLessThanFrom)
            swap(array, from, to);
    }

    private static void selectAllInPlace(int allRequired[], int requiredFrom, int requiredTo, double array[], int from, int to)
    {
        int requiredChosen = chooseNextSelection(allRequired, requiredFrom, requiredTo, from, to);
        int required = allRequired[requiredChosen];
        selectInPlace(required, array, from, to);
        int requiredBelow;
        for(requiredBelow = requiredChosen - 1; requiredBelow >= requiredFrom && allRequired[requiredBelow] == required; requiredBelow--);
        if(requiredBelow >= requiredFrom)
            selectAllInPlace(allRequired, requiredFrom, requiredBelow, array, from, required - 1);
        int requiredAbove;
        for(requiredAbove = requiredChosen + 1; requiredAbove <= requiredTo && allRequired[requiredAbove] == required; requiredAbove++);
        if(requiredAbove <= requiredTo)
            selectAllInPlace(allRequired, requiredAbove, requiredTo, array, required + 1, to);
    }

    private static int chooseNextSelection(int allRequired[], int requiredFrom, int requiredTo, int from, int to)
    {
        if(requiredFrom == requiredTo)
            return requiredFrom;
        int centerFloor = from + to >>> 1;
        int low = requiredFrom;
        int high;
        for(high = requiredTo; high > low + 1;)
        {
            int mid = low + high >>> 1;
            if(allRequired[mid] > centerFloor)
                high = mid;
            else
            if(allRequired[mid] < centerFloor)
                low = mid;
            else
                return mid;
        }

        if((from + to) - allRequired[low] - allRequired[high] > 0)
            return high;
        else
            return low;
    }

    private static void swap(double array[], int i, int j)
    {
        double temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }







}
