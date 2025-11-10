// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeByteBufferOutput.java

package com.esotericsoftware.kryo.unsafe;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.ByteBufferOutput;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;
import sun.nio.ch.DirectBuffer;

// Referenced classes of package com.esotericsoftware.kryo.unsafe:
//            UnsafeUtil

public class UnsafeByteBufferOutput extends ByteBufferOutput
{

    public UnsafeByteBufferOutput()
    {
    }

    public UnsafeByteBufferOutput(int bufferSize)
    {
        super(bufferSize);
        updateBufferAddress();
    }

    public UnsafeByteBufferOutput(int bufferSize, int maxBufferSize)
    {
        super(bufferSize, maxBufferSize);
        updateBufferAddress();
    }

    public UnsafeByteBufferOutput(OutputStream outputStream)
    {
        super(outputStream);
        updateBufferAddress();
    }

    public UnsafeByteBufferOutput(OutputStream outputStream, int bufferSize)
    {
        super(outputStream, bufferSize);
        updateBufferAddress();
    }

    public UnsafeByteBufferOutput(long address, int size)
    {
        super(UnsafeUtil.newDirectBuffer(address, size));
        updateBufferAddress();
    }

    public void setBuffer(ByteBuffer buffer, int maxBufferSize)
    {
        if(!(buffer instanceof DirectBuffer))
            throw new IllegalArgumentException("buffer must be direct.");
        if(buffer != byteBuffer)
            UnsafeUtil.dispose(byteBuffer);
        super.setBuffer(buffer, maxBufferSize);
        updateBufferAddress();
    }

    private void updateBufferAddress()
    {
        bufferAddress = ((DirectBuffer)byteBuffer).address();
    }

    protected boolean require(int required)
        throws KryoException
    {
        ByteBuffer oldBuffer = byteBuffer;
        boolean result = super.require(required);
        if(byteBuffer != oldBuffer)
        {
            UnsafeUtil.dispose(oldBuffer);
            updateBufferAddress();
        }
        return result;
    }

    public void dispose()
    {
        UnsafeUtil.dispose(byteBuffer);
        byteBuffer = null;
        bufferAddress = 0L;
    }

    private void setBufferPosition(Buffer buffer, int position)
    {
        buffer.position(position);
    }

    public void write(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(bufferAddress + (long)(position++), (byte)value);
        setBufferPosition(byteBuffer, position);
    }

    public void writeByte(byte value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(bufferAddress + (long)(position++), value);
        setBufferPosition(byteBuffer, position);
    }

    public void writeByte(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(bufferAddress + (long)(position++), (byte)value);
        setBufferPosition(byteBuffer, position);
    }

    public void writeInt(int value)
        throws KryoException
    {
        require(4);
        UnsafeUtil.unsafe.putInt(bufferAddress + (long)position, value);
        position += 4;
        setBufferPosition(byteBuffer, position);
    }

    public void writeLong(long value)
        throws KryoException
    {
        require(8);
        UnsafeUtil.unsafe.putLong(bufferAddress + (long)position, value);
        position += 8;
        setBufferPosition(byteBuffer, position);
    }

    public void writeFloat(float value)
        throws KryoException
    {
        require(4);
        UnsafeUtil.unsafe.putFloat(bufferAddress + (long)position, value);
        position += 4;
        setBufferPosition(byteBuffer, position);
    }

    public void writeDouble(double value)
        throws KryoException
    {
        require(8);
        UnsafeUtil.unsafe.putDouble(bufferAddress + (long)position, value);
        position += 8;
        setBufferPosition(byteBuffer, position);
    }

    public void writeShort(int value)
        throws KryoException
    {
        require(2);
        UnsafeUtil.unsafe.putShort(bufferAddress + (long)position, (short)value);
        position += 2;
        setBufferPosition(byteBuffer, position);
    }

    public void writeChar(char value)
        throws KryoException
    {
        require(2);
        UnsafeUtil.unsafe.putChar(bufferAddress + (long)position, value);
        position += 2;
        setBufferPosition(byteBuffer, position);
    }

    public void writeBoolean(boolean value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        UnsafeUtil.unsafe.putByte(bufferAddress + (long)(position++), ((byte)(value ? 1 : 0)));
        setBufferPosition(byteBuffer, position);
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
            UnsafeUtil.unsafe.copyMemory(from, offset, null, bufferAddress + (long)position, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count != 0)
            {
                offset += copyCount;
                copyCount = Math.min(capacity, count);
                require(copyCount);
            } else
            {
                setBufferPosition(byteBuffer, position);
                return;
            }
        } while(true);
    }

    private long bufferAddress;
}
