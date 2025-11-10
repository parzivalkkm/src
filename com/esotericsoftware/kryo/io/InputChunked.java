// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InputChunked.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.minlog.Log;
import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            Input

public class InputChunked extends Input
{

    public InputChunked()
    {
        chunkSize = -1;
    }

    public InputChunked(int bufferSize)
    {
        super(bufferSize);
        chunkSize = -1;
    }

    public InputChunked(InputStream inputStream)
    {
        super(inputStream);
        chunkSize = -1;
    }

    public InputChunked(InputStream inputStream, int bufferSize)
    {
        super(inputStream, bufferSize);
        chunkSize = -1;
    }

    public void setInputStream(InputStream inputStream)
    {
        super.setInputStream(inputStream);
        chunkSize = -1;
    }

    public void setBuffer(byte bytes[], int offset, int count)
    {
        super.setBuffer(bytes, offset, count);
        chunkSize = -1;
    }

    public void reset()
    {
        super.reset();
        chunkSize = -1;
    }

    protected int fill(byte buffer[], int offset, int count)
        throws KryoException
    {
        if(chunkSize == -1)
        {
            if(!readChunkSize())
                return -1;
        } else
        if(chunkSize == 0)
            return -1;
        int actual = super.fill(buffer, offset, Math.min(chunkSize, count));
        chunkSize -= actual;
        if(chunkSize == 0 && !readChunkSize())
            return -1;
        else
            return actual;
    }

    private boolean readChunkSize()
    {
        InputStream inputStream;
        int offset;
        int result;
        inputStream = getInputStream();
        offset = 0;
        result = 0;
_L1:
        int b;
        if(offset >= 32)
            break MISSING_BLOCK_LABEL_116;
        b = inputStream.read();
        if(b == -1)
            return false;
        try
        {
            result |= (b & 0x7f) << offset;
            if((b & 0x80) == 0)
            {
                chunkSize = result;
                if(Log.TRACE && chunkSize > 0)
                    Log.trace("kryo", (new StringBuilder()).append("Read chunk: ").append(chunkSize).toString());
                return true;
            }
        }
        catch(IOException ex)
        {
            throw new KryoException("Unable to read chunk size.", ex);
        }
        offset += 7;
          goto _L1
        throw new KryoException("Unable to read chunk size: malformed integer");
    }

    public void nextChunk()
    {
        position = limit;
        if(chunkSize == -1)
            readChunkSize();
        while(chunkSize > 0) 
            skip(chunkSize);
        chunkSize = -1;
        if(Log.TRACE)
            Log.trace("kryo", "Next chunk.");
    }

    private int chunkSize;
}
