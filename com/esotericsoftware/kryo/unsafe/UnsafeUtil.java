// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeUtil.java

package com.esotericsoftware.kryo.unsafe;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import java.lang.reflect.*;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;
import sun.nio.ch.DirectBuffer;

public class UnsafeUtil
{

    public UnsafeUtil()
    {
    }

    public static ByteBuffer newDirectBuffer(long address, int size)
    {
        if(directByteBufferConstructor == null)
            throw new UnsupportedOperationException("No direct ByteBuffer constructor is available.");
        try
        {
            return (ByteBuffer)directByteBufferConstructor.newInstance(new Object[] {
                Long.valueOf(address), Integer.valueOf(size)
            });
        }
        catch(Exception ex)
        {
            throw new KryoException((new StringBuilder()).append("Error creating a ByteBuffer at address: ").append(address).toString(), ex);
        }
    }

    public static boolean isNewDirectBufferAvailable()
    {
        return directByteBufferConstructor != null;
    }

    public static void dispose(ByteBuffer buffer)
    {
        if(!(buffer instanceof DirectBuffer))
            return;
        if(cleanerMethod != null)
            try
            {
                cleanMethod.invoke(cleanerMethod.invoke(buffer, new Object[0]), new Object[0]);
            }
            catch(Throwable throwable) { }
    }

    public static final Unsafe unsafe;
    public static final long byteArrayBaseOffset;
    public static final long floatArrayBaseOffset;
    public static final long doubleArrayBaseOffset;
    public static final long intArrayBaseOffset;
    public static final long longArrayBaseOffset;
    public static final long shortArrayBaseOffset;
    public static final long charArrayBaseOffset;
    public static final long booleanArrayBaseOffset;
    private static Constructor directByteBufferConstructor;
    private static Method cleanerMethod;
    private static Method cleanMethod;

    static 
    {
        Unsafe tempUnsafe = null;
        long tempByteArrayBaseOffset = 0L;
        long tempFloatArrayBaseOffset = 0L;
        long tempDoubleArrayBaseOffset = 0L;
        long tempIntArrayBaseOffset = 0L;
        long tempLongArrayBaseOffset = 0L;
        long tempShortArrayBaseOffset = 0L;
        long tempCharArrayBaseOffset = 0L;
        long tempBooleanArrayBaseOffset = 0L;
        try
        {
            if(!Util.isAndroid)
            {
                Field field = sun/misc/Unsafe.getDeclaredField("theUnsafe");
                field.setAccessible(true);
                tempUnsafe = (Unsafe)field.get(null);
                tempByteArrayBaseOffset = tempUnsafe.arrayBaseOffset([B);
                tempCharArrayBaseOffset = tempUnsafe.arrayBaseOffset([C);
                tempShortArrayBaseOffset = tempUnsafe.arrayBaseOffset([S);
                tempIntArrayBaseOffset = tempUnsafe.arrayBaseOffset([I);
                tempFloatArrayBaseOffset = tempUnsafe.arrayBaseOffset([F);
                tempLongArrayBaseOffset = tempUnsafe.arrayBaseOffset([J);
                tempDoubleArrayBaseOffset = tempUnsafe.arrayBaseOffset([D);
                tempBooleanArrayBaseOffset = tempUnsafe.arrayBaseOffset([Z);
            } else
            if(Log.DEBUG)
                Log.debug("kryo", "Unsafe is not available on Android.");
        }
        catch(Exception ex)
        {
            if(Log.DEBUG)
                Log.debug("kryo", "Unsafe is not available.", ex);
        }
        byteArrayBaseOffset = tempByteArrayBaseOffset;
        charArrayBaseOffset = tempCharArrayBaseOffset;
        shortArrayBaseOffset = tempShortArrayBaseOffset;
        intArrayBaseOffset = tempIntArrayBaseOffset;
        floatArrayBaseOffset = tempFloatArrayBaseOffset;
        longArrayBaseOffset = tempLongArrayBaseOffset;
        doubleArrayBaseOffset = tempDoubleArrayBaseOffset;
        booleanArrayBaseOffset = tempBooleanArrayBaseOffset;
        unsafe = tempUnsafe;
        ByteBuffer buffer = ByteBuffer.allocateDirect(1);
        try
        {
            directByteBufferConstructor = buffer.getClass().getDeclaredConstructor(new Class[] {
                Long.TYPE, Integer.TYPE
            });
            directByteBufferConstructor.setAccessible(true);
        }
        catch(Exception ex)
        {
            if(Log.DEBUG)
                Log.debug("kryo", "No direct ByteBuffer constructor is available.", ex);
            directByteBufferConstructor = null;
        }
        try
        {
            cleanerMethod = sun/nio/ch/DirectBuffer.getMethod("cleaner", new Class[0]);
            cleanerMethod.setAccessible(true);
            cleanMethod = cleanerMethod.getReturnType().getMethod("clean", new Class[0]);
        }
        catch(Exception ex)
        {
            if(Log.DEBUG)
                Log.debug("kryo", "No direct ByteBuffer clean method is available.", ex);
            cleanerMethod = null;
        }
    }
}
