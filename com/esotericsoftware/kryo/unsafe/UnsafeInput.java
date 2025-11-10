// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeInput.java

package com.esotericsoftware.kryo.unsafe;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Input;
import java.io.InputStream;
import sun.misc.Unsafe;

// Referenced classes of package com.esotericsoftware.kryo.unsafe:
//            UnsafeUtil

public class UnsafeInput extends Input
{

    public UnsafeInput()
    {
    }

    public UnsafeInput(int bufferSize)
    {
        super(bufferSize);
    }

    public UnsafeInput(byte buffer[])
    {
        super(buffer);
    }

    public UnsafeInput(byte buffer[], int offset, int count)
    {
        super(buffer, offset, count);
    }

    public UnsafeInput(InputStream inputStream)
    {
        super(inputStream);
    }

    public UnsafeInput(InputStream inputStream, int bufferSize)
    {
        super(inputStream, bufferSize);
    }

    public int read()
        throws KryoException
    {
        if(optional(1) <= 0)
            return -1;
        else
            return UnsafeUtil.unsafe.getByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++)) & 0xff;
    }

    public byte readByte()
        throws KryoException
    {
        if(position == limit)
            require(1);
        return UnsafeUtil.unsafe.getByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++));
    }

    public int readByteUnsigned()
        throws KryoException
    {
        if(position == limit)
            require(1);
        return UnsafeUtil.unsafe.getByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++)) & 0xff;
    }

    public int readInt()
        throws KryoException
    {
        require(4);
        int result = UnsafeUtil.unsafe.getInt(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 4;
        return result;
    }

    public long readLong()
        throws KryoException
    {
        require(8);
        long result = UnsafeUtil.unsafe.getLong(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 8;
        return result;
    }

    public float readFloat()
        throws KryoException
    {
        require(4);
        float result = UnsafeUtil.unsafe.getFloat(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 4;
        return result;
    }

    public double readDouble()
        throws KryoException
    {
        require(8);
        double result = UnsafeUtil.unsafe.getDouble(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 8;
        return result;
    }

    public short readShort()
        throws KryoException
    {
        require(2);
        short result = UnsafeUtil.unsafe.getShort(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 2;
        return result;
    }

    public char readChar()
        throws KryoException
    {
        require(2);
        char result = UnsafeUtil.unsafe.getChar(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position);
        position += 2;
        return result;
    }

    public boolean readBoolean()
        throws KryoException
    {
        if(position == limit)
            require(1);
        boolean result = UnsafeUtil.unsafe.getByte(buffer, UnsafeUtil.byteArrayBaseOffset + (long)(position++)) != 0;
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
            UnsafeUtil.unsafe.copyMemory(buffer, UnsafeUtil.byteArrayBaseOffset + (long)position, to, offset, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count != 0)
            {
                offset += copyCount;
                copyCount = Math.min(count, capacity);
                require(copyCount);
            } else
            {
                return;
            }
        } while(true);
    }
}
