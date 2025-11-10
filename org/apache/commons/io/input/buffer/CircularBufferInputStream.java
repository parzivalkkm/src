// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CircularBufferInputStream.java

package org.apache.commons.io.input.buffer;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.input.buffer:
//            CircularByteBuffer

public class CircularBufferInputStream extends InputStream
{

    public CircularBufferInputStream(InputStream inputStream, int bufferSize)
    {
        if(bufferSize <= 0)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid bufferSize: ").append(bufferSize).toString());
        } else
        {
            in = (InputStream)Objects.requireNonNull(inputStream, "inputStream");
            buffer = new CircularByteBuffer(bufferSize);
            this.bufferSize = bufferSize;
            eofSeen = false;
            return;
        }
    }

    public CircularBufferInputStream(InputStream inputStream)
    {
        this(inputStream, 8192);
    }

    protected void fillBuffer()
        throws IOException
    {
        if(eofSeen)
            return;
        int space = buffer.getSpace();
        byte buf[] = new byte[space];
        do
        {
            if(space <= 0)
                break;
            int res = in.read(buf, 0, space);
            if(res == -1)
            {
                eofSeen = true;
                return;
            }
            if(res > 0)
            {
                buffer.add(buf, 0, res);
                space -= res;
            }
        } while(true);
    }

    protected boolean haveBytes(int count)
        throws IOException
    {
        if(buffer.getCurrentNumberOfBytes() < count)
            fillBuffer();
        return buffer.hasBytes();
    }

    public int read()
        throws IOException
    {
        if(!haveBytes(1))
            return -1;
        else
            return buffer.read();
    }

    public int read(byte buffer[])
        throws IOException
    {
        return read(buffer, 0, buffer.length);
    }

    public int read(byte targetBuffer[], int offset, int length)
        throws IOException
    {
        Objects.requireNonNull(targetBuffer, "Buffer");
        if(offset < 0)
            throw new IllegalArgumentException("Offset must not be negative");
        if(length < 0)
            throw new IllegalArgumentException("Length must not be negative");
        if(!haveBytes(length))
            return -1;
        int result = Math.min(length, buffer.getCurrentNumberOfBytes());
        for(int i = 0; i < result; i++)
            targetBuffer[offset + i] = buffer.read();

        return result;
    }

    public void close()
        throws IOException
    {
        in.close();
        eofSeen = true;
        buffer.clear();
    }

    protected final InputStream in;
    protected final CircularByteBuffer buffer;
    protected final int bufferSize;
    private boolean eofSeen;
}
