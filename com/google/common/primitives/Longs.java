// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Longs.java

package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

public final class Longs
{
    private static class LongArrayAsList extends AbstractList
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

        public Long get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Long.valueOf(array[start + index]);
        }

        public boolean contains(Object target)
        {
            return (target instanceof Long) && Longs.indexOf(array, ((Long)target).longValue(), start, end) != -1;
        }

        public int indexOf(Object target)
        {
            if(target instanceof Long)
            {
                int i = Longs.indexOf(array, ((Long)target).longValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public int lastIndexOf(Object target)
        {
            if(target instanceof Long)
            {
                int i = Longs.lastIndexOf(array, ((Long)target).longValue(), start, end);
                if(i >= 0)
                    return i - start;
            }
            return -1;
        }

        public Long set(int index, Long element)
        {
            Preconditions.checkElementIndex(index, size());
            long oldValue = array[start + index];
            array[start + index] = ((Long)Preconditions.checkNotNull(element)).longValue();
            return Long.valueOf(oldValue);
        }

        public List subList(int fromIndex, int toIndex)
        {
            int size = size();
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if(fromIndex == toIndex)
                return Collections.emptyList();
            else
                return new LongArrayAsList(array, start + fromIndex, start + toIndex);
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof LongArrayAsList)
            {
                LongArrayAsList that = (LongArrayAsList)object;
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
                result = 31 * result + Longs.hashCode(array[i]);

            return result;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder(size() * 10);
            builder.append('[').append(array[start]);
            for(int i = start + 1; i < end; i++)
                builder.append(", ").append(array[i]);

            return builder.append(']').toString();
        }

        long[] toLongArray()
        {
            return Arrays.copyOfRange(array, start, end);
        }

        public volatile Object set(int i, Object obj)
        {
            return set(i, (Long)obj);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final long array[];
        final int start;
        final int end;
        private static final long serialVersionUID = 0L;

        LongArrayAsList(long array[])
        {
            this(array, 0, array.length);
        }

        LongArrayAsList(long array[], int start, int end)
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
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/Longs$LexicographicalComparator, name);
        }

        public int compare(long left[], long right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
            {
                int result = Longs.compare(left[i], right[i]);
                if(result != 0)
                    return result;
            }

            return left.length - right.length;
        }

        public String toString()
        {
            return "Longs.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((long[])obj, (long[])obj1);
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

    private static final class LongConverter extends Converter
        implements Serializable
    {

        protected Long doForward(String value)
        {
            return Long.decode(value);
        }

        protected String doBackward(Long value)
        {
            return value.toString();
        }

        public String toString()
        {
            return "Longs.stringConverter()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Long)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        static final LongConverter INSTANCE = new LongConverter();
        private static final long serialVersionUID = 1L;


        private LongConverter()
        {
        }
    }

    static final class AsciiDigits
    {

        static int digit(char c)
        {
            return c >= '\200' ? -1 : asciiDigits[c];
        }

        private static final byte asciiDigits[];

        static 
        {
            byte result[] = new byte[128];
            Arrays.fill(result, (byte)-1);
            for(int i = 0; i <= 9; i++)
                result[48 + i] = (byte)i;

            for(int i = 0; i <= 26; i++)
            {
                result[65 + i] = (byte)(10 + i);
                result[97 + i] = (byte)(10 + i);
            }

            asciiDigits = result;
        }

        private AsciiDigits()
        {
        }
    }


    private Longs()
    {
    }

    public static int hashCode(long value)
    {
        return (int)(value ^ value >>> 32);
    }

    public static int compare(long a, long b)
    {
        return a >= b ? ((int) (a <= b ? 0 : 1)) : -1;
    }

    public static boolean contains(long array[], long target)
    {
        long al[] = array;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long value = al[j];
            if(value == target)
                return true;
        }

        return false;
    }

    public static int indexOf(long array[], long target)
    {
        return indexOf(array, target, 0, array.length);
    }

    private static int indexOf(long array[], long target, int start, int end)
    {
        for(int i = start; i < end; i++)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static int indexOf(long array[], long target[])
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

    public static int lastIndexOf(long array[], long target)
    {
        return lastIndexOf(array, target, 0, array.length);
    }

    private static int lastIndexOf(long array[], long target, int start, int end)
    {
        for(int i = end - 1; i >= start; i--)
            if(array[i] == target)
                return i;

        return -1;
    }

    public static transient long min(long array[])
    {
        Preconditions.checkArgument(array.length > 0);
        long min = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] < min)
                min = array[i];

        return min;
    }

    public static transient long max(long array[])
    {
        Preconditions.checkArgument(array.length > 0);
        long max = array[0];
        for(int i = 1; i < array.length; i++)
            if(array[i] > max)
                max = array[i];

        return max;
    }

    public static long constrainToRange(long value, long min, long max)
    {
        Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static transient long[] concat(long arrays[][])
    {
        int length = 0;
        Object obj = arrays;
        int pos = obj.length;
        for(int i = 0; i < pos; i++)
        {
            long array[] = obj[i];
            length += array.length;
        }

        long result[] = new long[length];
        pos = 0;
        long al[][] = arrays;
        int j = al.length;
        for(int k = 0; k < j; k++)
        {
            long array[] = al[k];
            System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }

        return result;
    }

    public static byte[] toByteArray(long value)
    {
        byte result[] = new byte[8];
        for(int i = 7; i >= 0; i--)
        {
            result[i] = (byte)(int)(value & 255L);
            value >>= 8;
        }

        return result;
    }

    public static long fromByteArray(byte bytes[])
    {
        Preconditions.checkArgument(bytes.length >= 8, "array too small: %s < %s", bytes.length, 8);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3], bytes[4], bytes[5], bytes[6], bytes[7]);
    }

    public static long fromBytes(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8)
    {
        return ((long)b1 & 255L) << 56 | ((long)b2 & 255L) << 48 | ((long)b3 & 255L) << 40 | ((long)b4 & 255L) << 32 | ((long)b5 & 255L) << 24 | ((long)b6 & 255L) << 16 | ((long)b7 & 255L) << 8 | (long)b8 & 255L;
    }

    public static Long tryParse(String string)
    {
        return tryParse(string, 10);
    }

    public static Long tryParse(String string, int radix)
    {
        if(((String)Preconditions.checkNotNull(string)).isEmpty())
            return null;
        if(radix < 2 || radix > 36)
            throw new IllegalArgumentException((new StringBuilder()).append("radix must be between MIN_RADIX and MAX_RADIX but was ").append(radix).toString());
        boolean negative = string.charAt(0) == '-';
        int index = negative ? 1 : 0;
        if(index == string.length())
            return null;
        int digit = AsciiDigits.digit(string.charAt(index++));
        if(digit < 0 || digit >= radix)
            return null;
        long accum = -digit;
        long cap = 0x8000000000000000L / (long)radix;
        while(index < string.length()) 
        {
            digit = AsciiDigits.digit(string.charAt(index++));
            if(digit < 0 || digit >= radix || accum < cap)
                return null;
            accum *= radix;
            if(accum < 0x8000000000000000L + (long)digit)
                return null;
            accum -= digit;
        }
        if(negative)
            return Long.valueOf(accum);
        if(accum == 0x8000000000000000L)
            return null;
        else
            return Long.valueOf(-accum);
    }

    public static Converter stringConverter()
    {
        return LongConverter.INSTANCE;
    }

    public static long[] ensureCapacity(long array[], int minLength, int padding)
    {
        Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length >= minLength ? array : Arrays.copyOf(array, minLength + padding);
    }

    public static transient String join(String separator, long array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 10);
        builder.append(array[0]);
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(array[i]);

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sortDescending(long array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(long array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(long array[])
    {
        Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(long array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for(int j = toIndex - 1; i < j; j--)
        {
            long tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }

    }

    public static long[] toArray(Collection collection)
    {
        if(collection instanceof LongArrayAsList)
            return ((LongArrayAsList)collection).toLongArray();
        Object boxedArray[] = collection.toArray();
        int len = boxedArray.length;
        long array[] = new long[len];
        for(int i = 0; i < len; i++)
            array[i] = ((Number)Preconditions.checkNotNull(boxedArray[i])).longValue();

        return array;
    }

    public static transient List asList(long backingArray[])
    {
        if(backingArray.length == 0)
            return Collections.emptyList();
        else
            return new LongArrayAsList(backingArray);
    }

    public static final int BYTES = 8;
    public static final long MAX_POWER_OF_TWO = 0x4000000000000000L;


}
