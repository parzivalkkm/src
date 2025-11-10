// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsignedBytes.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.*;
import java.util.Arrays;
import java.util.Comparator;
import sun.misc.Unsafe;

// Referenced classes of package com.google.common.primitives:
//            UnsignedLongs

public final class UnsignedBytes
{
    static class LexicographicalComparatorHolder
    {
        static final class UnsafeComparator extends Enum
            implements Comparator
        {

            public static UnsafeComparator[] values()
            {
                return (UnsafeComparator[])$VALUES.clone();
            }

            public static UnsafeComparator valueOf(String name)
            {
                return (UnsafeComparator)Enum.valueOf(com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator, name);
            }

            private static Unsafe getUnsafe()
            {
                try
                {
                    return Unsafe.getUnsafe();
                }
                catch(SecurityException securityexception) { }
                try
                {
                    return (Unsafe)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                        public Unsafe run()
                            throws Exception
                        {
                            Class k = sun/misc/Unsafe;
                            Field afield[] = k.getDeclaredFields();
                            int i = afield.length;
                            for(int j = 0; j < i; j++)
                            {
                                Field f = afield[j];
                                f.setAccessible(true);
                                Object x = f.get(null);
                                if(k.isInstance(x))
                                    return (Unsafe)k.cast(x);
                            }

                            throw new NoSuchFieldError("the Unsafe");
                        }

                        public volatile Object run()
                            throws Exception
                        {
                            return run();
                        }

                    }
);
                }
                catch(PrivilegedActionException e)
                {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            }

            public int compare(byte left[], byte right[])
            {
                int stride = 8;
                int minLength = Math.min(left.length, right.length);
                int strideLimit = minLength & -8;
                int i;
                for(i = 0; i < strideLimit; i += 8)
                {
                    long lw = theUnsafe.getLong(left, (long)BYTE_ARRAY_BASE_OFFSET + (long)i);
                    long rw = theUnsafe.getLong(right, (long)BYTE_ARRAY_BASE_OFFSET + (long)i);
                    if(lw != rw)
                        if(BIG_ENDIAN)
                        {
                            return UnsignedLongs.compare(lw, rw);
                        } else
                        {
                            int n = Long.numberOfTrailingZeros(lw ^ rw) & -8;
                            return (int)(lw >>> n & 255L) - (int)(rw >>> n & 255L);
                        }
                }

                for(; i < minLength; i++)
                {
                    int result = UnsignedBytes.compare(left[i], right[i]);
                    if(result != 0)
                        return result;
                }

                return left.length - right.length;
            }

            public String toString()
            {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((byte[])obj, (byte[])obj1);
            }

            public static final UnsafeComparator INSTANCE;
            static final boolean BIG_ENDIAN;
            static final Unsafe theUnsafe;
            static final int BYTE_ARRAY_BASE_OFFSET;
            private static final UnsafeComparator $VALUES[];

            static 
            {
                INSTANCE = new UnsafeComparator("INSTANCE", 0);
                $VALUES = (new UnsafeComparator[] {
                    INSTANCE
                });
                BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
                theUnsafe = getUnsafe();
                BYTE_ARRAY_BASE_OFFSET = theUnsafe.arrayBaseOffset([B);
                if(!"64".equals(System.getProperty("sun.arch.data.model")) || BYTE_ARRAY_BASE_OFFSET % 8 != 0 || theUnsafe.arrayIndexScale([B) != 1)
                    throw new Error();
            }

            private UnsafeComparator(String s, int i)
            {
                super(s, i);
            }
        }


        static Comparator getBestComparator()
        {
            try
            {
                Class theClass = Class.forName(UNSAFE_COMPARATOR_NAME);
                Comparator comparator = (Comparator)theClass.getEnumConstants()[0];
                return comparator;
            }
            catch(Throwable t)
            {
                return UnsignedBytes.lexicographicalComparatorJavaImpl();
            }
        }

        static final String UNSAFE_COMPARATOR_NAME = (new StringBuilder()).append(com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder.getName()).append("$UnsafeComparator").toString();
        static final Comparator BEST_COMPARATOR = getBestComparator();


        LexicographicalComparatorHolder()
        {
        }
    }


    private UnsignedBytes()
    {
    }

    public static int toInt(byte value)
    {
        return value & 0xff;
    }

    public static byte checkedCast(long value)
    {
        Preconditions.checkArgument(value >> 8 == 0L, "out of range: %s", value);
        return (byte)(int)value;
    }

    public static byte saturatedCast(long value)
    {
        if(value > (long)toInt((byte)-1))
            return -1;
        if(value < 0L)
            return 0;
        else
            return (byte)(int)value;
    }

    public static int compare(byte a, byte b)
    {
        return toInt(a) - toInt(b);
    }

    public static transient byte min(byte array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int min = toInt(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            int next = toInt(array[i]);
            if(next < min)
                min = next;
        }

        return (byte)min;
    }

    public static transient byte max(byte array[])
    {
        Preconditions.checkArgument(array.length > 0);
        int max = toInt(array[0]);
        for(int i = 1; i < array.length; i++)
        {
            int next = toInt(array[i]);
            if(next > max)
                max = next;
        }

        return (byte)max;
    }

    public static String toString(byte x)
    {
        return toString(x, 10);
    }

    public static String toString(byte x, int radix)
    {
        Preconditions.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        return Integer.toString(toInt(x), radix);
    }

    public static byte parseUnsignedByte(String string)
    {
        return parseUnsignedByte(string, 10);
    }

    public static byte parseUnsignedByte(String string, int radix)
    {
        int parse = Integer.parseInt((String)Preconditions.checkNotNull(string), radix);
        if(parse >> 8 == 0)
            return (byte)parse;
        else
            throw new NumberFormatException((new StringBuilder()).append("out of range: ").append(parse).toString());
    }

    public static transient String join(String separator, byte array[])
    {
        Preconditions.checkNotNull(separator);
        if(array.length == 0)
            return "";
        StringBuilder builder = new StringBuilder(array.length * (3 + separator.length()));
        builder.append(toInt(array[0]));
        for(int i = 1; i < array.length; i++)
            builder.append(separator).append(toString(array[i]));

        return builder.toString();
    }

    public static Comparator lexicographicalComparator()
    {
        return LexicographicalComparatorHolder.BEST_COMPARATOR;
    }

    static Comparator lexicographicalComparatorJavaImpl()
    {
        return LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
    }

    private static byte flip(byte b)
    {
        return (byte)(b ^ 0x80);
    }

    public static void sort(byte array[])
    {
        Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(byte array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] = flip(array[i]);

    }

    public static void sortDescending(byte array[])
    {
        Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(byte array[], int fromIndex, int toIndex)
    {
        Preconditions.checkNotNull(array);
        Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7f;

        Arrays.sort(array, fromIndex, toIndex);
        for(int i = fromIndex; i < toIndex; i++)
            array[i] ^= 0x7f;

    }

    public static final byte MAX_POWER_OF_TWO = -128;
    public static final byte MAX_VALUE = -1;
    private static final int UNSIGNED_MASK = 255;
}
