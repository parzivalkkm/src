// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsignedInts.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Comparator;

// Referenced classes of package com.google.common.primitives:
//            ParseRequest, Ints

public final class UnsignedInts
{
    static final class LexicographicalComparator extends Enum
        implements Comparator
    {

        public static LexicographicalComparator[] values()
        {
            return (LexicographicalComparator[])$VALUES.clone();
        }

        public static LexicographicalComparator valueOf(String name)
        {
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/UnsignedInts$LexicographicalComparator, name);
        }

        public int compare(int left[], int right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
                if(left[i] != right[i])
                    return UnsignedInts.compare(left[i], right[i]);

            return left.length - right.length;
        }

        public String toString()
        {
            return "UnsignedInts.lexicographicalComparator()";
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((int[])obj, (int[])obj1);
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


    private UnsignedInts()
    {
    }

    static int flip(int value)
    {
        return value ^ 0x80000000;
    }

    public static int compare(int a, int b)
    {
        return Ints.compare(flip(a), flip(b));
    }

    public static long toLong(int value)
    {
        return (long)value & 0xffffffffL;
    }

    public static int checkedCast(long value)
    {
        Preconditions.checkArgument(value >> 32 == 0L, "out of range: %s", value);
        return (int)value;
    }

    public static int saturatedCast(long value)
    {
        if(value <= 0L)
            return 0;
        if(value >= 0x100000000L)
            return -1;
        else
            return (int)value;
    }

    public static transient int min(int array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int min = flip(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            int next = flip(array[i]);
            if(next < min)
                min = next;
        }

        return flip(min);
    }

    public static transient int max(int array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int max = flip(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            int next = flip(array[i]);
            if(next > max)
                max = next;
        }

        return flip(max);
    }

    public static transient String join(String separator, int array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * 5);
        builder.append(toString(array[0]));
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(toString(array[i]));

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparator.INSTANCE;
    }

    public static void sort(int array[])
    {
        Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(int array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

    }

    public static void sortDescending(int array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(int array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7fffffff;

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7fffffff;

    }

    public static int divide(int dividend, int divisor)
    {
        return (int)(toLong(dividend) / toLong(divisor));
    }

    public static int remainder(int dividend, int divisor)
    {
        return (int)(toLong(dividend) % toLong(divisor));
    }

    public static int decode(String stringValue)
    {
        ParseRequest request = ParseRequest.fromString(stringValue);
        try
        {
            return parseUnsignedInt(request.rawValue, request.radix);
        }
        catch(NumberFormatException e)
        {
            NumberFormatException decodeException = new NumberFormatException((new StringBuilder()).append("Error parsing value: ").append(stringValue).toString());
            decodeException.initCause(e);
            throw decodeException;
        }
    }

    public static int parseUnsignedInt(String s)
    {
        return parseUnsignedInt(s, 10);
    }

    public static int parseUnsignedInt(String string, int radix)
    {
        Preconditions.checkNotNull(string);
        long result = Long.parseLong(string, radix);
        if((result & 0xffffffffL) != result)
            throw new NumberFormatException((new StringBuilder()).append("Input ").append(string).append(" in base ").append(radix).append(" is not in the range of an unsigned integer").toString());
        else
            return (int)result;
    }

    public static String toString(int x)
    {
        return toString(x, 10);
    }

    public static String toString(int x, int radix)
    {
        long asLong = (long)x & 0xffffffffL;
        return Long.toString(asLong, radix);
    }

    static final long INT_MASK = 0xffffffffL;
}
