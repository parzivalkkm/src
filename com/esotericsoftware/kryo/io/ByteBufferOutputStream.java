// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteBufferOutputStream.java

package com.esotericsoftware.kryo.io;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public class ByteBufferOutputStream extends OutputStream
{

    public ByteBufferOutputStream()
    {
    }

    public ByteBufferOutputStream(int bufferSize)
    {
        this(ByteBuffer.allocate(bufferSize));
    }

    public ByteBufferOutputStream(ByteBuffer byteBuffer)
    {
        this.byteBuffer = byteBuffer;
    }

    public ByteBuffer getByteBuffer()
    {
        return byteBuffer;
    }

    public void setByteBuffer(ByteBuffer byteBuffer)
    {
        this.byteBuffer = byteBuffer;
    }

    public void write(int b)
        throws IOException
    {
        if(!byteBuffer.hasRemaining())
            flush();
        byteBuffer.put((byte)b);
    }

    public void write(byte bytes[], int offset, int length)
        throws IOException
    {
        if(byteBuffer.remaining() < length)
            flush();
        byteBuffer.put(bytes, offset, length);
    }

    private ByteBuffer byteBuffer;
}
