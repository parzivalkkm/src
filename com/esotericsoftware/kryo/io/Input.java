// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Input.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Pool;
import com.esotericsoftware.kryo.util.Util;
import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            KryoBufferUnderflowException

public class Input extends InputStream
    implements com.esotericsoftware.kryo.util.Pool.Poolable
{

    public Input()
    {
        chars = new char[32];
        varEncoding = true;
    }

    public Input(int bufferSize)
    {
        chars = new char[32];
        varEncoding = true;
        capacity = bufferSize;
        buffer = new byte[bufferSize];
    }

    public Input(byte buffer[])
    {
        chars = new char[32];
        varEncoding = true;
        setBuffer(buffer, 0, buffer.length);
    }

    public Input(byte buffer[], int offset, int count)
    {
        chars = new char[32];
        varEncoding = true;
        setBuffer(buffer, offset, count);
    }

    public Input(InputStream inputStream)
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

    public Input(InputStream inputStream, int bufferSize)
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

    public void setBuffer(byte bytes[])
    {
        setBuffer(bytes, 0, bytes.length);
    }

    public void setBuffer(byte bytes[], int offset, int count)
    {
        if(bytes == null)
        {
            throw new IllegalArgumentException("bytes cannot be null.");
        } else
        {
            buffer = bytes;
            position = offset;
            limit = offset + count;
            capacity = bytes.length;
            total = 0L;
            inputStream = null;
            return;
        }
    }

    public byte[] getBuffer()
    {
        return buffer;
    }

    public InputStream getInputStream()
    {
        return inputStream;
    }

    public void setInputStream(InputStream inputStream)
    {
        this.inputStream = inputStream;
        limit = 0;
        reset();
    }

    public boolean getVariableLengthEncoding()
    {
        return varEncoding;
    }

    public void setVariableLengthEncoding(boolean varEncoding)
    {
        this.varEncoding = varEncoding;
    }

    public long total()
    {
        return total + (long)position;
    }

    public void setTotal(long total)
    {
        this.total = total;
    }

    public int position()
    {
        return position;
    }

    public void setPosition(int position)
    {
        this.position = position;
    }

    public int limit()
    {
        return limit;
    }

    public void setLimit(int limit)
    {
        this.limit = limit;
    }

    public void reset()
    {
        position = 0;
        total = 0L;
    }

    public void skip(int count)
        throws KryoException
    {
        int skipCount = Math.min(limit - position, count);
        do
        {
            position += skipCount;
            count -= skipCount;
            if(count != 0)
            {
                skipCount = Math.min(count, capacity);
                require(skipCount);
            } else
            {
                return;
            }
        } while(true);
    }

    protected int fill(byte buffer[], int offset, int count)
        throws KryoException
    {
        if(inputStream == null)
            return -1;
        try
        {
            return inputStream.read(buffer, offset, count);
        }
        catch(IOException ex)
        {
            throw new KryoException(ex);
        }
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
            int count = fill(buffer, limit, capacity - limit);
            if(count == -1)
                throw new KryoBufferUnderflowException("Buffer underflow.");
            remaining += count;
            if(remaining >= required)
            {
                limit += count;
                return remaining;
            }
        }
        System.arraycopy(buffer, position, buffer, 0, remaining);
        total += position;
        position = 0;
        do
        {
            int count = fill(buffer, remaining, capacity - remaining);
            if(count == -1)
            {
                if(remaining < required)
                    throw new KryoBufferUnderflowException("Buffer underflow.");
                break;
            }
            remaining += count;
        } while(remaining < required);
        limit = remaining;
        return remaining;
    }

    protected int optional(int optional)
        throws KryoException
    {
        int remaining = limit - position;
        if(remaining >= optional)
            return optional;
        optional = Math.min(optional, capacity);
        int count = fill(buffer, limit, capacity - limit);
        if(count == -1)
            return remaining != 0 ? Math.min(remaining, optional) : -1;
        remaining += count;
        if(remaining >= optional)
        {
            limit += count;
            return optional;
        }
        System.arraycopy(buffer, position, buffer, 0, remaining);
        total += position;
        position = 0;
        do
        {
            count = fill(buffer, remaining, capacity - remaining);
            if(count == -1)
                break;
            remaining += count;
        } while(remaining < optional);
        limit = remaining;
        return remaining != 0 ? Math.min(remaining, optional) : -1;
    }

    public boolean end()
    {
        return optional(1) <= 0;
    }

    public int available()
        throws IOException
    {
        return (limit - position) + (inputStream == null ? 0 : inputStream.available());
    }

    public int read()
        throws KryoException
    {
        if(optional(1) <= 0)
            return -1;
        else
            return buffer[position++] & 0xff;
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
            System.arraycopy(buffer, position, bytes, offset, copyCount);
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

    public byte readByte()
        throws KryoException
    {
        if(position == limit)
            require(1);
        return buffer[position++];
    }

    public int readByteUnsigned()
        throws KryoException
    {
        if(position == limit)
            require(1);
        return buffer[position++] & 0xff;
    }

    public byte[] readBytes(int length)
        throws KryoException
    {
        byte bytes[] = new byte[length];
        readBytes(bytes, 0, length);
        return bytes;
    }

    public void readBytes(byte bytes[])
        throws KryoException
    {
        readBytes(bytes, 0, bytes.length);
    }

    public void readBytes(byte bytes[], int offset, int count)
        throws KryoException
    {
        if(bytes == null)
            throw new IllegalArgumentException("bytes cannot be null.");
        int copyCount = Math.min(limit - position, count);
        do
        {
            System.arraycopy(buffer, position, bytes, offset, copyCount);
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
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 4;
        return buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16 | (buffer[p + 3] & 0xff) << 24;
    }

    public int readInt(boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
            return readVarInt(optimizePositive);
        else
            return readInt();
    }

    public boolean canReadInt()
        throws KryoException
    {
        if(varEncoding)
            return canReadVarInt();
        if(limit - position >= 4)
            return true;
        else
            return optional(4) == 4;
    }

    public int readVarInt(boolean optimizePositive)
        throws KryoException
    {
        if(require(1) < 5)
            return readVarInt_slow(optimizePositive);
        int b = this.buffer[position++];
        int result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            byte buffer[] = this.buffer;
            int p = position;
            b = buffer[p++];
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                b = buffer[p++];
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    b = buffer[p++];
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        b = buffer[p++];
                        result |= (b & 0x7f) << 28;
                    }
                }
            }
            position = p;
        }
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    private int readVarInt_slow(boolean optimizePositive)
    {
        int b = this.buffer[position++];
        int result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            if(position == limit)
                require(1);
            byte buffer[] = this.buffer;
            b = buffer[position++];
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                b = buffer[position++];
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    b = buffer[position++];
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        b = buffer[position++];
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
        byte buffer[] = this.buffer;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        return p != limit;
    }

    public boolean readVarIntFlag()
    {
        if(position == limit)
            require(1);
        return (buffer[position] & 0x80) != 0;
    }

    public int readVarIntFlag(boolean optimizePositive)
    {
        if(require(1) < 5)
            return readVarIntFlag_slow(optimizePositive);
        int b = this.buffer[position++];
        int result = b & 0x3f;
        if((b & 0x40) != 0)
        {
            byte buffer[] = this.buffer;
            int p = position;
            b = buffer[p++];
            result |= (b & 0x7f) << 6;
            if((b & 0x80) != 0)
            {
                b = buffer[p++];
                result |= (b & 0x7f) << 13;
                if((b & 0x80) != 0)
                {
                    b = buffer[p++];
                    result |= (b & 0x7f) << 20;
                    if((b & 0x80) != 0)
                    {
                        b = buffer[p++];
                        result |= (b & 0x7f) << 27;
                    }
                }
            }
            position = p;
        }
        return optimizePositive ? result : result >>> 1 ^ -(result & 1);
    }

    private int readVarIntFlag_slow(boolean optimizePositive)
    {
        int b = this.buffer[position++];
        int result = b & 0x3f;
        if((b & 0x40) != 0)
        {
            if(position == limit)
                require(1);
            byte buffer[] = this.buffer;
            b = buffer[position++];
            result |= (b & 0x7f) << 6;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                b = buffer[position++];
                result |= (b & 0x7f) << 13;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    b = buffer[position++];
                    result |= (b & 0x7f) << 20;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        b = buffer[position++];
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
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 8;
        return (long)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16) | (long)(buffer[p + 3] & 0xff) << 24 | (long)(buffer[p + 4] & 0xff) << 32 | (long)(buffer[p + 5] & 0xff) << 40 | (long)(buffer[p + 6] & 0xff) << 48 | (long)buffer[p + 7] << 56;
    }

    public long readLong(boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
            return readVarLong(optimizePositive);
        else
            return readLong();
    }

    public long readVarLong(boolean optimizePositive)
        throws KryoException
    {
        if(require(1) < 9)
            return readVarLong_slow(optimizePositive);
        int p = position;
        int b = this.buffer[p++];
        long result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            byte buffer[] = this.buffer;
            b = buffer[p++];
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                b = buffer[p++];
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    b = buffer[p++];
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        b = buffer[p++];
                        result |= (long)(b & 0x7f) << 28;
                        if((b & 0x80) != 0)
                        {
                            b = buffer[p++];
                            result |= (long)(b & 0x7f) << 35;
                            if((b & 0x80) != 0)
                            {
                                b = buffer[p++];
                                result |= (long)(b & 0x7f) << 42;
                                if((b & 0x80) != 0)
                                {
                                    b = buffer[p++];
                                    result |= (long)(b & 0x7f) << 49;
                                    if((b & 0x80) != 0)
                                    {
                                        b = buffer[p++];
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        position = p;
        return optimizePositive ? result : result >>> 1 ^ -(result & 1L);
    }

    private long readVarLong_slow(boolean optimizePositive)
    {
        int b = this.buffer[position++];
        long result = b & 0x7f;
        if((b & 0x80) != 0)
        {
            if(position == limit)
                require(1);
            byte buffer[] = this.buffer;
            b = buffer[position++];
            result |= (b & 0x7f) << 7;
            if((b & 0x80) != 0)
            {
                if(position == limit)
                    require(1);
                b = buffer[position++];
                result |= (b & 0x7f) << 14;
                if((b & 0x80) != 0)
                {
                    if(position == limit)
                        require(1);
                    b = buffer[position++];
                    result |= (b & 0x7f) << 21;
                    if((b & 0x80) != 0)
                    {
                        if(position == limit)
                            require(1);
                        b = buffer[position++];
                        result |= (long)(b & 0x7f) << 28;
                        if((b & 0x80) != 0)
                        {
                            if(position == limit)
                                require(1);
                            b = buffer[position++];
                            result |= (long)(b & 0x7f) << 35;
                            if((b & 0x80) != 0)
                            {
                                if(position == limit)
                                    require(1);
                                b = buffer[position++];
                                result |= (long)(b & 0x7f) << 42;
                                if((b & 0x80) != 0)
                                {
                                    if(position == limit)
                                        require(1);
                                    b = buffer[position++];
                                    result |= (long)(b & 0x7f) << 49;
                                    if((b & 0x80) != 0)
                                    {
                                        if(position == limit)
                                            require(1);
                                        b = buffer[position++];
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

    public boolean canReadLong()
        throws KryoException
    {
        if(varEncoding)
            return canReadVarLong();
        if(limit - position >= 8)
            return true;
        else
            return optional(8) == 8;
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
        byte buffer[] = this.buffer;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        if(p == limit)
            return false;
        if((buffer[p++] & 0x80) == 0)
            return true;
        return p != limit;
    }

    public float readFloat()
        throws KryoException
    {
        require(4);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 4;
        return Float.intBitsToFloat(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16 | (buffer[p + 3] & 0xff) << 24);
    }

    public float readVarFloat(float precision, boolean optimizePositive)
        throws KryoException
    {
        return (float)readVarInt(optimizePositive) / precision;
    }

    public double readDouble()
        throws KryoException
    {
        require(8);
        byte buffer[] = this.buffer;
        int p = position;
        position = p + 8;
        return Double.longBitsToDouble((long)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16) | (long)(buffer[p + 3] & 0xff) << 24 | (long)(buffer[p + 4] & 0xff) << 32 | (long)(buffer[p + 5] & 0xff) << 40 | (long)(buffer[p + 6] & 0xff) << 48 | (long)buffer[p + 7] << 56);
    }

    public double readVarDouble(double precision, boolean optimizePositive)
        throws KryoException
    {
        return (double)readVarLong(optimizePositive) / precision;
    }

    public short readShort()
        throws KryoException
    {
        require(2);
        int p = position;
        position = p + 2;
        return (short)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8);
    }

    public int readShortUnsigned()
        throws KryoException
    {
        require(2);
        int p = position;
        position = p + 2;
        return buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8;
    }

    public char readChar()
        throws KryoException
    {
        require(2);
        int p = position;
        position = p + 2;
        return (char)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8);
    }

    public boolean readBoolean()
        throws KryoException
    {
        if(position == limit)
            require(1);
        return buffer[position++] == 1;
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
            return new StringBuilder(0);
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
        byte buffer[] = this.buffer;
        char chars[] = this.chars;
        int charIndex = 0;
        int count = Math.min(require(1), charCount);
        int p = position;
        do
        {
            if(charIndex >= count)
                break;
            int b = buffer[p++];
            if(b < 0)
            {
                p--;
                break;
            }
            chars[charIndex++] = (char)b;
        } while(true);
        position = p;
        if(charIndex < charCount)
            readUtf8Chars_slow(charCount, charIndex);
    }

    private void readUtf8Chars_slow(int charCount, int charIndex)
    {
        char chars[] = this.chars;
        byte buffer[] = this.buffer;
        for(; charIndex < charCount; charIndex++)
        {
            if(position == limit)
                require(1);
            int b = buffer[position++] & 0xff;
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
                chars[charIndex] = (char)((b & 0x1f) << 6 | buffer[position++] & 0x3f);
                break;

            case 14: // '\016'
                require(2);
                int p = position;
                position = p + 2;
                chars[charIndex] = (char)((b & 0xf) << 12 | (buffer[p] & 0x3f) << 6 | buffer[p + 1] & 0x3f);
                break;
            }
        }

    }

    private String readAsciiString()
    {
        char chars[] = this.chars;
        byte buffer[] = this.buffer;
        int p = position;
        int charCount = 0;
        for(int n = Math.min(chars.length, limit - position); charCount < n;)
        {
            int b = buffer[p];
            if((b & 0x80) == 128)
            {
                position = p + 1;
                chars[charCount] = (char)(b & 0x7f);
                return new String(chars, 0, charCount + 1);
            }
            chars[charCount] = (char)b;
            charCount++;
            p++;
        }

        position = p;
        return readAscii_slow(charCount);
    }

    private String readAscii_slow(int charCount)
    {
        char chars[] = this.chars;
        byte buffer[] = this.buffer;
        do
        {
            if(position == limit)
                require(1);
            int b = buffer[position++];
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
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16 | (buffer[p + 3] & 0xff) << 24;
                i++;
                p += 4;
            }

            position = p;
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readInt();

        }
        return array;
    }

    public int[] readInts(int length, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            int array[] = new int[length];
            for(int i = 0; i < length; i++)
                array[i] = readVarInt(optimizePositive);

            return array;
        } else
        {
            return readInts(length);
        }
    }

    public long[] readLongs(int length)
        throws KryoException
    {
        long array[] = new long[length];
        if(optional(length << 3) == length << 3)
        {
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = (long)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16) | (long)(buffer[p + 3] & 0xff) << 24 | (long)(buffer[p + 4] & 0xff) << 32 | (long)(buffer[p + 5] & 0xff) << 40 | (long)(buffer[p + 6] & 0xff) << 48 | (long)buffer[p + 7] << 56;
                i++;
                p += 8;
            }

            position = p;
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readLong();

        }
        return array;
    }

    public long[] readLongs(int length, boolean optimizePositive)
        throws KryoException
    {
        if(varEncoding)
        {
            long array[] = new long[length];
            for(int i = 0; i < length; i++)
                array[i] = readVarLong(optimizePositive);

            return array;
        } else
        {
            return readLongs(length);
        }
    }

    public float[] readFloats(int length)
        throws KryoException
    {
        float array[] = new float[length];
        if(optional(length << 2) == length << 2)
        {
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = Float.intBitsToFloat(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16 | (buffer[p + 3] & 0xff) << 24);
                i++;
                p += 4;
            }

            position = p;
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
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = Double.longBitsToDouble((long)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16) | (long)(buffer[p + 3] & 0xff) << 24 | (long)(buffer[p + 4] & 0xff) << 32 | (long)(buffer[p + 5] & 0xff) << 40 | (long)(buffer[p + 6] & 0xff) << 48 | (long)buffer[p + 7] << 56);
                i++;
                p += 8;
            }

            position = p;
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
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = (short)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8);
                i++;
                p += 2;
            }

            position = p;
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
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = (char)(buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8);
                i++;
                p += 2;
            }

            position = p;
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
            byte buffer[] = this.buffer;
            int p = position;
            for(int i = 0; i < length;)
            {
                array[i] = buffer[p] != 0;
                i++;
                p++;
            }

            position = p;
        } else
        {
            for(int i = 0; i < length; i++)
                array[i] = readBoolean();

        }
        return array;
    }

    protected byte buffer[];
    protected int position;
    protected int capacity;
    protected int limit;
    protected long total;
    protected char chars[];
    protected InputStream inputStream;
    protected boolean varEncoding;
}
