// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeOutput.java

package com.esotericsoftware.kryo.unsafe;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Output;
import java.io.OutputStream;
import sun.misc.Unsafe;

// Referenced classes of package com.esotericsoftware.kryo.unsafe:
//            UnsafeUtil

public class UnsafeOutput extends Output
{

    public UnsafeOutput()
    {
    }

    public UnsafeOutput(int bufferSize)
    {
        this(bufferSize, bufferSize);
    }

    public UnsafeOutput(int bufferSize, int maxBufferSize)
    {
        super(bufferSize, maxBufferSize);
    }

    public UnsafeOutput(byte buffer[])
    {
        this(buffer, buffer.length);
    }

    public UnsafeOutput(byte buffer[], int maxBufferSize)
    {
        super(buffer, maxBufferSize);
    }

    public UnsafeOutput(OutputStream outputStream)
    {
        super(outputStream);
    }

    public UnsafeOutput(OutputStream outputStream, int bufferSize)
    {
        super(outputStream, bufferSize);
    }

    public void write(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++), (byte)value);
    }

    public void writeByte(byte value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++), value);
    }

    public void writeByte(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++), (byte)value);
    }

    public void writeInt(int value)
        throws KryoException
    {
        require(4);
        UnsafeUtil.unsafe.putInt(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, value);
        position += 4;
    }

    public void writeLong(long value)
        throws KryoException
    {
        require(8);
        UnsafeUtil.unsafe.putLong(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, value);
        position += 8;
    }

    public void writeFloat(float value)
        throws KryoException
    {
        require(4);
        UnsafeUtil.unsafe.putFloat(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, value);
        position += 4;
    }

    public void writeDouble(double value)
        throws KryoException
    {
        require(8);
        UnsafeUtil.unsafe.putDouble(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, value);
        position += 8;
    }

    public void writeShort(int value)
        throws KryoException
    {
        require(2);
        UnsafeUtil.unsafe.putShort(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, (short)value);
        position += 2;
    }

    public void writeChar(char value)
        throws KryoException
    {
        require(2);
        UnsafeUtil.unsafe.putChar(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, value);
        position += 2;
    }

    public void writeBoolean(boolean value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++), ((byte)(value ? 1 : 0)));
    }

    public void writeInts(int array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.intArrayBaseOffset, array.length << 2);
    }

    public void writeLongs(long array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.longArrayBaseOffset, array.length << 3);
    }

    public void writeFloats(float array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.floatArrayBaseOffset, array.length << 2);
    }

    public void writeDoubles(double array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.doubleArrayBaseOffset, array.length << 3);
    }

    public void writeShorts(short array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.shortArrayBaseOffset, array.length << 1);
    }

    public void writeChars(char array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.charArrayBaseOffset, array.length << 1);
    }

    public void writeBooleans(boolean array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.booleanArrayBaseOffset, array.length);
    }

    public void writeBytes(byte array[], int offset, int count)
        throws KryoException
    {
        writeBytes(array, UnsafeUtil.byteArrayBaseOffset + (long)offset, count);
    }

    public void writeBytes(Object from, long offset, int count)
        throws KryoException
    {
        int copyCount = Math.min(capacity - position, count);
        do
        {
            UnsafeUtil.unsafe.copyMemory(from, offset, buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count != 0)
            {
                offset += copyCount;
                copyCount = Math.min(capacity, count);
                require(copyCount);
            } else
            {
                return;
            }
        } while(true);
    }
}
