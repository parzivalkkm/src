// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteBufferInput.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.nio.*;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            Input, KryoBufferUnderflowException

public class ByteBufferInput extends Input
{

    public ByteBufferInput()
    {
    }

    public ByteBufferInput(int bufferSize)
    {
        capacity = bufferSize;
        byteBuffer = ByteBuffer.allocateDirect(bufferSize);
    }

    public ByteBufferInput(byte bytes[])
    {
        this(bytes, 0, bytes.length);
    }

    public ByteBufferInput(byte bytes[], int offset, int count)
    {
        if(bytes == null)
        {
            throw new IllegalArgumentException("bytes cannot be null.");
        } else
        {
            ByteBuffer buffer = ByteBuffer.allocateDirect(bytes.length);
            buffer.put(bytes);
            flipBuffer(buffer);
            setBuffer(buffer);
            return;
        }
    }

    public ByteBufferInput(ByteBuffer buffer)
    {
        setBuffer(buffer);
    }

    public ByteBufferInput(InputStream inputStream)
    {
        this(4096);
        if(inputStream == null)
        {
            throw new IllegalArgumentException("inputStream cannot be null.");
        } else
        {
            this.inputStream = inputStream;
            return;
        }
    }

    public ByteBufferInput(InputStream inputStream, int bufferSize)
    {
        this(bufferSize);
        if(inputStream == null)
        {
            throw new IllegalArgumentException("inputStream cannot be null.");
        } else
        {
            this.inputStream = inputStream;
            return;
        }
    }

    /**
     * @deprecated Method getBuffer is deprecated
     */

    public byte[] getBuffer()
    {
        throw new UnsupportedOperationException("This input does not used a byte[], see #getByteBuffer().");
    }

    /**
     * @deprecated Method setBuffer is deprecated
     */

    public void setBuffer(byte bytes[])
    {
        throw new UnsupportedOperationException("This input does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }

    /**
     * @deprecated Method setBuffer is deprecated
     */

    public void setBuffer(byte bytes[], int offset, int count)
    {
        throw new UnsupportedOperationException("This input does not used a byte[], see #setByteBufferByteBuffer().");
    }

    public void setBuffer(ByteBuffer buffer)
    {
        if(buffer == null)
        {
            throw new IllegalArgumentException("buffer cannot be null.");
        } else
        {
            byteBuffer = buffer;
            position = buffer.position();
            limit = buffer.limit();
            capacity = buffer.capacity();
            total = 0L;
            inputStream = null;
            return;
        }
    }

    public ByteBuffer getByteBuffer()
    {
        return byteBuffer;
    }

    public void setInputStream(InputStream inputStream)
    {
        this.inputStream = inputStream;
        limit = 0;
        reset();
    }

    public void reset()
    {
        super.reset();
        setBufferPosition(byteBuffer, 0);
    }

    protected int fill(ByteBuffer buffer, int offset, int count)
        throws KryoException
    {
        if(inputStream == null)
            return -1;
        int total;
        if(tempBuffer == null)
            tempBuffer = new byte[2048];
        setBufferPosition(buffer, offset);
        total = 0;
_L1:
        int read;
        if(count <= 0)
            break MISSING_BLOCK_LABEL_101;
        read = inputStream.read(tempBuffer, 0, Math.min(tempBuffer.length, count));
        if(read == -1)
        {
            if(total == 0)
                return -1;
            break MISSING_BLOCK_LABEL_101;
        }
        buffer.put(tempBuffer, 0, read);
        count -= read;
        total += read;
          goto _L1
        return total;
        IOException ex;
        ex;
        throw new KryoException(ex);
    }

    protected int require(int required)
        throws KryoException
    {
        int remaining = limit - position;
        if(remaining >= required)
            return remaining;
        if(required > capacity)
            throw new KryoException((new StringBuilder()).append("Buffer too small: capacity: ").append(capacity).append(", required: ").append(required).toString());
        if(remaining > 0)
        {
            int count = fill(byteBuffer, limit, capacity - limit);
            if(count == -1)
                throw new KryoBufferUnderflowException("Buffer underflow.");
            setBufferPosition(byteBuffer, position);
            remaining += count;
            if(remaining >= required)
            {
                limit += count;
                return remaining;
            }
        }
        byteBuffer.compact();
        total += position;
        position = 0;
        do
        {
            int count = fill(byteBuffer, remaining, capacity - remaining);
            if(count == -1)
            {
                if(remaining < required)
                    throw new KryoBufferUnderflowException("Buffer underflow.");
                break;
            }
            remaining += count;
        } while(remaining < required);
        limit = remaining;
        setBufferPosition(byteBuffer, 0);
        return remaining;
    }

    protected int optional(int optional)
        throws KryoException
    {
        int remaining = limit - position;
        if(remaining >= optional)
            return optional;
        optional = Math.min(optional, capacity);
        int count = fill(byteBuffer, limit, capacity - limit);
        setBufferPosition(byteBuffer, position);
        if(count == -1)
            return remaining != 0 ? Math.min(remaining, optional) : -1;
        remaining += count;
        if(remaining >= optional)
        {
            limit += count;
            return optional;
        }
        byteBuffer.compact();
        total += position;
        position = 0;
        do
        {
            count = fill(byteBuffer, remaining, capacity - remaining);
            if(count == -1)
                break;
            remaining += count;
        } while(remaining < optional);
        limit = remaining;
        setBufferPosition(byteBuffer, 0);
        return remaining != 0 ? Math.min(remaining, optional) : -1;
    }

    public int read()
        throws KryoException
    {
        if(optional(1) <= 0)
        {
            return -1;
        } else
        {
            position++;
            return byteBuffer.get() & 0xff;
        }
    }

    public int read(byte bytes[])
        throws KryoException
    {
        return read(bytes, 0, bytes.length);
    }

    public int read(byte bytes[], int offset, int count)
        throws KryoException
    {
        if(bytes == null)
            throw new IllegalArgumentException("bytes cannot be null.");
        int startingCount = count;
        int copyCount = Math.min(limit - position, count);
        do
        {
            byteBuffer.get(bytes, offset, copyCount);
            position += copyCount;
            count -= copyCount;
            if(count == 0)
                break;
            offset += copyCount;
            copyCount = optional(count);
            if(copyCount != -1)
                continue;
            if(startingCount == count)
                return -1;
            break;
        } while(position != limit);
        return startingCount - count;
    }

    public void setPosition(int position)
    {
        this.position = position;
        setBufferPosition(byteBuffer, position);
    }

    public void setLimit(int limit)
    {
        this.limit = limit;
        setBufferLimit(byteBuffer, limit);
    }

    public void skip(int count)
        throws KryoException
    {
        super.skip(count);
        setBufferPosition(byteBuffer, position);
    }

    public long skip(long count)
        throws KryoException
    {
        int skip;
        for(long remaining = count; remaining > 0L; remaining -= skip)
        {
            skip = (int)Math.min(0x7ffffff7L, remaining);
            skip(skip);
        }

        return count;
    }

    public void close()
        throws KryoException
    {
        if(inputStream != null)
            try
            {
                inputStream.close();
            }
            catch(IOException ioexception) { }
    }

    private int getBufferPosition(Buffer buffer)
    {
        return buffer.position();
    }

    private void setBufferPosition(Buffer buffer, int position)
    {
        buffer.position(position);
    }

    private void setBufferLimit(Buffer buffer, int limit)
    {
        buffer.limit(limit);
    }

    private void flipBuffer(Buffer buffer)
    {
        buffer.flip();
    }

    public byte readByte()
        throws KryoException
    {
        if(position == limit)
            require(1);
        position++;
        return byteBuffer.get();
    }

    public int readByteUnsigned()
        throws KryoException
    {
        if(position == limit)
            require(1);
        position++;
        return byteBuffer.get() & 0xff;
    }

    public byte[] readBytes(int length)
        throws KryoException
    {
        byte bytes[] = new byte[length];
        readBytes(bytes, 0, length);
        return bytes;
    }

    public void readBytes(byte bytes[], int offset, int count)
        throws KryoException
    {
        if(bytes == null)
            throw new IllegalArgumentException("bytes cannot be null.");
        int copyCount = Math.min(limit - position, count);
        do
        {
            byteBuffer.get(bytes, offset, copyCount);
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

    public int readInt()
        throws KryoException
    {
        require(4);
        position += 4;
        ByteBuffer byteBuffer = this.byteBuffer;
        return byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16 | (byteBuffer.get() & 0xff) << 24;
    }

    public int readVarInt(boolean optimizePositive)
        throws KryoException
    {
        if(require(1) < 5)
            return readVarInt_slow(optimizePositive);
        int b = this.byteBuffer.get();
        int result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                b = byteBuffer.get();
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        b = byteBuffer.get();
                        result |= (b & 0x7f) << 28;
                    }
                }
            }
        }
        position = getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    private int readVarInt_slow(boolean optimizePositive)
    {
        position++;
        int b = this.byteBuffer.get();
        int result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            if(position == limit)
                require(1);
            ByteBuffer byteBuffer = this.byteBuffer;
            position++;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                position++;
                b = byteBuffer.get();
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    position++;
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        position++;
                        b = byteBuffer.get();
                        result |= (b & 0x7f) << 28;
                    }
                }
            }
        }
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    public boolean canReadVarInt()
        throws KryoException
    {
        if(this.limit - position >= 5)
            return true;
        if(optional(5) <= 0)
            return false;
        int p = position;
        int limit = this.limit;
        ByteBuffer byteBuffer = this.byteBuffer;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        return p != limit;
    }

    public boolean readVarIntFlag()
    {
        if(position == limit)
            require(1);
        return (byteBuffer.get(position) & 0x80) != 0;
    }

    public int readVarIntFlag(boolean optimizePositive)
    {
        if(require(1) < 5)
            return readVarIntFlag_slow(optimizePositive);
        int b = this.byteBuffer.get();
        int result = b & 0x3f;
        if((b & 0x40) != 0)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 6;
            if((b & 0x80) != 0)
            {
                b = byteBuffer.get();
                result |= (b & 0x7f) << 13;
                if((b & 0x80) != 0)
                {
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 20;
                    if((b & 0x80) != 0)
                    {
                        b = byteBuffer.get();
                        result |= (b & 0x7f) << 27;
                    }
                }
            }
        }
        position = getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    private int readVarIntFlag_slow(boolean optimizePositive)
    {
        position++;
        int b = this.byteBuffer.get();
        int result = b & 0x3f;
        if((b & 0x40) != 0)
        {
            if(position == limit)
                require(1);
            position++;
            ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 6;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                position++;
                b = byteBuffer.get();
                result |= (b & 0x7f) << 13;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    position++;
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 20;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        position++;
                        b = byteBuffer.get();
                        result |= (b & 0x7f) << 27;
                    }
                }
            }
        }
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    public long readLong()
        throws KryoException
    {
        require(8);
        position += 8;
        ByteBuffer byteBuffer = this.byteBuffer;
        return (long)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16) | (long)(byteBuffer.get() & 0xff) << 24 | (long)(byteBuffer.get() & 0xff) << 32 | (long)(byteBuffer.get() & 0xff) << 40 | (long)(byteBuffer.get() & 0xff) << 48 | (long)byteBuffer.get() << 56;
    }

    public long readVarLong(boolean optimizePositive)
        throws KryoException
    {
        if(require(1) < 9)
            return readVarLong_slow(optimizePositive);
        int b = this.byteBuffer.get();
        long result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                b = byteBuffer.get();
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        b = byteBuffer.get();
                        result |= (long)(b & 0x7f) << 28;
                        if((b & 0x80) != 0)
                        {
                            b = byteBuffer.get();
                            result |= (long)(b & 0x7f) << 35;
                            if((b & 0x80) != 0)
                            {
                                b = byteBuffer.get();
                                result |= (long)(b & 0x7f) << 42;
                                if((b & 0x80) != 0)
                                {
                                    b = byteBuffer.get();
                                    result |= (long)(b & 0x7f) << 49;
                                    if((b & 0x80) != 0)
                                    {
                                        b = byteBuffer.get();
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        position = getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : result >>> 1 ^ -(result & 1L);
    }

    private long readVarLong_slow(boolean optimizePositive)
    {
        position++;
        int b = this.byteBuffer.get();
        long result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            if(position == limit)
                require(1);
            ByteBuffer byteBuffer = this.byteBuffer;
            position++;
            b = byteBuffer.get();
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                position++;
                b = byteBuffer.get();
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    position++;
                    b = byteBuffer.get();
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        position++;
                        b = byteBuffer.get();
                        result |= (long)(b & 0x7f) << 28;
                        if((b & 0x80) != 0)
                        {
                            if(position == limit)
                                require(1);
                            position++;
                            b = byteBuffer.get();
                            result |= (long)(b & 0x7f) << 35;
                            if((b & 0x80) != 0)
                            {
                                if(position == limit)
                                    require(1);
                                position++;
                                b = byteBuffer.get();
                                result |= (long)(b & 0x7f) << 42;
                                if((b & 0x80) != 0)
                                {
                                    if(position == limit)
                                        require(1);
                                    position++;
                                    b = byteBuffer.get();
                                    result |= (long)(b & 0x7f) << 49;
                                    if((b & 0x80) != 0)
                                    {
                                        if(position == limit)
                                            require(1);
                                        position++;
                                        b = byteBuffer.get();
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return optimizePositive ? result : result >>> 1 ^ -(result & 1L);
    }

    public boolean canReadVarLong()
        throws KryoException
    {
        if(this.limit - position >= 9)
            return true;
        if(optional(5) <= 0)
            return false;
        int p = position;
        int limit = this.limit;
        ByteBuffer byteBuffer = this.byteBuffer;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((byteBuffer.get(p++) & 0x80) == 0)
            return true;
        return p != limit;
    }

    public float readFloat()
        throws KryoException
    {
        require(4);
        ByteBuffer byteBuffer = this.byteBuffer;
        int p = position;
        position = p + 4;
        return Float.intBitsToFloat(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16 | (byteBuffer.get() & 0xff) << 24);
    }

    public double readDouble()
        throws KryoException
    {
        require(8);
        ByteBuffer byteBuffer = this.byteBuffer;
        int p = position;
        position = p + 8;
        return Double.longBitsToDouble((long)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16) | (long)(byteBuffer.get() & 0xff) << 24 | (long)(byteBuffer.get() & 0xff) << 32 | (long)(byteBuffer.get() & 0xff) << 40 | (long)(byteBuffer.get() & 0xff) << 48 | (long)byteBuffer.get() << 56);
    }

    public boolean readBoolean()
        throws KryoException
    {
        if(position == limit)
            require(1);
        position++;
        return byteBuffer.get() == 1;
    }

    public short readShort()
        throws KryoException
    {
        require(2);
        position += 2;
        return (short)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8);
    }

    public int readShortUnsigned()
        throws KryoException
    {
        require(2);
        position += 2;
        return byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8;
    }

    public char readChar()
        throws KryoException
    {
        require(2);
        position += 2;
        return (char)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8);
    }

    public String readString()
    {
        if(!readVarIntFlag())
            return readAsciiString();
        int charCount = readVarIntFlag(true);
        switch(charCount)
        {
        case 0: // '\0'
            return null;

        case 1: // '\001'
            return "";
        }
        charCount--;
        readUtf8Chars(charCount);
        return new String(chars, 0, charCount);
    }

    public StringBuilder readStringBuilder()
    {
        if(!readVarIntFlag())
            return new StringBuilder(readAsciiString());
        int charCount = readVarIntFlag(true);
        switch(charCount)
        {
        case 0: // '\0'
            return null;

        case 1: // '\001'
            return new StringBuilder("");
        }
        charCount--;
        readUtf8Chars(charCount);
        StringBuilder builder = new StringBuilder(charCount);
        builder.append(chars, 0, charCount);
        return builder;
    }

    private void readUtf8Chars(int charCount)
    {
        if(this.chars.length < charCount)
            this.chars = new char[charCount];
        char chars[] = this.chars;
        ByteBuffer byteBuffer = this.byteBuffer;
        int charIndex = 0;
        int count = Math.min(require(1), charCount);
        do
        {
            if(charIndex >= count)
                break;
            int b = byteBuffer.get();
            if(b < 0)
                break;
            chars[charIndex++] = (char)b;
        } while(true);
        position += charIndex;
        if(charIndex < charCount)
        {
            setBufferPosition(byteBuffer, position);
            readUtf8Chars_slow(charCount, charIndex);
        }
    }

    private void readUtf8Chars_slow(int charCount, int charIndex)
    {
        ByteBuffer byteBuffer = this.byteBuffer;
        char chars[] = this.chars;
        for(; charIndex < charCount; charIndex++)
        {
            if(position == limit)
                require(1);
            position++;
            int b = byteBuffer.get() & 0xff;
            switch(b >> 4)
            {
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            default:
                break;

            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
                chars[charIndex] = (char)b;
                break;

            case 12: // '\f'
            case 13: // '\r'
                if(position == limit)
                    require(1);
                position++;
                chars[charIndex] = (char)((b & 0x1f) << 6 | byteBuffer.get() & 0x3f);
                break;

            case 14: // '\016'
                require(2);
                position += 2;
                int b2 = byteBuffer.get();
                int b3 = byteBuffer.get();
                chars[charIndex] = (char)((b & 0xf) << 12 | (b2 & 0x3f) << 6 | b3 & 0x3f);
                break;
            }
        }

    }

    private String readAsciiString()
    {
        char chars[] = this.chars;
        ByteBuffer byteBuffer = this.byteBuffer;
        int charCount = 0;
        for(int n = Math.min(chars.length, limit - position); charCount < n; charCount++)
        {
            int b = byteBuffer.get();
            if((b & 0x80) == 128)
            {
                position = getBufferPosition(byteBuffer);
                chars[charCount] = (char)(b & 0x7f);
                return new String(chars, 0, charCount + 1);
            }
            chars[charCount] = (char)b;
        }

        position = getBufferPosition(byteBuffer);
        return readAscii_slow(charCount);
    }

    private String readAscii_slow(int charCount)
    {
        char chars[] = this.chars;
        ByteBuffer byteBuffer = this.byteBuffer;
        do
        {
            if(position == limit)
                require(1);
            position++;
            int b = byteBuffer.get();
            if(charCount == chars.length)
            {
                char newChars[] = new char[charCount * 2];
                System.arraycopy(chars, 0, newChars, 0, charCount);
                chars = newChars;
                this.chars = newChars;
            }
            if((b & 0x80) == 128)
            {
                chars[charCount] = (char)(b & 0x7f);
                return new String(chars, 0, charCount + 1);
            }
            chars[charCount++] = (char)b;
        } while(true);
    }

    public int[] readInts(int length)
        throws KryoException
    {
        int array[] = new int[length];
        if(optional(length << 2) == length << 2)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16 | (byteBuffer.get() & 0xff) << 24;

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readInt();

        }
        return array;
    }

    public long[] readLongs(int length)
        throws KryoException
    {
        long array[] = new long[length];
        if(optional(length << 3) == length << 3)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = (long)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16) | (long)(byteBuffer.get() & 0xff) << 24 | (long)(byteBuffer.get() & 0xff) << 32 | (long)(byteBuffer.get() & 0xff) << 40 | (long)(byteBuffer.get() & 0xff) << 48 | (long)byteBuffer.get() << 56;

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readLong();

        }
        return array;
    }

    public float[] readFloats(int length)
        throws KryoException
    {
        float array[] = new float[length];
        if(optional(length << 2) == length << 2)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = Float.intBitsToFloat(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16 | (byteBuffer.get() & 0xff) << 24);

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readFloat();

        }
        return array;
    }

    public double[] readDoubles(int length)
        throws KryoException
    {
        double array[] = new double[length];
        if(optional(length << 3) == length << 3)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = Double.longBitsToDouble((long)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8 | (byteBuffer.get() & 0xff) << 16) | (long)(byteBuffer.get() & 0xff) << 24 | (long)(byteBuffer.get() & 0xff) << 32 | (long)(byteBuffer.get() & 0xff) << 40 | (long)(byteBuffer.get() & 0xff) << 48 | (long)byteBuffer.get() << 56);

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readDouble();

        }
        return array;
    }

    public short[] readShorts(int length)
        throws KryoException
    {
        short array[] = new short[length];
        if(optional(length << 1) == length << 1)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = (short)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8);

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readShort();

        }
        return array;
    }

    public char[] readChars(int length)
        throws KryoException
    {
        char array[] = new char[length];
        if(optional(length << 1) == length << 1)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = (char)(byteBuffer.get() & 0xff | (byteBuffer.get() & 0xff) << 8);

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readChar();

        }
        return array;
    }

    public boolean[] readBooleans(int length)
        throws KryoException
    {
        boolean array[] = new boolean[length];
        if(optional(length) == length)
        {
            ByteBuffer byteBuffer = this.byteBuffer;
            for(int i = 0; i < length; i++)
                array[i] = byteBuffer.get() != 0;

            position = getBufferPosition(byteBuffer);
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readBoolean();

        }
        return array;
    }

    private static final ByteOrder nativeOrder = ByteOrder.nativeOrder();
    protected ByteBuffer byteBuffer;
    private byte tempBuffer[];

}
