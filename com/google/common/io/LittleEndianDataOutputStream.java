// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LittleEndianDataOutputStream.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import java.io.*;

public final class LittleEndianDataOutputStream extends FilterOutputStream
    implements DataOutput
{

    public LittleEndianDataOutputStream(OutputStream out)
    {
        super(new DataOutputStream((OutputStream)Preconditions.checkNotNull(out)));
    }

    public void write(byte b[], int off, int len)
        throws IOException
    {
        out.write(b, off, len);
    }

    public void writeBoolean(boolean v)
        throws IOException
    {
        ((DataOutputStream)out).writeBoolean(v);
    }

    public void writeByte(int v)
        throws IOException
    {
        ((DataOutputStream)out).writeByte(v);
    }

    /**
     * @deprecated Method writeBytes is deprecated
     */

    public void writeBytes(String s)
        throws IOException
    {
        ((DataOutputStream)out).writeBytes(s);
    }

    public void writeChar(int v)
        throws IOException
    {
        writeShort(v);
    }

    public void writeChars(String s)
        throws IOException
    {
        for(int i = 0; i < s.length(); i++)
            writeChar(s.charAt(i));

    }

    public void writeDouble(double v)
        throws IOException
    {
        writeLong(Double.doubleToLongBits(v));
    }

    public void writeFloat(float v)
        throws IOException
    {
        writeInt(Float.floatToIntBits(v));
    }

    public void writeInt(int v)
        throws IOException
    {
        out.write(0xff & v);
        out.write(0xff & v >> 8);
        out.write(0xff & v >> 16);
        out.write(0xff & v >> 24);
    }

    public void writeLong(long v)
        throws IOException
    {
        byte bytes[] = Longs.toByteArray(Long.reverseBytes(v));
        write(bytes, 0, bytes.length);
    }

    public void writeShort(int v)
        throws IOException
    {
        out.write(0xff & v);
        out.write(0xff & v >> 8);
    }

    public void writeUTF(String str)
        throws IOException
    {
        ((DataOutputStream)out).writeUTF(str);
    }

    public void close()
        throws IOException
    {
        out.close();
    }
}
