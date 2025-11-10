// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsignedLongs.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;

// Referenced classes of package com.google.common.primitives:
//            ParseRequest, Longs

public final class UnsignedLongs
{
    private static final class ParseOverflowDetection
    {

        static boolean overflowInParse(long current, int digit, int radix)
        {
            if(current >= 0L)
            {
                if(current < maxValueDivs[radix])
                    return false;
                if(current > maxValueDivs[radix])
                    return true;
                else
                    return digit > maxValueMods[radix];
            } else
            {
                return true;
            }
        }

        static final long maxValueDivs[];
        static final int maxValueMods[];
        static final int maxSafeDigits[];

        static 
        {
            maxValueDivs = new long[37];
            maxValueMods = new int[37];
            maxSafeDigits = new int[37];
            BigInteger overflow = new BigInteger("10000000000000000", 16);
            for(int i = 2; i <= 36; i++)
            {
                maxValueDivs[i] = UnsignedLongs.divide(-1L, i);
                maxValueMods[i] = (int)UnsignedLongs.remainder(-1L, i);
                maxSafeDigits[i] = overflow.toString(i).length() - 1;
            }

        }

        private ParseOverflowDetection()
        {
        }
    }

    static final class LexicographicalComparator extends Enum
        implements Comparator
    {

        public static LexicographicalComparator[] values()
        {
            return (LexicographicalComparator[])$VALUES.clone();
        }

        public static LexicographicalComparator valueOf(String name)
        {
            return (LexicographicalComparator)Enum.valueOf(com/google/common/primitives/UnsignedLongs$LexicographicalComparator, name);
        }

        public int compare(long left[], long right[])
        {
            int minLength = Math.min(left.length, right.length);
            for(int i = 0; i < minLength; i++)
                if(left[i] != right[i])
                    return UnsignedLongs.compare(left[i], right[i]);

            return left.length - right.length;
        }

        public String toString()
        {
            return "UnsignedLongs.lexicographicalComparator()";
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


    private UnsignedLongs()
    {
    }

    private static long flip(long a)
    {
        return a ^ 0x8000000000000000L;
    }

    public static int compare(long a, long b)
    {
        return Longs.compare(flip(a), flip(b));
    }

    public static transient long min(long array[])
    {
        Preconditions.checkArgument(array.length > 0);
        long min = flip(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            long next = flip(array[i]);
            if(next < min)
                min = next;
        }

        return flip(min);
    }

    public static transient long max(long array[])
    {
        Preconditions.checkArgument(array.length > 0);
        long max = flip(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            long next = flip(array[i]);
            if(next > max)
                max = next;
        }

        return flip(max);
    }

    public static transient String join(String separator, long array[])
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

    public static void sort(long array[])
    {
        Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(long array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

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
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7fffffffffffffffL;

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7fffffffffffffffL;

    }

    public static long divide(long dividend, long divisor)
    {
        if(divisor < 0L)
            return compare(dividend, divisor) >= 0 ? 1L : 0L;
        if(dividend >= 0L)
        {
            return dividend / divisor;
        } else
        {
            long quotient = (dividend >>> 1) / divisor << 1;
            long rem = dividend - quotient * divisor;
            return quotient + (long)(compare(rem, divisor) < 0 ? 0 : 1);
        }
    }

    public static long remainder(long dividend, long divisor)
    {
        if(divisor < 0L)
            if(compare(dividend, divisor) < 0)
                return dividend;
            else
                return dividend - divisor;
        if(dividend >= 0L)
        {
            return dividend % divisor;
        } else
        {
            long quotient = (dividend >>> 1) / divisor << 1;
            long rem = dividend - quotient * divisor;
            return rem - (compare(rem, divisor) < 0 ? 0L : divisor);
        }
    }

    public static long parseUnsignedLong(String string)
    {
        return parseUnsignedLong(string, 10);
    }

    public static long parseUnsignedLong(String string, int radix)
    {
        Preconditions.checkNotNull(string);
        if(string.length() == 0)
            throw new NumberFormatException("empty string");
        if(radix < 2 || radix > 36)
            throw new NumberFormatException((new StringBuilder()).append("illegal radix: ").append(radix).toString());
        int maxSafePos = ParseOverflowDetection.maxSafeDigits[radix] - 1;
        long value = 0L;
        for(int pos = 0; pos < string.length(); pos++)
        {
            int digit = Character.digit(string.charAt(pos), radix);
            if(digit == -1)
                throw new NumberFormatException(string);
            if(pos > maxSafePos && ParseOverflowDetection.overflowInParse(value, digit, radix))
                throw new NumberFormatException((new StringBuilder()).append("Too large for unsigned long: ").append(string).toString());
            value = value * (long)radix + (long)digit;
        }

        return value;
    }

    public static long decode(String stringValue)
    {
        ParseRequest request = ParseRequest.fromString(stringValue);
        try
        {
            return parseUnsignedLong(request.rawValue, request.radix);
        }
        catch(NumberFormatException e)
        {
            NumberFormatException decodeException = new NumberFormatException((new StringBuilder()).append("Error parsing value: ").append(stringValue).toString());
            decodeException.initCause(e);
            throw decodeException;
        }
    }

    public static String toString(long x)
    {
        return toString(x, 10);
    }

    public static String toString(long x, int radix)
    {
        Preconditions.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        if(x == 0L)
            return "0";
        if(x > 0L)
            return Long.toString(x, radix);
        char buf[] = new char[64];
        int i = buf.length;
        if((radix & radix - 1) == 0)
        {
            int shift = Integer.numberOfTrailingZeros(radix);
            int mask = radix - 1;
            do
            {
                buf[--i] = Character.forDigit((int)x & mask, radix);
                x >>>= shift;
            } while(x != 0L);
        } else
        {
            long quotient;
            if((radix & 1) == 0)
                quotient = (x >>> 1) / (long)(radix >>> 1);
            else
                quotient = divide(x, radix);
            long rem = x - quotient * (long)radix;
            buf[--i] = Character.forDigit((int)rem, radix);
            for(x = quotient; x > 0L; x /= radix)
                buf[--i] = Character.forDigit((int)(x % (long)radix), radix);

        }
        return new String(buf, i, buf.length - i);
    }

    public static final long MAX_VALUE = -1L;
}
