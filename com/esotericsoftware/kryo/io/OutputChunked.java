// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutputChunked.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package com.esotericsoftware.kryo.io:
//            Output

public class OutputChunked extends Output
{

    public OutputChunked()
    {
    }

    public OutputChunked(int bufferSize)
    {
        super(bufferSize);
    }

    public OutputChunked(OutputStream outputStream)
    {
        super(outputStream);
    }

    public OutputChunked(OutputStream outputStream, int bufferSize)
    {
        super(outputStream, bufferSize);
    }

    public void flush()
        throws KryoException
    {
        if(position() > 0)
            try
            {
                writeChunkSize();
                super.flush();
            }
            catch(IOException ex)
            {
                throw new KryoException(ex);
            }
        else
            super.flush();
    }

    private void writeChunkSize()
        throws IOException
    {
        int size = position();
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write chunk: ").append(size).append(Util.pos(size)).toString());
        OutputStream outputStream = getOutputStream();
        if((size & 0xffffff80) == 0)
        {
            outputStream.write(size);
            return;
        }
        outputStream.write(size & 0x7f | 0x80);
        size >>>= 7;
        if((size & 0xffffff80) == 0)
        {
            outputStream.write(size);
            return;
        }
        outputStream.write(size & 0x7f | 0x80);
        size >>>= 7;
        if((size & 0xffffff80) == 0)
        {
            outputStream.write(size);
            return;
        }
        outputStream.write(size & 0x7f | 0x80);
        size >>>= 7;
        if((size & 0xffffff80) == 0)
        {
            outputStream.write(size);
            return;
        } else
        {
            outputStream.write(size & 0x7f | 0x80);
            size >>>= 7;
            outputStream.write(size);
            return;
        }
    }

    public void endChunk()
    {
        flush();
        if(Log.TRACE)
            Log.trace("kryo", "End chunk.");
        try
        {
            getOutputStream().write(0);
        }
        catch(IOException ex)
        {
            throw new KryoException(ex);
        }
    }
}
