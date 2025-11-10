// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableByteBufferInputStream.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

// Referenced classes of package com.google.protobuf:
//            Internal, UnsafeUtil

class IterableByteBufferInputStream extends InputStream
{

    IterableByteBufferInputStream(Iterable data)
    {
        iterator = data.iterator();
        dataSize = 0;
        for(Iterator iterator1 = data.iterator(); iterator1.hasNext();)
        {
            ByteBuffer unused = (ByteBuffer)iterator1.next();
            dataSize++;
        }

        currentIndex = -1;
        if(!getNextByteBuffer())
        {
            currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
            currentIndex = 0;
            currentByteBufferPos = 0;
            currentAddress = 0L;
        }
    }

    private boolean getNextByteBuffer()
    {
        currentIndex++;
        if(!iterator.hasNext())
            return false;
        currentByteBuffer = (ByteBuffer)iterator.next();
        currentByteBufferPos = currentByteBuffer.position();
        if(currentByteBuffer.hasArray())
        {
            hasArray = true;
            currentArray = currentByteBuffer.array();
            currentArrayOffset = currentByteBuffer.arrayOffset();
        } else
        {
            hasArray = false;
            currentAddress = UnsafeUtil.addressOffset(currentByteBuffer);
            currentArray = null;
        }
        return true;
    }

    private void updateCurrentByteBufferPos(int numberOfBytesRead)
    {
        currentByteBufferPos += numberOfBytesRead;
        if(currentByteBufferPos == currentByteBuffer.limit())
            getNextByteBuffer();
    }

    public int read()
        throws IOException
    {
        if(currentIndex == dataSize)
            return -1;
        if(hasArray)
        {
            int result = currentArray[currentByteBufferPos + currentArrayOffset] & 0xff;
            updateCurrentByteBufferPos(1);
            return result;
        } else
        {
            int result = UnsafeUtil.getByte((long)currentByteBufferPos + currentAddress) & 0xff;
            updateCurrentByteBufferPos(1);
            return result;
        }
    }

    public int read(byte output[], int offset, int length)
        throws IOException
    {
        if(currentIndex == dataSize)
            return -1;
        int remaining = currentByteBuffer.limit() - currentByteBufferPos;
        if(length > remaining)
            length = remaining;
        if(hasArray)
        {
            System.arraycopy(currentArray, currentByteBufferPos + currentArrayOffset, output, offset, length);
            updateCurrentByteBufferPos(length);
        } else
        {
            int prevPos = currentByteBuffer.position();
            currentByteBuffer.position(currentByteBufferPos);
            currentByteBuffer.get(output, offset, length);
            currentByteBuffer.position(prevPos);
            updateCurrentByteBufferPos(length);
        }
        return length;
    }

    private Iterator iterator;
    private ByteBuffer currentByteBuffer;
    private int dataSize;
    private int currentIndex;
    private int currentByteBufferPos;
    private boolean hasArray;
    private byte currentArray[];
    private int currentArrayOffset;
    private long currentAddress;
}
