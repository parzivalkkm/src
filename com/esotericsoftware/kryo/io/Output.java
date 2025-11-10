// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Output.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Pool;
import com.esotericsoftware.kryo.util.Util;
import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            KryoBufferOverflowException

public class Output extends OutputStream
    implements AutoCloseable, com.esotericsoftware.kryo.util.Pool.Poolable
{

    public Output()
    {
        varEncoding = true;
    }

    public Output(int bufferSize)
    {
        this(bufferSize, bufferSize);
    }

    public Output(int bufferSize, int maxBufferSize)
    {
        varEncoding = true;
        if(bufferSize > maxBufferSize && maxBufferSize != -1)
            throw new IllegalArgumentException((new StringBuilder()).append("bufferSize: ").append(bufferSize).append(" cannot be greater than maxBufferSize: ").append(maxBufferSize).toString());
        if(maxBufferSize < -1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("maxBufferSize cannot be < -1: ").append(maxBufferSize).toString());
        } else
        {
            capacity = bufferSize;
            maxCapacity = maxBufferSize != -1 ? maxBufferSize : 0x7ffffff7;
            buffer = new byte[bufferSize];
            return;
        }
    }

    public Output(byte buffer[])
    {
        this(buffer, buffer.length);
    }

    public Output(byte buffer[], int maxBufferSize)
    {
        varEncoding = true;
        if(buffer == null)
        {
            throw new IllegalArgumentException("buffer cannot be null.");
        } else
        {
            setBuffer(buffer, maxBufferSize);
            return;
        }
    }

    public Output(OutputStream outputStream)
    {
        this(4096, 4096);
        if(outputStream == null)
        {
            throw new IllegalArgumentException("outputStream cannot be null.");
        } else
        {
            this.outputStream = outputStream;
            return;
        }
    }

    public Output(OutputStream outputStream, int bufferSize)
    {
        this(bufferSize, bufferSize);
        if(outputStream == null)
        {
            throw new IllegalArgumentException("outputStream cannot be null.");
        } else
        {
            this.outputStream = outputStream;
            return;
        }
    }

    public OutputStream getOutputStream()
    {
        return outputStream;
    }

    public void setOutputStream(OutputStream outputStream)
    {
        this.outputStream = outputStream;
        reset();
    }

    public void setBuffer(byte buffer[])
    {
        setBuffer(buffer, buffer.length);
    }

    public void setBuffer(byte buffer[], int maxBufferSize)
    {
        if(buffer == null)
            throw new IllegalArgumentException("buffer cannot be null.");
        if(buffer.length > maxBufferSize && maxBufferSize != -1)
            throw new IllegalArgumentException((new StringBuilder()).append("buffer has length: ").append(buffer.length).append(" cannot be greater than maxBufferSize: ").append(maxBufferSize).toString());
        if(maxBufferSize < -1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("maxBufferSize cannot be < -1: ").append(maxBufferSize).toString());
        } else
        {
            this.buffer = buffer;
            maxCapacity = maxBufferSize != -1 ? maxBufferSize : 0x7ffffff7;
            capacity = buffer.length;
            position = 0;
            total = 0L;
            outputStream = null;
            return;
        }
    }

    public byte[] getBuffer()
    {
        return buffer;
    }

    public byte[] toBytes()
    {
        byte newBuffer[] = new byte[position];
        System.arraycopy(buffer, 0, newBuffer, 0, position);
        return newBuffer;
    }

    public boolean getVariableLengthEncoding()
    {
        return varEncoding;
    }

    public void setVariableLengthEncoding(boolean varEncoding)
    {
        this.varEncoding = varEncoding;
    }

    public int position()
    {
        return position;
    }

    public void setPosition(int position)
    {
        this.position = position;
    }

    public long total()
    {
        return total + (long)position;
    }

    public int getMaxCapacity()
    {
        return maxCapacity;
    }

    public void reset()
    {
        position = 0;
        total = 0L;
    }

    protected boolean require(int required)
        throws KryoException
    {
        if(capacity - position >= required)
            return false;
        flush();
        if(capacity - position >= required)
            return true;
        if(required > maxCapacity - position)
            if(required > maxCapacity)
                throw new KryoBufferOverflowException((new StringBuilder()).append("Buffer overflow. Max capacity: ").append(maxCapacity).append(", required: ").append(required).toString());
            else
                throw new KryoBufferOverflowException((new StringBuilder()).append("Buffer overflow. Available: ").append(maxCapacity - position).append(", required: ").append(required).toString());
        if(capacity == 0)
            capacity = 16;
        do
            capacity = Math.min(capacity * 2, maxCapacity);
        while(capacity - position < required);
        byte newBuffer[] = new byte[capacity];
        System.arraycopy(buffer, 0, newBuffer, 0, position);
        buffer = newBuffer;
        return true;
    }

    public void flush()
        throws KryoException
    {
        if(outputStream == null)
            return;
        try
        {
            outputStream.write(buffer, 0, position);
            outputStream.flush();
        }
        catch(IOException ex)
        {
            throw new KryoException(ex);
        }
        total += position;
        position = 0;
    }

    public void close()
        throws KryoException
    {
        flush();
        if(outputStream != null)
            try
            {
                outputStream.close();
            }
            catch(IOException ioexception) { }
    }

    public void write(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        buffer[position++] = (byte)value;
    }

    public void write(byte bytes[])
        throws KryoException
    {
        if(bytes == null)
        {
            throw new IllegalArgumentException("bytes cannot be null.");
        } else
        {
            writeBytes(bytes, 0, bytes.length);
            return;
        }
    }

    public void write(byte bytes[], int offset, int length)
        throws KryoException
    {
        writeBytes(bytes, offset, length);
    }

    public void writeByte(byte value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        buffer[position++] = value;
    }

    public void writeByte(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        buffer[position++] = (byte)value;
    }

    public void writeBytes(byte bytes[])
        throws KryoException
    {
        if(bytes == null)
        {
            throw new IllegalArgumentException("bytes cannot be null.");
        } else
        {
            writeBytes(bytes, 0, bytes.length);
            return;
        }
    }

    public void writeBytes(byte bytes[], int offset, int count)
        throws KryoException
    {
        if(bytes == null)
            throw new IllegalArgumentException("bytes cannot be null.");
        int copyCount = Math.min(capacity - position, count);
        do
        {
            System.arraycopy(bytes, offset, buffer, position, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count == 0)
                return;
            offset += copyCount;
            copyCount = Math.min(Math.max(capacity, 1), count);
            require(copyCount);
        } while(true);
    }

    public void writeInt(int value)
        throws KryoException
    {
        require(4);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 4;
        buffer[p] = (byte)value;
        buffer[p + 1] = (byte)(value >> 8);
        buffer[p + 2] = (byte)(value >> 16);
        buffer[p + 3] = (byte)(value >> 24);
    }

    public int writeInt(int value, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            return writeVarInt(value, optimizePositive);
        } else
        {
            writeInt(value);
            return 4;
        }
    }

    public int writeVarInt(int value, boolean optimizePositive)
        throws KryoException
    {
        if(!optimizePositive)
            value = value << 1 ^ value >> 31;
        if(value >>> 7 == 0)
        {
            if(position == capacity)
                require(1);
            this.buffer[position++] = (byte)value;
            return 1;
        }
        if(value >>> 14 == 0)
        {
            require(2);
            int p = position;
            position = p + 2;
            this.buffer[p] = (byte)(value & 0x7f | 0x80);
            this.buffer[p + 1] = (byte)(value >>> 7);
            return 2;
        }
        if(value >>> 21 == 0)
        {
            require(3);
            int p = position;
            position = p + 3;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(value & 0x7f | 0x80);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80);
            buffer[p + 2] = (byte)(value >>> 14);
            return 3;
        }
        if(value >>> 28 == 0)
        {
            require(4);
            int p = position;
            position = p + 4;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(value & 0x7f | 0x80);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80);
            buffer[p + 3] = (byte)(value >>> 21);
            return 4;
        } else
        {
            require(5);
            int p = position;
            position = p + 5;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(value & 0x7f | 0x80);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80);
            buffer[p + 3] = (byte)(value >>> 21 | 0x80);
            buffer[p + 4] = (byte)(value >>> 28);
            return 5;
        }
    }

    public int writeVarIntFlag(boolean flag, int value, boolean optimizePositive)
        throws KryoException
    {
        if(!optimizePositive)
            value = value << 1 ^ value >> 31;
        int first = value & 0x3f | (flag ? 0x80 : 0);
        if(value >>> 6 == 0)
        {
            if(position == capacity)
                require(1);
            this.buffer[position++] = (byte)first;
            return 1;
        }
        if(value >>> 13 == 0)
        {
            require(2);
            int p = position;
            position = p + 2;
            this.buffer[p] = (byte)(first | 0x40);
            this.buffer[p + 1] = (byte)(value >>> 6);
            return 2;
        }
        if(value >>> 20 == 0)
        {
            require(3);
            byte buffer[] = this.buffer;
            int p = position;
            position = p + 3;
            buffer[p] = (byte)(first | 0x40);
            buffer[p + 1] = (byte)(value >>> 6 | 0x80);
            buffer[p + 2] = (byte)(value >>> 13);
            return 3;
        }
        if(value >>> 27 == 0)
        {
            require(4);
            byte buffer[] = this.buffer;
            int p = position;
            position = p + 4;
            buffer[p] = (byte)(first | 0x40);
            buffer[p + 1] = (byte)(value >>> 6 | 0x80);
            buffer[p + 2] = (byte)(value >>> 13 | 0x80);
            buffer[p + 3] = (byte)(value >>> 20);
            return 4;
        } else
        {
            require(5);
            byte buffer[] = this.buffer;
            int p = position;
            position = p + 5;
            buffer[p] = (byte)(first | 0x40);
            buffer[p + 1] = (byte)(value >>> 6 | 0x80);
            buffer[p + 2] = (byte)(value >>> 13 | 0x80);
            buffer[p + 3] = (byte)(value >>> 20 | 0x80);
            buffer[p + 4] = (byte)(value >>> 27);
            return 5;
        }
    }

    public int intLength(int value, boolean optimizePositive)
    {
        if(varEncoding)
            return varIntLength(value, optimizePositive);
        else
            return 4;
    }

    public void writeLong(long value)
        throws KryoException
    {
        require(8);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 8;
        buffer[p] = (byte)(int)value;
        buffer[p + 1] = (byte)(int)(value >>> 8);
        buffer[p + 2] = (byte)(int)(value >>> 16);
        buffer[p + 3] = (byte)(int)(value >>> 24);
        buffer[p + 4] = (byte)(int)(value >>> 32);
        buffer[p + 5] = (byte)(int)(value >>> 40);
        buffer[p + 6] = (byte)(int)(value >>> 48);
        buffer[p + 7] = (byte)(int)(value >>> 56);
    }

    public int writeLong(long value, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            return writeVarLong(value, optimizePositive);
        } else
        {
            writeLong(value);
            return 8;
        }
    }

    public int writeVarLong(long value, boolean optimizePositive)
        throws KryoException
    {
        if(!optimizePositive)
            value = value << 1 ^ value >> 63;
        if(value >>> 7 == 0L)
        {
            if(position == capacity)
                require(1);
            this.buffer[position++] = (byte)(int)value;
            return 1;
        }
        if(value >>> 14 == 0L)
        {
            require(2);
            int p = position;
            position = p + 2;
            this.buffer[p] = (byte)(int)(value & 127L | 128L);
            this.buffer[p + 1] = (byte)(int)(value >>> 7);
            return 2;
        }
        if(value >>> 21 == 0L)
        {
            require(3);
            int p = position;
            position = p + 3;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14);
            return 3;
        }
        if(value >>> 28 == 0L)
        {
            require(4);
            int p = position;
            position = p + 4;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21);
            return 4;
        }
        if(value >>> 35 == 0L)
        {
            require(5);
            int p = position;
            position = p + 5;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21 | 128L);
            buffer[p + 4] = (byte)(int)(value >>> 28);
            return 5;
        }
        if(value >>> 42 == 0L)
        {
            require(6);
            int p = position;
            position = p + 6;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21 | 128L);
            buffer[p + 4] = (byte)(int)(value >>> 28 | 128L);
            buffer[p + 5] = (byte)(int)(value >>> 35);
            return 6;
        }
        if(value >>> 49 == 0L)
        {
            require(7);
            int p = position;
            position = p + 7;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21 | 128L);
            buffer[p + 4] = (byte)(int)(value >>> 28 | 128L);
            buffer[p + 5] = (byte)(int)(value >>> 35 | 128L);
            buffer[p + 6] = (byte)(int)(value >>> 42);
            return 7;
        }
        if(value >>> 56 == 0L)
        {
            require(8);
            int p = position;
            position = p + 8;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21 | 128L);
            buffer[p + 4] = (byte)(int)(value >>> 28 | 128L);
            buffer[p + 5] = (byte)(int)(value >>> 35 | 128L);
            buffer[p + 6] = (byte)(int)(value >>> 42 | 128L);
            buffer[p + 7] = (byte)(int)(value >>> 49);
            return 8;
        } else
        {
            require(9);
            int p = position;
            position = p + 9;
            byte buffer[] = this.buffer;
            buffer[p] = (byte)(int)(value & 127L | 128L);
            buffer[p + 1] = (byte)(int)(value >>> 7 | 128L);
            buffer[p + 2] = (byte)(int)(value >>> 14 | 128L);
            buffer[p + 3] = (byte)(int)(value >>> 21 | 128L);
            buffer[p + 4] = (byte)(int)(value >>> 28 | 128L);
            buffer[p + 5] = (byte)(int)(value >>> 35 | 128L);
            buffer[p + 6] = (byte)(int)(value >>> 42 | 128L);
            buffer[p + 7] = (byte)(int)(value >>> 49 | 128L);
            buffer[p + 8] = (byte)(int)(value >>> 56);
            return 9;
        }
    }

    public int longLength(int value, boolean optimizePositive)
    {
        if(varEncoding)
            return varLongLength(value, optimizePositive);
        else
            return 8;
    }

    public void writeFloat(float value)
        throws KryoException
    {
        require(4);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 4;
        int intValue = Float.floatToIntBits(value);
        buffer[p] = (byte)intValue;
        buffer[p + 1] = (byte)(intValue >> 8);
        buffer[p + 2] = (byte)(intValue >> 16);
        buffer[p + 3] = (byte)(intValue >> 24);
    }

    public int writeVarFloat(float value, float precision, boolean optimizePositive)
        throws KryoException
    {
        return writeVarInt((int)(value * precision), optimizePositive);
    }

    public void writeDouble(double value)
        throws KryoException
    {
        require(8);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 8;
        long longValue = Double.doubleToLongBits(value);
        buffer[p] = (byte)(int)longValue;
        buffer[p + 1] = (byte)(int)(longValue >>> 8);
        buffer[p + 2] = (byte)(int)(longValue >>> 16);
        buffer[p + 3] = (byte)(int)(longValue >>> 24);
        buffer[p + 4] = (byte)(int)(longValue >>> 32);
        buffer[p + 5] = (byte)(int)(longValue >>> 40);
        buffer[p + 6] = (byte)(int)(longValue >>> 48);
        buffer[p + 7] = (byte)(int)(longValue >>> 56);
    }

    public int writeVarDouble(double value, double precision, boolean optimizePositive)
        throws KryoException
    {
        return writeVarLong((long)(value * precision), optimizePositive);
    }

    public void writeShort(int value)
        throws KryoException
    {
        require(2);
        int p = position;
        position = p + 2;
        buffer[p] = (byte)value;
        buffer[p + 1] = (byte)(value >>> 8);
    }

    public void writeChar(char value)
        throws KryoException
    {
        require(2);
        int p = position;
        position = p + 2;
        buffer[p] = (byte)value;
        buffer[p + 1] = (byte)(value >>> 8);
    }

    public void writeBoolean(boolean value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        buffer[position++] = ((byte)(value ? 1 : 0));
    }

    public void writeString(String value)
        throws KryoException
    {
        int charCount;
label0:
        {
            if(value == null)
            {
                writeByte(128);
                return;
            }
            charCount = value.length();
            if(charCount == 0)
            {
                writeByte(129);
                return;
            }
            if(charCount <= 1 || charCount > 32)
                break label0;
            for(int i = 0; i < charCount; i++)
                if(value.charAt(i) > '\177')
                    break label0;

            if(capacity - position < charCount)
            {
                writeAscii_slow(value, charCount);
            } else
            {
                value.getBytes(0, charCount, this.buffer, position);
                position += charCount;
            }
            this.buffer[position - 1] |= 0x80;
            return;
        }
        writeVarIntFlag(true, charCount + 1, true);
        int charIndex = 0;
        if(capacity - position >= charCount)
        {
            byte buffer[] = this.buffer;
            int p = position;
            do
            {
                int c = value.charAt(charIndex);
                if(c > 127)
                    break;
                buffer[p++] = (byte)c;
                if(++charIndex == charCount)
                {
                    position = p;
                    return;
                }
            } while(true);
            position = p;
        }
        if(charIndex < charCount)
            writeUtf8_slow(value, charCount, charIndex);
    }

    public void writeAscii(String value)
        throws KryoException
    {
        if(value == null)
        {
            writeByte(128);
            return;
        }
        int charCount = value.length();
        switch(charCount)
        {
        case 0: // '\0'
            writeByte(129);
            return;

        case 1: // '\001'
            require(2);
            buffer[position++] = -126;
            buffer[position++] = (byte)value.charAt(0);
            return;
        }
        if(capacity - position < charCount)
        {
            writeAscii_slow(value, charCount);
        } else
        {
            value.getBytes(0, charCount, buffer, position);
            position += charCount;
        }
        buffer[position - 1] |= 0x80;
    }

    private void writeUtf8_slow(String value, int charCount, int charIndex)
    {
        for(; charIndex < charCount; charIndex++)
        {
            if(position == capacity)
                require(Math.min(capacity, charCount - charIndex));
            int c = value.charAt(charIndex);
            if(c <= 127)
            {
                buffer[position++] = (byte)c;
                continue;
            }
            if(c > 2047)
            {
                buffer[position++] = (byte)(0xe0 | c >> 12 & 0xf);
                require(2);
                buffer[position++] = (byte)(0x80 | c >> 6 & 0x3f);
                buffer[position++] = (byte)(0x80 | c & 0x3f);
                continue;
            }
            buffer[position++] = (byte)(0xc0 | c >> 6 & 0x1f);
            if(position == capacity)
                require(1);
            buffer[position++] = (byte)(0x80 | c & 0x3f);
        }

    }

    private void writeAscii_slow(String value, int charCount)
        throws KryoException
    {
        if(charCount == 0)
            return;
        if(position == capacity)
            require(1);
        int charIndex = 0;
        byte buffer[] = this.buffer;
        int charsToWrite = Math.min(charCount, capacity - position);
        do
        {
            if(charIndex >= charCount)
                break;
            value.getBytes(charIndex, charIndex + charsToWrite, buffer, position);
            charIndex += charsToWrite;
            position += charsToWrite;
            charsToWrite = Math.min(charCount - charIndex, capacity);
            if(require(charsToWrite))
                buffer = this.buffer;
        } while(true);
    }

    public void writeInts(int array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 2)
        {
            require(count << 2);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >> 8);
                buffer[p + 2] = (byte)(value >> 16);
                buffer[p + 3] = (byte)(value >> 24);
                offset++;
                p += 4;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeInt(array[offset]);

        }
    }

    public void writeInts(int array[], int offset, int count, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            for(int n = offset + count; offset < n; offset++)
                writeVarInt(array[offset], optimizePositive);

        } else
        {
            writeInts(array, offset, count);
        }
    }

    public void writeLongs(long array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 3)
        {
            require(count << 3);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                long value = array[offset];
                buffer[p] = (byte)(int)value;
                buffer[p + 1] = (byte)(int)(value >>> 8);
                buffer[p + 2] = (byte)(int)(value >>> 16);
                buffer[p + 3] = (byte)(int)(value >>> 24);
                buffer[p + 4] = (byte)(int)(value >>> 32);
                buffer[p + 5] = (byte)(int)(value >>> 40);
                buffer[p + 6] = (byte)(int)(value >>> 48);
                buffer[p + 7] = (byte)(int)(value >>> 56);
                offset++;
                p += 8;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeLong(array[offset]);

        }
    }

    public void writeLongs(long array[], int offset, int count, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            for(int n = offset + count; offset < n; offset++)
                writeVarLong(array[offset], optimizePositive);

        } else
        {
            writeLongs(array, offset, count);
        }
    }

    public void writeFloats(float array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 2)
        {
            require(count << 2);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                int value = Float.floatToIntBits(array[offset]);
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >> 8);
                buffer[p + 2] = (byte)(value >> 16);
                buffer[p + 3] = (byte)(value >> 24);
                offset++;
                p += 4;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeFloat(array[offset]);

        }
    }

    public void writeDoubles(double array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 3)
        {
            require(count << 3);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                long value = Double.doubleToLongBits(array[offset]);
                buffer[p] = (byte)(int)value;
                buffer[p + 1] = (byte)(int)(value >>> 8);
                buffer[p + 2] = (byte)(int)(value >>> 16);
                buffer[p + 3] = (byte)(int)(value >>> 24);
                buffer[p + 4] = (byte)(int)(value >>> 32);
                buffer[p + 5] = (byte)(int)(value >>> 40);
                buffer[p + 6] = (byte)(int)(value >>> 48);
                buffer[p + 7] = (byte)(int)(value >>> 56);
                offset++;
                p += 8;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeDouble(array[offset]);

        }
    }

    public void writeShorts(short array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 1)
        {
            require(count << 1);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
                offset++;
                p += 2;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeShort(array[offset]);

        }
    }

    public void writeChars(char array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 1)
        {
            require(count << 1);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
                offset++;
                p += 2;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeChar(array[offset]);

        }
    }

    public void writeBooleans(boolean array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count)
        {
            require(count);
            byte buffer[] = this.buffer;
            int p = position;
            for(int n = offset + count; offset < n;)
            {
                buffer[p] = ((byte)(array[offset] ? 1 : 0));
                offset++;
                p++;
            }

            position = p;
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeBoolean(array[offset]);

        }
    }

    public static int varIntLength(int value, boolean optimizePositive)
    {
        if(!optimizePositive)
            value = value << 1 ^ value >> 31;
        if(value >>> 7 == 0)
            return 1;
        if(value >>> 14 == 0)
            return 2;
        if(value >>> 21 == 0)
            return 3;
        return value >>> 28 != 0 ? 5 : 4;
    }

    public static int varLongLength(long value, boolean optimizePositive)
    {
        if(!optimizePositive)
            value = value << 1 ^ value >> 63;
        if(value >>> 7 == 0L)
            return 1;
        if(value >>> 14 == 0L)
            return 2;
        if(value >>> 21 == 0L)
            return 3;
        if(value >>> 28 == 0L)
            return 4;
        if(value >>> 35 == 0L)
            return 5;
        if(value >>> 42 == 0L)
            return 6;
        if(value >>> 49 == 0L)
            return 7;
        return value >>> 56 != 0L ? 9 : 8;
    }

    protected int maxCapacity;
    protected long total;
    protected int position;
    protected int capacity;
    protected byte buffer[];
    protected OutputStream outputStream;
    protected boolean varEncoding;
}
