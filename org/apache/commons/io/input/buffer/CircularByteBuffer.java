// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CircularByteBuffer.java

package org.apache.commons.io.input.buffer;

import java.util.Objects;
import org.apache.commons.io.IOUtils;

public class CircularByteBuffer
{

    public CircularByteBuffer(int pSize)
    {
        buffer = new byte[pSize];
        startOffset = 0;
        endOffset = 0;
        currentNumberOfBytes = 0;
    }

    public CircularByteBuffer()
    {
        this(8192);
    }

    public byte read()
    {
        if(currentNumberOfBytes <= 0)
            throw new IllegalStateException("No bytes available.");
        byte b = buffer[startOffset];
        currentNumberOfBytes--;
        if(++startOffset == buffer.length)
            startOffset = 0;
        return b;
    }

    public void read(byte targetBuffer[], int targetOffset, int length)
    {
        Objects.requireNonNull(targetBuffer);
        if(targetOffset < 0 || targetOffset >= targetBuffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid offset: ").append(targetOffset).toString());
        if(length < 0 || length > buffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid length: ").append(length).toString());
        if(targetOffset + length > targetBuffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("The supplied byte array contains only ").append(targetBuffer.length).append(" bytes, but offset, and length would require ").append((targetOffset + length) - 1).toString());
        if(currentNumberOfBytes < length)
            throw new IllegalStateException((new StringBuilder()).append("Currently, there are only ").append(currentNumberOfBytes).append("in the buffer, not ").append(length).toString());
        int offset = targetOffset;
        for(int i = 0; i < length; i++)
        {
            targetBuffer[offset++] = buffer[startOffset];
            currentNumberOfBytes--;
            if(++startOffset == buffer.length)
                startOffset = 0;
        }

    }

    public void add(byte value)
    {
        if(currentNumberOfBytes >= buffer.length)
            throw new IllegalStateException("No space available");
        buffer[endOffset] = value;
        currentNumberOfBytes++;
        if(++endOffset == buffer.length)
            endOffset = 0;
    }

    public boolean peek(byte sourceBuffer[], int offset, int length)
    {
        Objects.requireNonNull(sourceBuffer, "Buffer");
        if(offset < 0 || offset >= sourceBuffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid offset: ").append(offset).toString());
        if(length < 0 || length > buffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid length: ").append(length).toString());
        if(length < currentNumberOfBytes)
            return false;
        int localOffset = startOffset;
        for(int i = 0; i < length; i++)
        {
            if(buffer[localOffset] != sourceBuffer[i + offset])
                return false;
            if(++localOffset == buffer.length)
                localOffset = 0;
        }

        return true;
    }

    public void add(byte targetBuffer[], int offset, int length)
    {
        Objects.requireNonNull(targetBuffer, "Buffer");
        if(offset < 0 || offset >= targetBuffer.length)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid offset: ").append(offset).toString());
        if(length < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid length: ").append(length).toString());
        if(currentNumberOfBytes + length > buffer.length)
            throw new IllegalStateException("No space available");
        for(int i = 0; i < length; i++)
        {
            buffer[endOffset] = targetBuffer[offset + i];
            if(++endOffset == buffer.length)
                endOffset = 0;
        }

        currentNumberOfBytes += length;
    }

    public boolean hasSpace()
    {
        return currentNumberOfBytes < buffer.length;
    }

    public boolean hasSpace(int count)
    {
        return currentNumberOfBytes + count <= buffer.length;
    }

    public boolean hasBytes()
    {
        return currentNumberOfBytes > 0;
    }

    public int getSpace()
    {
        return buffer.length - currentNumberOfBytes;
    }

    public int getCurrentNumberOfBytes()
    {
        return currentNumberOfBytes;
    }

    public void clear()
    {
        startOffset = 0;
        endOffset = 0;
        currentNumberOfBytes = 0;
    }

    private final byte buffer[];
    private int startOffset;
    private int endOffset;
    private int currentNumberOfBytes;
}
