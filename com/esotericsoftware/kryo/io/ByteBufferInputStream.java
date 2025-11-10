// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteBufferInputStream.java

package com.esotericsoftware.kryo.io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class ByteBufferInputStream extends InputStream
{

    public ByteBufferInputStream()
    {
    }

    public ByteBufferInputStream(int bufferSize)
    {
        this(ByteBuffer.allocate(bufferSize));
        flipBuffer(byteBuffer);
    }

    public ByteBufferInputStream(ByteBuffer byteBuffer)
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

    public int read()
        throws IOException
    {
        if(!byteBuffer.hasRemaining())
            return -1;
        else
            return byteBuffer.get() & 0xff;
    }

    public int read(byte bytes[], int offset, int length)
        throws IOException
    {
        if(length == 0)
            return 0;
        int count = Math.min(byteBuffer.remaining(), length);
        if(count == 0)
        {
            return -1;
        } else
        {
            byteBuffer.get(bytes, offset, count);
            return count;
        }
    }

    public int available()
        throws IOException
    {
        return byteBuffer.remaining();
    }

    private void flipBuffer(Buffer buffer)
    {
        buffer.flip();
    }

    private ByteBuffer byteBuffer;
}
