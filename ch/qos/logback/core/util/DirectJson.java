// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectJson.java

package ch.qos.logback.core.util;

import java.math.BigDecimal;
import java.nio.ByteBuffer;

public final class DirectJson
{

    public DirectJson()
    {
        buffer = ByteBuffer.allocateDirect(1024);
    }

    public void openObject()
    {
        buffer.put((byte)123);
    }

    public void openArray()
    {
        buffer.put((byte)91);
    }

    public void openObject(String str)
    {
        writeString(str);
        writeEntrySep();
        buffer.put((byte)123);
    }

    public void openArray(String str)
    {
        writeString(str);
        writeEntrySep();
        buffer.put((byte)91);
    }

    public void closeObject()
    {
        int target = buffer.position() - 1;
        if(44 == buffer.get(target))
            buffer.put(target, (byte)125);
        else
            buffer.put((byte)125);
    }

    public void closeArray()
    {
        int target = buffer.position() - 1;
        if(44 == buffer.get(target))
            buffer.put(target, (byte)93);
        else
            buffer.put((byte)93);
    }

    public void writeRaw(String str)
    {
        for(int i = 0; i < str.length(); i++)
        {
            int chr = str.codePointAt(i);
            switch(chr)
            {
            case 92: // '\\'
                buffer.put(ESCAPE);
                break;

            case 10: // '\n'
                buffer.put(NEWLINE);
                break;

            case 13: // '\r'
                buffer.put(LINEBREAK);
                break;

            case 9: // '\t'
                buffer.put(TAB);
                break;

            default:
                if(chr >= 128 && chr <= 0x10ffff)
                {
                    buffer.put(String.valueOf(str.charAt(i)).getBytes());
                    break;
                }
                if(chr > 31)
                    buffer.put((byte)chr);
                break;
            }
        }

    }

    public void writeRaw(char chr)
    {
        buffer.put((byte)chr);
    }

    public void writeRaw(byte chr[])
    {
        buffer.put(chr);
    }

    public void writeQuote()
    {
        buffer.put((byte)34);
    }

    public void writeString(String str)
    {
        checkSpace(str.length() + 3);
        buffer.put((byte)34);
        writeRaw(str);
        buffer.put((byte)34);
        buffer.put((byte)44);
    }

    public void writeSep()
    {
        buffer.put((byte)44);
    }

    public void writeNumberRaw(long data)
    {
        int pos = buffer.position();
        int sz = (int)Math.log10(data) + 1;
        long dataPointer = data;
        for(int i = sz - 1; i >= 0; i--)
        {
            byte chr = (byte)(int)(dataPointer % 10L);
            dataPointer /= 10L;
            chr += 48;
            buffer.put(pos + i, chr);
        }

        buffer.position(pos + sz);
    }

    public void writeNumber(long data)
    {
        int pos = buffer.position();
        int sz = data != 0L ? (int)Math.log10(data) + 1 : 1;
        long dataPointer = data;
        for(int i = sz - 1; i >= 0; i--)
        {
            byte chr = (byte)(int)(dataPointer % 10L);
            dataPointer /= 10L;
            chr += 48;
            buffer.put(pos + i, chr);
        }

        buffer.position(pos + sz);
        buffer.put((byte)44);
    }

    public void writeNumber(double data)
    {
        int pos = buffer.position();
        long whole = (long)data;
        int sz = (int)Math.log10(whole) + 1;
        for(int i = sz - 1; i >= 0; i--)
        {
            byte chr = (byte)(int)(whole % 10L);
            whole /= 10L;
            chr += 48;
            buffer.put(pos + i, chr);
        }

        buffer.position(pos + sz);
        buffer.put((byte)46);
        pos = buffer.position();
        BigDecimal fractional = BigDecimal.valueOf(data).remainder(BigDecimal.ONE);
        int decs = 0;
        byte chr;
        for(; !fractional.equals(BigDecimal.ZERO); buffer.put(chr))
        {
            fractional = fractional.movePointRight(1);
            chr = (byte)(fractional.intValue() + 48);
            fractional = fractional.remainder(BigDecimal.ONE);
            decs++;
        }

        buffer.position(pos + decs);
        buffer.put((byte)44);
    }

    public void writeEntrySep()
    {
        buffer.put(buffer.position() - 1, (byte)58);
    }

    public void writeStringValue(String key, String value)
    {
        writeString(key);
        writeEntrySep();
        writeString(value);
    }

    public void writeNumberValue(String key, long value)
    {
        writeString(key);
        writeEntrySep();
        writeNumber(value);
    }

    public void writeNumberValue(String key, double value)
    {
        writeString(key);
        writeEntrySep();
        writeNumber(value);
    }

    public void writeBoolean(boolean value)
    {
        buffer.put(value ? TRUE : FALSE);
        buffer.put((byte)44);
    }

    public void writeNull()
    {
        buffer.put(NULL);
        buffer.put((byte)44);
    }

    public void checkSpace(int size)
    {
        if(buffer.position() + size >= buffer.capacity())
        {
            int newSize = (buffer.capacity() + size) * 2;
            ByteBuffer newBuffer = ByteBuffer.allocateDirect(newSize);
            buffer.flip();
            newBuffer.put(buffer);
            buffer = newBuffer;
        }
    }

    public byte[] flush()
    {
        byte result[] = new byte[buffer.position()];
        buffer.flip();
        buffer.get(result);
        buffer.clear();
        return result;
    }

    private static final int INITIAL_BUFFER_SIZE = 1024;
    private static final byte QUOTE = 34;
    private static final byte ENTRY_SEP = 58;
    private static final byte KV_SEP = 44;
    private static final byte DOT = 46;
    private static final byte OPEN_OBJ = 123;
    private static final byte CLOSE_OBJ = 125;
    private static final byte OPEN_ARR = 91;
    private static final byte CLOSE_ARR = 93;
    private static final byte NEWLINE[] = {
        92, 110
    };
    private static final byte ESCAPE[] = {
        92, 92
    };
    private static final byte LINEBREAK[] = {
        92, 114
    };
    private static final byte TAB[] = {
        92, 116
    };
    private static final byte TRUE[] = {
        116, 114, 117, 101
    };
    private static final byte FALSE[] = {
        102, 97, 108, 115, 101
    };
    private static final byte NULL[] = {
        110, 117, 108, 108
    };
    private ByteBuffer buffer;

}
