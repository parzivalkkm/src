// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexDataWriter.java

package org.jf.dexlib2.writer;

import java.io.*;
import org.jf.util.ExceptionWithContext;

public class DexDataWriter extends BufferedOutputStream
{

    public DexDataWriter(OutputStream output, int filePosition)
    {
        this(output, filePosition, 0x40000);
    }

    public DexDataWriter(OutputStream output, int filePosition, int bufferSize)
    {
        super(output, bufferSize);
        tempBuf = new byte[8];
        zeroBuf = new byte[3];
        this.filePosition = filePosition;
    }

    public void write(int b)
        throws IOException
    {
        filePosition++;
        super.write(b);
    }

    public void write(byte b[])
        throws IOException
    {
        write(b, 0, b.length);
    }

    public void write(byte b[], int off, int len)
        throws IOException
    {
        filePosition += len;
        super.write(b, off, len);
    }

    public void writeLong(long value)
        throws IOException
    {
        writeInt((int)value);
        writeInt((int)(value >> 32));
    }

    public static void writeInt(OutputStream out, int value)
        throws IOException
    {
        out.write(value);
        out.write(value >> 8);
        out.write(value >> 16);
        out.write(value >> 24);
    }

    public void writeInt(int value)
        throws IOException
    {
        writeInt(((OutputStream) (this)), value);
    }

    public void writeShort(int value)
        throws IOException
    {
        if(value < -32768 || value > 32767)
        {
            throw new ExceptionWithContext("Short value out of range: %d", new Object[] {
                Integer.valueOf(value)
            });
        } else
        {
            write(value);
            write(value >> 8);
            return;
        }
    }

    public void writeUshort(int value)
        throws IOException
    {
        if(value < 0 || value > 65535)
        {
            throw new ExceptionWithContext("Unsigned short value out of range: %d", new Object[] {
                Integer.valueOf(value)
            });
        } else
        {
            write(value);
            write(value >> 8);
            return;
        }
    }

    public void writeUbyte(int value)
        throws IOException
    {
        if(value < 0 || value > 255)
        {
            throw new ExceptionWithContext("Unsigned byte value out of range: %d", new Object[] {
                Integer.valueOf(value)
            });
        } else
        {
            write(value);
            return;
        }
    }

    public static void writeUleb128(OutputStream out, int value)
        throws IOException
    {
        for(; ((long)value & 0xffffffffL) > 127L; value >>>= 7)
            out.write(value & 0x7f | 0x80);

        out.write(value);
    }

    public void writeUleb128(int value)
        throws IOException
    {
        writeUleb128(((OutputStream) (this)), value);
    }

    public static void writeSleb128(OutputStream out, int value)
        throws IOException
    {
        if(value >= 0)
        {
            for(; value > 63; value >>>= 7)
                out.write(value & 0x7f | 0x80);

            out.write(value & 0x7f);
        } else
        {
            for(; value < -64; value >>= 7)
                out.write(value & 0x7f | 0x80);

            out.write(value & 0x7f);
        }
    }

    public void writeSleb128(int value)
        throws IOException
    {
        writeSleb128(((OutputStream) (this)), value);
    }

    public void writeEncodedValueHeader(int valueType, int valueArg)
        throws IOException
    {
        write(valueType | valueArg << 5);
    }

    public void writeEncodedInt(int valueType, int value)
        throws IOException
    {
        int index = 0;
        if(value >= 0)
            for(; value > 127; value >>= 8)
                tempBuf[index++] = (byte)value;

        else
            for(; value < -128; value >>= 8)
                tempBuf[index++] = (byte)value;

        tempBuf[index++] = (byte)value;
        writeEncodedValueHeader(valueType, index - 1);
        write(tempBuf, 0, index);
    }

    public void writeEncodedLong(int valueType, long value)
        throws IOException
    {
        int index = 0;
        if(value >= 0L)
            for(; value > 127L; value >>= 8)
                tempBuf[index++] = (byte)(int)value;

        else
            for(; value < -128L; value >>= 8)
                tempBuf[index++] = (byte)(int)value;

        tempBuf[index++] = (byte)(int)value;
        writeEncodedValueHeader(valueType, index - 1);
        write(tempBuf, 0, index);
    }

    public void writeEncodedUint(int valueType, int value)
        throws IOException
    {
        int index = 0;
        do
        {
            tempBuf[index++] = (byte)value;
            value >>>= 8;
        } while(value != 0);
        writeEncodedValueHeader(valueType, index - 1);
        write(tempBuf, 0, index);
    }

    public void writeEncodedFloat(int valueType, float value)
        throws IOException
    {
        writeRightZeroExtendedInt(valueType, Float.floatToRawIntBits(value));
    }

    protected void writeRightZeroExtendedInt(int valueType, int value)
        throws IOException
    {
        int index = 3;
        do
        {
            tempBuf[index--] = (byte)((value & 0xff000000) >>> 24);
            value <<= 8;
        } while(value != 0);
        int firstElement = index + 1;
        int encodedLength = 4 - firstElement;
        writeEncodedValueHeader(valueType, encodedLength - 1);
        write(tempBuf, firstElement, encodedLength);
    }

    public void writeEncodedDouble(int valueType, double value)
        throws IOException
    {
        writeRightZeroExtendedLong(valueType, Double.doubleToRawLongBits(value));
    }

    protected void writeRightZeroExtendedLong(int valueType, long value)
        throws IOException
    {
        int index = 7;
        do
        {
            tempBuf[index--] = (byte)(int)((value & 0xff00000000000000L) >>> 56);
            value <<= 8;
        } while(value != 0L);
        int firstElement = index + 1;
        int encodedLength = 8 - firstElement;
        writeEncodedValueHeader(valueType, encodedLength - 1);
        write(tempBuf, firstElement, encodedLength);
    }

    public void writeString(String string)
        throws IOException
    {
        int len = string.length();
        if(tempBuf.length <= string.length() * 3)
            tempBuf = new byte[string.length() * 3];
        byte buf[] = tempBuf;
        int bufPos = 0;
        for(int i = 0; i < len; i++)
        {
            char c = string.charAt(i);
            if(c != 0 && c < '\200')
            {
                buf[bufPos++] = (byte)c;
                continue;
            }
            if(c < '\u0800')
            {
                buf[bufPos++] = (byte)(c >> 6 & 0x1f | 0xc0);
                buf[bufPos++] = (byte)(c & 0x3f | 0x80);
            } else
            {
                buf[bufPos++] = (byte)(c >> 12 & 0xf | 0xe0);
                buf[bufPos++] = (byte)(c >> 6 & 0x3f | 0x80);
                buf[bufPos++] = (byte)(c & 0x3f | 0x80);
            }
        }

        write(buf, 0, bufPos);
    }

    public void align()
        throws IOException
    {
        int zeros = -getPosition() & 3;
        if(zeros > 0)
            write(zeroBuf, 0, zeros);
    }

    public int getPosition()
    {
        return filePosition;
    }

    private int filePosition;
    private byte tempBuf[];
    private byte zeroBuf[];
}
