// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryDeferredOutputStream.java

package org.jf.dexlib2.writer.io;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package org.jf.dexlib2.writer.io:
//            DeferredOutputStream, DeferredOutputStreamFactory

public class MemoryDeferredOutputStream extends DeferredOutputStream
{

    public MemoryDeferredOutputStream()
    {
        this(16384);
    }

    public MemoryDeferredOutputStream(int bufferSize)
    {
        buffers = Lists.newArrayList();
        currentBuffer = new byte[bufferSize];
    }

    public void writeTo(OutputStream output)
        throws IOException
    {
        byte buffer[];
        for(Iterator iterator = buffers.iterator(); iterator.hasNext(); output.write(buffer))
            buffer = (byte[])iterator.next();

        if(currentPosition > 0)
            output.write(currentBuffer, 0, currentPosition);
        buffers.clear();
        currentPosition = 0;
    }

    public void write(int i)
        throws IOException
    {
        if(remaining() == 0)
        {
            buffers.add(currentBuffer);
            currentBuffer = new byte[currentBuffer.length];
            currentPosition = 0;
        }
        currentBuffer[currentPosition++] = (byte)i;
    }

    public void write(byte bytes[])
        throws IOException
    {
        write(bytes, 0, bytes.length);
    }

    public void write(byte bytes[], int offset, int length)
        throws IOException
    {
        int remaining = remaining();
        int written = 0;
        do
        {
            if(length - written <= 0)
                break;
            int toWrite = Math.min(remaining, length - written);
            System.arraycopy(bytes, offset + written, currentBuffer, currentPosition, toWrite);
            written += toWrite;
            currentPosition += toWrite;
            remaining = remaining();
            if(remaining == 0)
            {
                buffers.add(currentBuffer);
                currentBuffer = new byte[currentBuffer.length];
                currentPosition = 0;
                remaining = currentBuffer.length;
            }
        } while(true);
    }

    private int remaining()
    {
        return currentBuffer.length - currentPosition;
    }

    public static DeferredOutputStreamFactory getFactory()
    {
        return getFactory(16384);
    }

    public static DeferredOutputStreamFactory getFactory(final int bufferSize)
    {
        return new DeferredOutputStreamFactory() {

            public DeferredOutputStream makeDeferredOutputStream()
            {
                return new MemoryDeferredOutputStream(bufferSize);
            }

            final int val$bufferSize;

            
            {
                bufferSize = i;
                super();
            }
        }
;
    }

    private static final int DEFAULT_BUFFER_SIZE = 16384;
    private final List buffers;
    private byte currentBuffer[];
    private int currentPosition;
}
