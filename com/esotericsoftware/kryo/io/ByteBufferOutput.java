// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteBufferOutput.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Util;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.*;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            Output, KryoBufferOverflowException

public class ByteBufferOutput extends Output
{

    public ByteBufferOutput()
    {
    }

    public ByteBufferOutput(int bufferSize)
    {
        this(bufferSize, bufferSize);
    }

    public ByteBufferOutput(int bufferSize, int maxBufferSize)
    {
        if(maxBufferSize < -1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("maxBufferSize cannot be < -1: ").append(maxBufferSize).toString());
        } else
        {
            capacity = bufferSize;
            maxCapacity = maxBufferSize != -1 ? maxBufferSize : 0x7ffffff7;
            byteBuffer = ByteBuffer.allocateDirect(bufferSize);
            return;
        }
    }

    public ByteBufferOutput(ByteBuffer buffer)
    {
        setBuffer(buffer);
    }

    public ByteBufferOutput(ByteBuffer buffer, int maxBufferSize)
    {
        setBuffer(buffer, maxBufferSize);
    }

    public ByteBufferOutput(OutputStream outputStream)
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

    public ByteBufferOutput(OutputStream outputStream, int bufferSize)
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

    /**
     * @deprecated Method getBuffer is deprecated
     */

    public byte[] getBuffer()
    {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #getByteBuffer().");
    }

    /**
     * @deprecated Method setBuffer is deprecated
     */

    public void setBuffer(byte buffer[])
    {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }

    /**
     * @deprecated Method setBuffer is deprecated
     */

    public void setBuffer(byte buffer[], int maxBufferSize)
    {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }

    public void setBuffer(byte bytes[], int offset, int count)
    {
        ByteBuffer buffer = ByteBuffer.allocateDirect(bytes.length);
        buffer.put(bytes, offset, count);
        setBufferPosition(buffer, 0);
        setBufferLimit(buffer, bytes.length);
        setBuffer(buffer);
    }

    public void setBuffer(ByteBuffer buffer)
    {
        setBuffer(buffer, buffer.capacity());
    }

    public void setBuffer(ByteBuffer buffer, int maxBufferSize)
    {
        if(buffer == null)
            throw new IllegalArgumentException("buffer cannot be null.");
        if(maxBufferSize < -1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("maxBufferSize cannot be < -1: ").append(maxBufferSize).toString());
        } else
        {
            byteBuffer = buffer;
            maxCapacity = maxBufferSize != -1 ? maxBufferSize : 0x7ffffff7;
            capacity = buffer.capacity();
            position = buffer.position();
            total = 0L;
            outputStream = null;
            return;
        }
    }

    public ByteBuffer getByteBuffer()
    {
        return byteBuffer;
    }

    public byte[] toBytes()
    {
        byte newBuffer[] = new byte[position];
        setBufferPosition(byteBuffer, 0);
        byteBuffer.get(newBuffer, 0, position);
        return newBuffer;
    }

    public void setPosition(int position)
    {
        this.position = position;
        setBufferPosition(byteBuffer, position);
    }

    public void reset()
    {
        super.reset();
        setBufferPosition(byteBuffer, 0);
    }

    private int getBufferPosition(Buffer buffer)
    {
        return buffer.position();
    }

    private void setBufferPosition(Buffer buffer, int newPosition)
    {
        buffer.position(newPosition);
    }

    private void setBufferLimit(Buffer buffer, int length)
    {
        buffer.limit(length);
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
        ByteBuffer newBuffer = byteBuffer.isDirect() ? ByteBuffer.allocateDirect(capacity) : ByteBuffer.allocate(capacity);
        setBufferPosition(byteBuffer, 0);
        setBufferLimit(byteBuffer, position);
        newBuffer.put(byteBuffer);
        newBuffer.order(byteBuffer.order());
        byteBuffer = newBuffer;
        return true;
    }

    public void flush()
        throws KryoException
    {
        if(outputStream == null)
            return;
        try
        {
            byte tmp[] = new byte[position];
            setBufferPosition(byteBuffer, 0);
            byteBuffer.get(tmp);
            setBufferPosition(byteBuffer, 0);
            outputStream.write(tmp, 0, position);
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
        byteBuffer.put((byte)value);
        position++;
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
        byteBuffer.put(value);
        position++;
    }

    public void writeByte(int value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        byteBuffer.put((byte)value);
        position++;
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
            byteBuffer.put(bytes, offset, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count == 0)
                return;
            offset += copyCount;
            copyCount = Math.min(capacity, count);
            require(copyCount);
        } while(true);
    }

    public void writeInt(int value)
        throws KryoException
    {
        require(4);
        position += 4;
        ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)value);
        byteBuffer.put((byte)(value >> 8));
        byteBuffer.put((byte)(value >> 16));
        byteBuffer.put((byte)(value >> 24));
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
            position++;
            this.byteBuffer.put((byte)value);
            return 1;
        }
        if(value >>> 14 == 0)
        {
            require(2);
            position += 2;
            this.byteBuffer.put((byte)(value & 0x7f | 0x80));
            this.byteBuffer.put((byte)(value >>> 7));
            return 2;
        }
        if(value >>> 21 == 0)
        {
            require(3);
            position += 3;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(value & 0x7f | 0x80));
            byteBuffer.put((byte)(value >>> 7 | 0x80));
            byteBuffer.put((byte)(value >>> 14));
            return 3;
        }
        if(value >>> 28 == 0)
        {
            require(4);
            position += 4;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(value & 0x7f | 0x80));
            byteBuffer.put((byte)(value >>> 7 | 0x80));
            byteBuffer.put((byte)(value >>> 14 | 0x80));
            byteBuffer.put((byte)(value >>> 21));
            return 4;
        } else
        {
            require(5);
            position += 5;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(value & 0x7f | 0x80));
            byteBuffer.put((byte)(value >>> 7 | 0x80));
            byteBuffer.put((byte)(value >>> 14 | 0x80));
            byteBuffer.put((byte)(value >>> 21 | 0x80));
            byteBuffer.put((byte)(value >>> 28));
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
            this.byteBuffer.put((byte)first);
            position++;
            return 1;
        }
        if(value >>> 13 == 0)
        {
            require(2);
            position += 2;
            this.byteBuffer.put((byte)(first | 0x40));
            this.byteBuffer.put((byte)(value >>> 6));
            return 2;
        }
        if(value >>> 20 == 0)
        {
            require(3);
            position += 3;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(first | 0x40));
            byteBuffer.put((byte)(value >>> 6 | 0x80));
            byteBuffer.put((byte)(value >>> 13));
            return 3;
        }
        if(value >>> 27 == 0)
        {
            require(4);
            position += 4;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(first | 0x40));
            byteBuffer.put((byte)(value >>> 6 | 0x80));
            byteBuffer.put((byte)(value >>> 13 | 0x80));
            byteBuffer.put((byte)(value >>> 20));
            return 4;
        } else
        {
            require(5);
            position += 5;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(first | 0x40));
            byteBuffer.put((byte)(value >>> 6 | 0x80));
            byteBuffer.put((byte)(value >>> 13 | 0x80));
            byteBuffer.put((byte)(value >>> 20 | 0x80));
            byteBuffer.put((byte)(value >>> 27));
            return 5;
        }
    }

    public void writeLong(long value)
        throws KryoException
    {
        require(8);
        position += 8;
        ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)(int)value);
        byteBuffer.put((byte)(int)(value >>> 8));
        byteBuffer.put((byte)(int)(value >>> 16));
        byteBuffer.put((byte)(int)(value >>> 24));
        byteBuffer.put((byte)(int)(value >>> 32));
        byteBuffer.put((byte)(int)(value >>> 40));
        byteBuffer.put((byte)(int)(value >>> 48));
        byteBuffer.put((byte)(int)(value >>> 56));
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
            position++;
            this.byteBuffer.put((byte)(int)value);
            return 1;
        }
        if(value >>> 14 == 0L)
        {
            require(2);
            position += 2;
            this.byteBuffer.put((byte)(int)(value & 127L | 128L));
            this.byteBuffer.put((byte)(int)(value >>> 7));
            return 2;
        }
        if(value >>> 21 == 0L)
        {
            require(3);
            position += 3;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14));
            return 3;
        }
        if(value >>> 28 == 0L)
        {
            require(4);
            position += 4;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21));
            return 4;
        }
        if(value >>> 35 == 0L)
        {
            require(5);
            position += 5;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21 | 128L));
            byteBuffer.put((byte)(int)(value >>> 28));
            return 5;
        }
        if(value >>> 42 == 0L)
        {
            require(6);
            position += 6;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21 | 128L));
            byteBuffer.put((byte)(int)(value >>> 28 | 128L));
            byteBuffer.put((byte)(int)(value >>> 35));
            return 6;
        }
        if(value >>> 49 == 0L)
        {
            require(7);
            position += 7;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21 | 128L));
            byteBuffer.put((byte)(int)(value >>> 28 | 128L));
            byteBuffer.put((byte)(int)(value >>> 35 | 128L));
            byteBuffer.put((byte)(int)(value >>> 42));
            return 7;
        }
        if(value >>> 56 == 0L)
        {
            require(8);
            position += 8;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21 | 128L));
            byteBuffer.put((byte)(int)(value >>> 28 | 128L));
            byteBuffer.put((byte)(int)(value >>> 35 | 128L));
            byteBuffer.put((byte)(int)(value >>> 42 | 128L));
            byteBuffer.put((byte)(int)(value >>> 49));
            return 8;
        } else
        {
            require(9);
            position += 9;
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(int)(value & 127L | 128L));
            byteBuffer.put((byte)(int)(value >>> 7 | 128L));
            byteBuffer.put((byte)(int)(value >>> 14 | 128L));
            byteBuffer.put((byte)(int)(value >>> 21 | 128L));
            byteBuffer.put((byte)(int)(value >>> 28 | 128L));
            byteBuffer.put((byte)(int)(value >>> 35 | 128L));
            byteBuffer.put((byte)(int)(value >>> 42 | 128L));
            byteBuffer.put((byte)(int)(value >>> 49 | 128L));
            byteBuffer.put((byte)(int)(value >>> 56));
            return 9;
        }
    }

    public void writeFloat(float value)
        throws KryoException
    {
        require(4);
        ByteBuffer byteBuffer = this.byteBuffer;
        position += 4;
        int intValue = Float.floatToIntBits(value);
        byteBuffer.put((byte)intValue);
        byteBuffer.put((byte)(intValue >> 8));
        byteBuffer.put((byte)(intValue >> 16));
        byteBuffer.put((byte)(intValue >> 24));
    }

    public void writeDouble(double value)
        throws KryoException
    {
        require(8);
        position += 8;
        ByteBuffer byteBuffer = this.byteBuffer;
        long longValue = Double.doubleToLongBits(value);
        byteBuffer.put((byte)(int)longValue);
        byteBuffer.put((byte)(int)(longValue >>> 8));
        byteBuffer.put((byte)(int)(longValue >>> 16));
        byteBuffer.put((byte)(int)(longValue >>> 24));
        byteBuffer.put((byte)(int)(longValue >>> 32));
        byteBuffer.put((byte)(int)(longValue >>> 40));
        byteBuffer.put((byte)(int)(longValue >>> 48));
        byteBuffer.put((byte)(int)(longValue >>> 56));
    }

    public void writeShort(int value)
        throws KryoException
    {
        require(2);
        position += 2;
        byteBuffer.put((byte)value);
        byteBuffer.put((byte)(value >>> 8));
    }

    public void writeChar(char value)
        throws KryoException
    {
        require(2);
        position += 2;
        byteBuffer.put((byte)value);
        byteBuffer.put((byte)(value >>> 8));
    }

    public void writeBoolean(boolean value)
        throws KryoException
    {
        if(position == capacity)
            require(1);
        byteBuffer.put((byte)(value ? 1 : 0));
        position++;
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
                int i = 0;
                for(int n = value.length(); i < n; i++)
                    this.byteBuffer.put((byte)value.charAt(i));

                position += charCount;
            }
            this.byteBuffer.put(position - 1, (byte)(this.byteBuffer.get(position - 1) | 0x80));
            return;
        }
        writeVarIntFlag(true, charCount + 1, true);
        int charIndex = 0;
        if(capacity - position >= charCount)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            do
            {
                int c = value.charAt(charIndex);
                if(c > 127)
                    break;
                byteBuffer.put((byte)c);
                if(++charIndex == charCount)
                {
                    position = getBufferPosition(byteBuffer);
                    return;
                }
            } while(true);
            position = getBufferPosition(byteBuffer);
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
        if(charCount == 0)
        {
            writeByte(129);
            return;
        }
        if(capacity - position < charCount)
        {
            writeAscii_slow(value, charCount);
        } else
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            int i = 0;
            for(int n = value.length(); i < n; i++)
                byteBuffer.put((byte)value.charAt(i));

            position += charCount;
        }
        this.byteBuffer.put(position - 1, (byte)(this.byteBuffer.get(position - 1) | 0x80));
    }

    private void writeUtf8_slow(String value, int charCount, int charIndex)
    {
        for(; charIndex < charCount; charIndex++)
        {
            if(position == capacity)
                require(Math.min(capacity, charCount - charIndex));
            position++;
            int c = value.charAt(charIndex);
            if(c <= 127)
            {
                byteBuffer.put((byte)c);
                continue;
            }
            if(c > 2047)
            {
                byteBuffer.put((byte)(0xe0 | c >> 12 & 0xf));
                require(2);
                position += 2;
                byteBuffer.put((byte)(0x80 | c >> 6 & 0x3f));
                byteBuffer.put((byte)(0x80 | c & 0x3f));
                continue;
            }
            byteBuffer.put((byte)(0xc0 | c >> 6 & 0x1f));
            if(position == capacity)
                require(1);
            position++;
            byteBuffer.put((byte)(0x80 | c & 0x3f));
        }

    }

    private void writeAscii_slow(String value, int charCount)
        throws KryoException
    {
        ByteBuffer buffer = byteBuffer;
        int charIndex = 0;
        int charsToWrite = Math.min(charCount, capacity - position);
        do
        {
            if(charIndex >= charCount)
                break;
            byte tmp[] = new byte[charCount];
            value.getBytes(charIndex, charIndex + charsToWrite, tmp, 0);
            buffer.put(tmp, 0, charsToWrite);
            charIndex += charsToWrite;
            position += charsToWrite;
            charsToWrite = Math.min(charCount - charIndex, capacity);
            if(require(charsToWrite))
                buffer = byteBuffer;
        } while(true);
    }

    public void writeInts(int array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 2)
        {
            require(count << 2);
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int n = offset + count; offset < n; offset++)
            {
                int value = array[offset];
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >> 8));
                byteBuffer.put((byte)(value >> 16));
                byteBuffer.put((byte)(value >> 24));
            }

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeInt(array[offset]);

        }
    }

    public void writeLongs(long array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 3)
        {
            require(count << 3);
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int n = offset + count; offset < n; offset++)
            {
                long value = array[offset];
                byteBuffer.put((byte)(int)value);
                byteBuffer.put((byte)(int)(value >>> 8));
                byteBuffer.put((byte)(int)(value >>> 16));
                byteBuffer.put((byte)(int)(value >>> 24));
                byteBuffer.put((byte)(int)(value >>> 32));
                byteBuffer.put((byte)(int)(value >>> 40));
                byteBuffer.put((byte)(int)(value >>> 48));
                byteBuffer.put((byte)(int)(value >>> 56));
            }

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeLong(array[offset]);

        }
    }

    public void writeFloats(float array[], int offset, int count)
        throws KryoException
    {
        if(capacity >= count << 2)
        {
            require(count << 2);
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int n = offset + count; offset < n; offset++)
            {
                int value = Float.floatToIntBits(array[offset]);
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >> 8));
                byteBuffer.put((byte)(value >> 16));
                byteBuffer.put((byte)(value >> 24));
            }

            position = getBufferPosition(byteBuffer);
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
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int n = offset + count; offset < n; offset++)
            {
                long value = Double.doubleToLongBits(array[offset]);
                byteBuffer.put((byte)(int)value);
                byteBuffer.put((byte)(int)(value >>> 8));
                byteBuffer.put((byte)(int)(value >>> 16));
                byteBuffer.put((byte)(int)(value >>> 24));
                byteBuffer.put((byte)(int)(value >>> 32));
                byteBuffer.put((byte)(int)(value >>> 40));
                byteBuffer.put((byte)(int)(value >>> 48));
                byteBuffer.put((byte)(int)(value >>> 56));
            }

            position = getBufferPosition(byteBuffer);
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
            for(int n = offset + count; offset < n; offset++)
            {
                int value = array[offset];
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >>> 8));
            }

            position = getBufferPosition(byteBuffer);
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
            for(int n = offset + count; offset < n; offset++)
            {
                int value = array[offset];
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >>> 8));
            }

            position = getBufferPosition(byteBuffer);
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
            for(int n = offset + count; offset < n; offset++)
                byteBuffer.put(((byte)(array[offset] ? 1 : 0)));

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int n = offset + count; offset < n; offset++)
                writeBoolean(array[offset]);

        }
    }

    private static final ByteOrder nativeOrder = ByteOrder.nativeOrder();
    protected ByteBuffer byteBuffer;

}
