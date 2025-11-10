// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeByteBufferInput.java

package com.esotericsoftware.kryo.unsafe;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.ByteBufferInput;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;
import sun.nio.ch.DirectBuffer;

// Referenced classes of package com.esotericsoftware.kryo.unsafe:
//            UnsafeUtil

public class UnsafeByteBufferInput extends ByteBufferInput
{

    public UnsafeByteBufferInput()
    {
    }

    public UnsafeByteBufferInput(int bufferSize)
    {
        super(bufferSize);
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(byte bytes[])
    {
        super(bytes);
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(byte bytes[], int offset, int count)
    {
        super(bytes, offset, count);
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(ByteBuffer buffer)
    {
        super(buffer);
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(long address, int size)
    {
        super(UnsafeUtil.newDirectBuffer(address, size));
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(InputStream inputStream)
    {
        super(inputStream);
        updateBufferAddress();
    }

    public UnsafeByteBufferInput(InputStream inputStream, int bufferSize)
    {
        super(inputStream, bufferSize);
        updateBufferAddress();
    }

    public void setBuffer(ByteBuffer buffer)
    {
        if(!(buffer instanceof DirectBuffer))
            throw new IllegalArgumentException("buffer must be direct.");
        if(buffer != byteBuffer)
            UnsafeUtil.dispose(byteBuffer);
        super.setBuffer(buffer);
        updateBufferAddress();
    }

    private void updateBufferAddress()
    {
        bufferAddress = ((DirectBuffer)byteBuffer).address();
    }

    private void setBufferPosition(Buffer buffer, int position)
    {
        buffer.position(position);
    }

    public int read()
        throws KryoException
    {
        if(optional(1) <= 0)
        {
            return -1;
        } else
        {
            int result = UnsafeUtil.unsafe.getByte(bufferAddress + (long)(position++)) & 0xff;
            setBufferPosition(byteBuffer, position);
            return result;
        }
    }

    public byte readByte()
        throws KryoException
    {
        if(position == limit)
            require(1);
        byte result = UnsafeUtil.unsafe.getByte(bufferAddress + (long)(position++));
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public int readByteUnsigned()
        throws KryoException
    {
        if(position == limit)
            require(1);
        int result = UnsafeUtil.unsafe.getByte(bufferAddress + (long)(position++)) & 0xff;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public int readInt()
        throws KryoException
    {
        require(4);
        int result = UnsafeUtil.unsafe.getInt(bufferAddress + (long)position);
        position += 4;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public long readLong()
        throws KryoException
    {
        require(8);
        long result = UnsafeUtil.unsafe.getLong(bufferAddress + (long)position);
        position += 8;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public float readFloat()
        throws KryoException
    {
        require(4);
        float result = UnsafeUtil.unsafe.getFloat(bufferAddress + (long)position);
        position += 4;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public double readDouble()
        throws KryoException
    {
        require(8);
        double result = UnsafeUtil.unsafe.getDouble(bufferAddress + (long)position);
        position += 8;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public short readShort()
        throws KryoException
    {
        require(2);
        short result = UnsafeUtil.unsafe.getShort(bufferAddress + (long)position);
        position += 2;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public char readChar()
        throws KryoException
    {
        require(2);
        char result = UnsafeUtil.unsafe.getChar(bufferAddress + (long)position);
        position += 2;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public boolean readBoolean()
        throws KryoException
    {
        if(position == limit)
            require(1);
        boolean result = UnsafeUtil.unsafe.getByte(bufferAddress + (long)(position++)) != 0;
        setBufferPosition(byteBuffer, position);
        return result;
    }

    public int[] readInts(int length)
        throws KryoException
    {
        int array[] = new int[length];
        readBytes(array, UnsafeUtil.intArrayBaseOffset, length << 2);
        return array;
    }

    public long[] readLongs(int length)
        throws KryoException
    {
        long array[] = new long[length];
        readBytes(array, UnsafeUtil.longArrayBaseOffset, length << 3);
        return array;
    }

    public float[] readFloats(int length)
        throws KryoException
    {
        float array[] = new float[length];
        readBytes(array, UnsafeUtil.floatArrayBaseOffset, length << 2);
        return array;
    }

    public double[] readDoubles(int length)
        throws KryoException
    {
        double array[] = new double[length];
        readBytes(array, UnsafeUtil.doubleArrayBaseOffset, length << 3);
        return array;
    }

    public short[] readShorts(int length)
        throws KryoException
    {
        short array[] = new short[length];
        readBytes(array, UnsafeUtil.shortArrayBaseOffset, length << 1);
        return array;
    }

    public char[] readChars(int length)
        throws KryoException
    {
        char array[] = new char[length];
        readBytes(array, UnsafeUtil.charArrayBaseOffset, length << 1);
        return array;
    }

    public boolean[] readBooleans(int length)
        throws KryoException
    {
        boolean array[] = new boolean[length];
        readBytes(array, UnsafeUtil.booleanArrayBaseOffset, length);
        return array;
    }

    public void readBytes(byte bytes[], int offset, int count)
        throws KryoException
    {
        readBytes(bytes, UnsafeUtil.byteArrayBaseOffset + (long)offset, count);
    }

    public void readBytes(Object to, long offset, int count)
        throws KryoException
    {
        int copyCount = Math.min(limit - position, count);
        do
        {
            UnsafeUtil.unsafe.copyMemory(null, bufferAddress + (long)position, to, offset, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count != 0)
            {
                offset += copyCount;
                copyCount = Math.min(count, capacity);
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
