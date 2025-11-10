// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteBufferWriter.java

package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

// Referenced classes of package com.google.protobuf:
//            UnsafeUtil

final class ByteBufferWriter
{

    private ByteBufferWriter()
    {
    }

    static void clearCachedBuffer()
    {
        BUFFER.set(null);
    }

    static void write(ByteBuffer buffer, OutputStream output)
        throws IOException
    {
        int initialPos = buffer.position();
        if(buffer.hasArray())
            output.write(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
        else
        if(!writeToChannel(buffer, output))
        {
            byte array[] = getOrCreateBuffer(buffer.remaining());
            int length;
            for(; buffer.hasRemaining(); output.write(array, 0, length))
            {
                length = Math.min(buffer.remaining(), array.length);
                buffer.get(array, 0, length);
            }

        }
        buffer.position(initialPos);
        break MISSING_BLOCK_LABEL_110;
        Exception exception;
        exception;
        buffer.position(initialPos);
        throw exception;
    }

    private static byte[] getOrCreateBuffer(int requestedSize)
    {
        requestedSize = Math.max(requestedSize, 1024);
        byte buffer[] = getBuffer();
        if(buffer == null || needToReallocate(requestedSize, buffer.length))
        {
            buffer = new byte[requestedSize];
            if(requestedSize <= 16384)
                setBuffer(buffer);
        }
        return buffer;
    }

    private static boolean needToReallocate(int requestedSize, int bufferLength)
    {
        return bufferLength < requestedSize && (float)bufferLength < (float)requestedSize * 0.5F;
    }

    private static byte[] getBuffer()
    {
        SoftReference sr = (SoftReference)BUFFER.get();
        return sr != null ? (byte[])sr.get() : null;
    }

    private static void setBuffer(byte value[])
    {
        BUFFER.set(new SoftReference(value));
    }

    private static boolean writeToChannel(ByteBuffer buffer, OutputStream output)
        throws IOException
    {
        if(CHANNEL_FIELD_OFFSET >= 0L && FILE_OUTPUT_STREAM_CLASS.isInstance(output))
        {
            WritableByteChannel channel = null;
            try
            {
                channel = (WritableByteChannel)UnsafeUtil.getObject(output, CHANNEL_FIELD_OFFSET);
            }
            catch(ClassCastException classcastexception) { }
            if(channel != null)
            {
                channel.write(buffer);
                return true;
            }
        }
        return false;
    }

    private static Class safeGetClass(String className)
    {
        try
        {
            return Class.forName(className);
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    private static long getChannelFieldOffset(Class clazz)
    {
        try
        {
            if(clazz != null && UnsafeUtil.hasUnsafeArrayOperations())
            {
                java.lang.reflect.Field field = clazz.getDeclaredField("channel");
                return UnsafeUtil.objectFieldOffset(field);
            }
        }
        catch(Throwable throwable) { }
        return -1L;
    }

    private static final int MIN_CACHED_BUFFER_SIZE = 1024;
    private static final int MAX_CACHED_BUFFER_SIZE = 16384;
    private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5F;
    private static final ThreadLocal BUFFER = new ThreadLocal();
    private static final Class FILE_OUTPUT_STREAM_CLASS;
    private static final long CHANNEL_FIELD_OFFSET;

    static 
    {
        FILE_OUTPUT_STREAM_CLASS = safeGetClass("java.io.FileOutputStream");
        CHANNEL_FIELD_OFFSET = getChannelFieldOffset(FILE_OUTPUT_STREAM_CLASS);
    }
}
