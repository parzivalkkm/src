// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractByteArrayOutputStream.java

package org.apache.commons.io.output;

import java.io.*;
import java.nio.charset.Charset;
import java.util.*;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.ClosedInputStream;

public abstract class AbstractByteArrayOutputStream extends OutputStream
{
    protected static interface InputStreamConstructor
    {

        public abstract InputStream construct(byte abyte0[], int i, int j);
    }


    public AbstractByteArrayOutputStream()
    {
        reuseBuffers = true;
    }

    protected void needNewBuffer(int newcount)
    {
        if(currentBufferIndex < buffers.size() - 1)
        {
            filledBufferSum += currentBuffer.length;
            currentBufferIndex++;
            currentBuffer = (byte[])buffers.get(currentBufferIndex);
        } else
        {
            int newBufferSize;
            if(currentBuffer == null)
            {
                newBufferSize = newcount;
                filledBufferSum = 0;
            } else
            {
                newBufferSize = Math.max(currentBuffer.length << 1, newcount - filledBufferSum);
                filledBufferSum += currentBuffer.length;
            }
            currentBufferIndex++;
            currentBuffer = new byte[newBufferSize];
            buffers.add(currentBuffer);
        }
    }

    public abstract void write(byte abyte0[], int i, int j);

    protected void writeImpl(byte b[], int off, int len)
    {
        int newcount = count + len;
        int remaining = len;
        int inBufferPos = count - filledBufferSum;
        do
        {
            if(remaining <= 0)
                break;
            int part = Math.min(remaining, currentBuffer.length - inBufferPos);
            System.arraycopy(b, (off + len) - remaining, currentBuffer, inBufferPos, part);
            remaining -= part;
            if(remaining > 0)
            {
                needNewBuffer(newcount);
                inBufferPos = 0;
            }
        } while(true);
        count = newcount;
    }

    public abstract void write(int i);

    protected void writeImpl(int b)
    {
        int inBufferPos = count - filledBufferSum;
        if(inBufferPos == currentBuffer.length)
        {
            needNewBuffer(count + 1);
            inBufferPos = 0;
        }
        currentBuffer[inBufferPos] = (byte)b;
        count++;
    }

    public abstract int write(InputStream inputstream)
        throws IOException;

    protected int writeImpl(InputStream in)
        throws IOException
    {
        int readCount = 0;
        int inBufferPos = count - filledBufferSum;
        for(int n = in.read(currentBuffer, inBufferPos, currentBuffer.length - inBufferPos); n != -1; n = in.read(currentBuffer, inBufferPos, currentBuffer.length - inBufferPos))
        {
            readCount += n;
            inBufferPos += n;
            count += n;
            if(inBufferPos == currentBuffer.length)
            {
                needNewBuffer(currentBuffer.length);
                inBufferPos = 0;
            }
        }

        return readCount;
    }

    public abstract int size();

    public void close()
        throws IOException
    {
    }

    public abstract void reset();

    protected void resetImpl()
    {
        count = 0;
        filledBufferSum = 0;
        currentBufferIndex = 0;
        if(reuseBuffers)
        {
            currentBuffer = (byte[])buffers.get(currentBufferIndex);
        } else
        {
            currentBuffer = null;
            int size = ((byte[])buffers.get(0)).length;
            buffers.clear();
            needNewBuffer(size);
            reuseBuffers = true;
        }
    }

    public abstract void writeTo(OutputStream outputstream)
        throws IOException;

    protected void writeToImpl(OutputStream out)
        throws IOException
    {
        int remaining = count;
        Iterator iterator = buffers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            byte buf[] = (byte[])iterator.next();
            int c = Math.min(buf.length, remaining);
            out.write(buf, 0, c);
            remaining -= c;
        } while(remaining != 0);
    }

    public abstract InputStream toInputStream();

    protected InputStream toInputStream(InputStreamConstructor isConstructor)
    {
        int remaining = count;
        if(remaining == 0)
            return ClosedInputStream.CLOSED_INPUT_STREAM;
        List list = new ArrayList(buffers.size());
        Iterator iterator = buffers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            byte buf[] = (byte[])iterator.next();
            int c = Math.min(buf.length, remaining);
            list.add(isConstructor.construct(buf, 0, c));
            remaining -= c;
        } while(remaining != 0);
        reuseBuffers = false;
        return new SequenceInputStream(Collections.enumeration(list));
    }

    public abstract byte[] toByteArray();

    protected byte[] toByteArrayImpl()
    {
        int remaining = count;
        if(remaining == 0)
            return EMPTY_BYTE_ARRAY;
        byte newbuf[] = new byte[remaining];
        int pos = 0;
        Iterator iterator = buffers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            byte buf[] = (byte[])iterator.next();
            int c = Math.min(buf.length, remaining);
            System.arraycopy(buf, 0, newbuf, pos, c);
            pos += c;
            remaining -= c;
        } while(remaining != 0);
        return newbuf;
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public String toString()
    {
        return new String(toByteArray(), Charset.defaultCharset());
    }

    public String toString(String enc)
        throws UnsupportedEncodingException
    {
        return new String(toByteArray(), enc);
    }

    public String toString(Charset charset)
    {
        return new String(toByteArray(), charset);
    }

    static final int DEFAULT_SIZE = 1024;
    private static final byte EMPTY_BYTE_ARRAY[] = new byte[0];
    private final List buffers = new ArrayList();
    private int currentBufferIndex;
    private int filledBufferSum;
    private byte currentBuffer[];
    protected int count;
    private boolean reuseBuffers;

}
