// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PeekableInputStream.java

package org.apache.commons.io.input.buffer;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

// Referenced classes of package org.apache.commons.io.input.buffer:
//            CircularBufferInputStream, CircularByteBuffer

public class PeekableInputStream extends CircularBufferInputStream
{

    public PeekableInputStream(InputStream inputStream, int bufferSize)
    {
        super(inputStream, bufferSize);
    }

    public PeekableInputStream(InputStream inputStream)
    {
        super(inputStream);
    }

    public boolean peek(byte sourceBuffer[])
        throws IOException
    {
        Objects.requireNonNull(sourceBuffer, "Buffer");
        if(sourceBuffer.length > bufferSize)
            throw new IllegalArgumentException((new StringBuilder()).append("Peek request size of ").append(sourceBuffer.length).append(" bytes exceeds buffer size of ").append(bufferSize).append(" bytes").toString());
        if(buffer.getCurrentNumberOfBytes() < sourceBuffer.length)
            fillBuffer();
        return buffer.peek(sourceBuffer, 0, sourceBuffer.length);
    }

    public boolean peek(byte sourceBuffer[], int offset, int length)
        throws IOException
    {
        Objects.requireNonNull(sourceBuffer, "Buffer");
        if(sourceBuffer.length > bufferSize)
            throw new IllegalArgumentException((new StringBuilder()).append("Peek request size of ").append(sourceBuffer.length).append(" bytes exceeds buffer size of ").append(bufferSize).append(" bytes").toString());
        if(buffer.getCurrentNumberOfBytes() < sourceBuffer.length)
            fillBuffer();
        return buffer.peek(sourceBuffer, offset, length);
    }
}
