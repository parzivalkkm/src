// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoDataInput.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import java.io.*;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            Input

public class KryoDataInput
    implements DataInput, AutoCloseable
{

    public KryoDataInput(Input input)
    {
        this.input = input;
    }

    public void setInput(Input input)
    {
        this.input = input;
    }

    public void readFully(byte b[])
        throws IOException
    {
        readFully(b, 0, b.length);
    }

    public void readFully(byte b[], int off, int len)
        throws IOException
    {
        try
        {
            input.readBytes(b, off, len);
        }
        catch(KryoException ex)
        {
            throw new EOFException(ex.getMessage());
        }
    }

    public int skipBytes(int n)
        throws IOException
    {
        return (int)input.skip(n);
    }

    public boolean readBoolean()
        throws IOException
    {
        return input.readBoolean();
    }

    public byte readByte()
        throws IOException
    {
        return input.readByte();
    }

    public int readUnsignedByte()
        throws IOException
    {
        return input.readByteUnsigned();
    }

    public short readShort()
        throws IOException
    {
        return input.readShort();
    }

    public int readUnsignedShort()
        throws IOException
    {
        return input.readShortUnsigned();
    }

    public char readChar()
        throws IOException
    {
        return input.readChar();
    }

    public int readInt()
        throws IOException
    {
        return input.readInt();
    }

    public long readLong()
        throws IOException
    {
        return input.readLong();
    }

    public float readFloat()
        throws IOException
    {
        return input.readFloat();
    }

    public double readDouble()
        throws IOException
    {
        return input.readDouble();
    }

    /**
     * @deprecated Method readLine is deprecated
     */

    public String readLine()
        throws UnsupportedOperationException
    {
        throw new UnsupportedOperationException();
    }

    public String readUTF()
        throws IOException
    {
        return input.readString();
    }

    public void close()
        throws Exception
    {
        input.close();
    }

    protected Input input;
}
