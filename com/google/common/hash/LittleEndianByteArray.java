// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LittleEndianByteArray.java

package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.*;
import sun.misc.Unsafe;

final class LittleEndianByteArray
{
    private static abstract class JavaLittleEndianBytes extends Enum
        implements LittleEndianBytes
    {

        public static JavaLittleEndianBytes[] values()
        {
            return (JavaLittleEndianBytes[])$VALUES.clone();
        }

        public static JavaLittleEndianBytes valueOf(String name)
        {
            return (JavaLittleEndianBytes)Enum.valueOf(com/google/common/hash/LittleEndianByteArray$JavaLittleEndianBytes, name);
        }

        public static final JavaLittleEndianBytes INSTANCE;
        private static final JavaLittleEndianBytes $VALUES[];

        static 
        {
            INSTANCE = new JavaLittleEndianBytes("INSTANCE", 0) {

                public long getLongLittleEndian(byte source[], int offset)
                {
                    return Longs.fromBytes(source[offset + 7], source[offset + 6], source[offset + 5], source[offset + 4], source[offset + 3], source[offset + 2], source[offset + 1], source[offset]);
                }

                public void putLongLittleEndian(byte sink[], int offset, long value)
                {
                    long mask = 255L;
                    for(int i = 0; i < 8; i++)
                    {
                        sink[offset + i] = (byte)(int)((value & mask) >> i * 8);
                        mask <<= 8;
                    }

                }

            }
;
            $VALUES = (new JavaLittleEndianBytes[] {
                INSTANCE
            });
        }

        private JavaLittleEndianBytes(String s, int i)
        {
            super(s, i);
        }

    }

    private static abstract class UnsafeByteArray extends Enum
        implements LittleEndianBytes
    {

        public static UnsafeByteArray[] values()
        {
            return (UnsafeByteArray[])$VALUES.clone();
        }

        public static UnsafeByteArray valueOf(String name)
        {
            return (UnsafeByteArray)Enum.valueOf(com/google/common/hash/LittleEndianByteArray$UnsafeByteArray, name);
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

        public static final UnsafeByteArray UNSAFE_LITTLE_ENDIAN;
        public static final UnsafeByteArray UNSAFE_BIG_ENDIAN;
        private static final Unsafe theUnsafe;
        private static final int BYTE_ARRAY_BASE_OFFSET;
        private static final UnsafeByteArray $VALUES[];

        static 
        {
            UNSAFE_LITTLE_ENDIAN = new UnsafeByteArray("UNSAFE_LITTLE_ENDIAN", 0) {

                public long getLongLittleEndian(byte array[], int offset)
                {
                    return UnsafeByteArray.theUnsafe.getLong(array, (long)offset + (long)UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
                }

                public void putLongLittleEndian(byte array[], int offset, long value)
                {
                    UnsafeByteArray.theUnsafe.putLong(array, (long)offset + (long)UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, value);
                }

            }
;
            UNSAFE_BIG_ENDIAN = new UnsafeByteArray("UNSAFE_BIG_ENDIAN", 1) {

                public long getLongLittleEndian(byte array[], int offset)
                {
                    long bigEndian = UnsafeByteArray.theUnsafe.getLong(array, (long)offset + (long)UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
                    return Long.reverseBytes(bigEndian);
                }

                public void putLongLittleEndian(byte array[], int offset, long value)
                {
                    long littleEndianValue = Long.reverseBytes(value);
                    UnsafeByteArray.theUnsafe.putLong(array, (long)offset + (long)UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, littleEndianValue);
                }

            }
;
            $VALUES = (new UnsafeByteArray[] {
                UNSAFE_LITTLE_ENDIAN, UNSAFE_BIG_ENDIAN
            });
            theUnsafe = getUnsafe();
            BYTE_ARRAY_BASE_OFFSET = theUnsafe.arrayBaseOffset([B);
            if(theUnsafe.arrayIndexScale([B) != 1)
                throw new AssertionError();
        }



        private UnsafeByteArray(String s, int i)
        {
            super(s, i);
        }

    }

    private static interface LittleEndianBytes
    {

        public abstract long getLongLittleEndian(byte abyte0[], int i);

        public abstract void putLongLittleEndian(byte abyte0[], int i, long l);
    }


    static long load64(byte input[], int offset)
    {
        if(!$assertionsDisabled && input.length < offset + 8)
            throw new AssertionError();
        else
            return byteArray.getLongLittleEndian(input, offset);
    }

    static long load64Safely(byte input[], int offset, int length)
    {
        long result = 0L;
        int limit = Math.min(length, 8);
        for(int i = 0; i < limit; i++)
            result |= ((long)input[offset + i] & 255L) << i * 8;

        return result;
    }

    static void store64(byte sink[], int offset, long value)
    {
        if(!$assertionsDisabled && (offset < 0 || offset + 8 > sink.length))
        {
            throw new AssertionError();
        } else
        {
            byteArray.putLongLittleEndian(sink, offset, value);
            return;
        }
    }

    static int load32(byte source[], int offset)
    {
        return source[offset] & 0xff | (source[offset + 1] & 0xff) << 8 | (source[offset + 2] & 0xff) << 16 | (source[offset + 3] & 0xff) << 24;
    }

    static boolean usingUnsafe()
    {
        return byteArray instanceof UnsafeByteArray;
    }

    private LittleEndianByteArray()
    {
    }

    private static final LittleEndianBytes byteArray;
    static final boolean $assertionsDisabled = !com/google/common/hash/LittleEndianByteArray.desiredAssertionStatus();

    static 
    {
        LittleEndianBytes theGetter = JavaLittleEndianBytes.INSTANCE;
        try
        {
            String arch = System.getProperty("os.arch");
            if("amd64".equals(arch))
                theGetter = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? ((LittleEndianBytes) (UnsafeByteArray.UNSAFE_LITTLE_ENDIAN)) : ((LittleEndianBytes) (UnsafeByteArray.UNSAFE_BIG_ENDIAN));
        }
        catch(Throwable throwable) { }
        byteArray = theGetter;
    }
}
