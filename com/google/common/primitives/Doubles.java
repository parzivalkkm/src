// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Doubles.java

package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Doubles
{
    private static class DoubleArrayAsList extends AbstractList
        implements RandomAccess, Serializable
    {

        public int size()
        {
            return end - start;
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Double get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Double.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Double) && Doubles.indexOf(array, ((Double)target).doubleValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Double)
            {
                int i = Doubles.indexOf(array, ((Double)target).doubleValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Double)
            {
                int i = Doubles.lastIndexOf(array, ((Double)target).doubleValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Double set(int index, Double element)
        {
            Preconditions.checkElementIndex(index, size());
            double oldValue = array[start + index];
            array[start + index] = ((Double)Preconditions.checkNotNull(element)).doubleValue();
            return Double.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new DoubleArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof DoubleArrayAsList)
            {
                DoubleArrayAsList that = (DoubleArrayAsList)object;
                int size = size();
                if(that.size() != size)
                    return false;
                for(int i = 0; i < size; i++)
                    if(array[start + i] != that.array[that.start + i])
                        return false;

                return true;
            } else
            {
                return super.equals(object);
            }
        }

        public int hashCode()
        {
            int result = 1;
            for(int i = start; i < end; i++)
                result = 31 * result + Doubles.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 12);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        double[] toDoubleArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Double)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final double array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        DoubleArrayAsList(double array[])
        {
            this(array, 0, array.length);
        }

        DoubleArrayAsList(double array[], int start, int end)
        {
            this.array = array;
            this.start = start;
            this.end = end;
        }
    }

    private static final class LexicographicalComparator extends Enum
        implements Comparator
    {

        public static LexicographicalComparator[] values()
        {
            return (LexicographicalComparator[])$VALUES.clone();
        }

        public static LexicographicalComparator valueOf(String name)
        {
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Doubles$LexicographicalComparator, name);
        }

        public int compare(double left[], double right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Double.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Doubles.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((double[])obj, (double[])obj1);
        }

        public static final LexicographicalComparator INSTANCE;
        private static final LexicographicalComparator $VALUES[];

        static 
        {
            INSTANCE = new LexicographicalComparator("INSTANCE", 0);
            $VALUES = (new LexicographicalComparator[] {
                INSTANCE
            });
        }

        private LexicographicalComparator(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class DoubleConverter extends Converter
        implements Serializable
    {

        protected Double doForward(String value)
        {
            return Double.valueOf(value);
        }

        protected String doBackward(Double value)
        {
            return value.toString();
        }

        public String toString()
        {
            return "Doubles.stringConverter()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Double)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        static final DoubleConverter INSTANCE = new DoubleConverter();
        private static final long serialVersionUID = 1L;


        private DoubleConverter()
        {
        }
    }


    private Doubles()
    {
    }

    public static int hashCode(double value)
    {
        return Double.valueOf(value).hashCode();
    }

    public static int compare(double a, double b)
    {
        return Double.compare(a, b);
    }

    public static boolean isFinite(double value)
    {
        return (-1.0D / 0.0D) < value && value < (1.0D / 0.0D);
    }

    public static boolean contains(double array[], double target)
    {
        double ad[] = array;
        int i = ad.length;
        for(int j = 0; j < i; j++)
        {
            double value = ad[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(double array[], double target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(double array[], double target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(double array[], double target[])
    {
        Preconditions.checkNotNull(array, "array");
        Preconditions.checkNotNull(target, "target");
        if(target.length == 0)
            return 0;
        int i = 0;
label0:
        do
        {
label1:
            {
                if(i >= (array.length - target.length) + 1)
                    break label0;
                for(int j = 0; j < target.length; j++)
                    if(array[i + j] != target[j])
                        break label1;

                return i;
            }
            i++;
        } while(true);
        return -1;
    }

    public static int lastIndexOf(double array[], double target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(double array[], double target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient double min(double array[])
    {
        Preconditions.checkArgument(array.length > 0);
        double min = array[0];
        for(int i = 1; i < array.length; i++)
            min = Math.min(min, array[i]);

        return min;
    }

    public static transient double max(double array[])
    {
        Preconditions.checkArgument(array.length > 0);
        double max = array[0];
        for(int i = 1; i < array.length; i++)
            max = Math.max(max, array[i]);

        return max;
    }

    public static double constrainToRange(double value, double min, double max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", Double.valueOf(min), Double.valueOf(max));
        return Math.min(Math.max(value, min), max);
    }

    public static transient double[] concat(double arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            double array[] = obj[i];
            length += array.length;
        }

        double result[] = new double[length];
        pos = 0;
        double ad[][] = arrays;
        int j = ad.length;
        for(int k = 0; k < j; k++)
        {
            double array[] = ad[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static Converter stringConverter()
    {
        return DoubleConverter.INSTANCE;
    }

    public static double[] ensureCapacity(double array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, double array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 12);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sortDescending(double array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(double array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(double array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(double array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            double tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static double[] toArray(Collection collection)
    {
        if(collection instanceof DoubleArrayAsList)
            return ((DoubleArrayAsList)collection).toDoubleArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        double array[] = new double[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).doubleValue();

        return array;
    }

    public static transient List asList(double backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new DoubleArrayAsList(backingArray);
    }

    private static Pattern fpPattern()
    {
        String decimal = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)";
        String completeDec = (new StringBuilder()).append(decimal).append("(?:[eE][+-]?\\d+#)?[fFdD]?").toString();
        String hex = "(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)";
        String completeHex = (new StringBuilder()).append("0[xX]").append(hex).append("[pP][+-]?\\d+#[fFdD]?").toString();
        String fpPattern = (new StringBuilder()).append("[+-]?(?:NaN|Infinity|").append(completeDec).append("|").append(completeHex).append(")").toString();
        fpPattern = fpPattern.replace("#", "+");
        return Pattern.compile(fpPattern);
    }

    public static Double tryParse(String string)
    {
        if(FLOATING_POINT_PATTERN.matcher(string).matches())
            try
            {
                return Double.valueOf(Double.parseDouble(string));
            }
            catch(NumberFormatException numberformatexception) { }
        return null;
    }

    public static final int BYTES = 8;
    static final Pattern FLOATING_POINT_PATTERN = fpPattern();



}
