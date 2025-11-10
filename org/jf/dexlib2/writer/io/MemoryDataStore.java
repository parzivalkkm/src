// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryDataStore.java

package org.jf.dexlib2.writer.io;

import java.io.*;
import java.util.Arrays;

// Referenced classes of package org.jf.dexlib2.writer.io:
//            DexDataStore

public class MemoryDataStore
    implements DexDataStore
{

    public MemoryDataStore()
    {
        this(0);
    }

    public MemoryDataStore(int initialCapacity)
    {
        size = 0;
        buf = new byte[initialCapacity];
    }

    public byte[] getBuffer()
    {
        return buf;
    }

    public int getSize()
    {
        return size;
    }

    public byte[] getData()
    {
        return Arrays.copyOf(buf, size);
    }

    public OutputStream outputAt(final int offset)
    {
        if(offset < 0)
            throw new IllegalArgumentException();
        else
            return new OutputStream() {

                public void write(int b)
                    throws IOException
                {
                    growBufferIfNeeded(position + 1);
                    buf[position++] = (byte)b;
                }

                public void write(byte b[])
                    throws IOException
                {
                    growBufferIfNeeded(position + b.length);
                    System.arraycopy(b, 0, buf, position, b.length);
                    position += b.length;
                }

                public void write(byte b[], int off, int len)
                    throws IOException
                {
                    growBufferIfNeeded(position + len);
                    System.arraycopy(b, off, buf, position, len);
                    position += len;
                }

                private int position;
                final int val$offset;
                final MemoryDataStore this$0;

            
            {
                this.this$0 = MemoryDataStore.this;
                offset = i;
                super();
                position = offset;
            }
            }
;
    }

    private void growBufferIfNeeded(int minSize)
    {
        if(minSize > size)
        {
            if(minSize > buf.length)
            {
                int newSize = getNewBufferSize(buf.length, minSize);
                if(newSize < minSize)
                    throw new IndexOutOfBoundsException();
                buf = Arrays.copyOf(buf, newSize);
            }
            size = minSize;
        }
    }

    protected int getNewBufferSize(int currentSize, int newMinSize)
    {
        int MIN_GROWTH_STEP = 0x40000;
        return Math.max(newMinSize + (newMinSize >> 2), currentSize + 0x40000);
    }

    public InputStream readAt(final int offset)
    {
        if(offset < 0)
            throw new IllegalArgumentException();
        else
            return new InputStream() {

                public int read()
                    throws IOException
                {
                    if(position >= size)
                        return -1;
                    else
                        return buf[position++];
                }

                public int read(byte b[])
                    throws IOException
                {
                    int readLength = Math.min(b.length, size - position);
                    if(readLength <= 0)
                    {
                        return position < size ? 0 : -1;
                    } else
                    {
                        System.arraycopy(buf, position, b, 0, readLength);
                        position += readLength;
                        return readLength;
                    }
                }

                public int read(byte b[], int off, int len)
                    throws IOException
                {
                    int readLength = Math.min(len, size - position);
                    if(readLength <= 0)
                    {
                        return position < size ? 0 : -1;
                    } else
                    {
                        System.arraycopy(buf, position, b, off, readLength);
                        position += readLength;
                        return readLength;
                    }
                }

                public long skip(long n)
                    throws IOException
                {
                    int skipLength = (int)Math.max(0L, Math.min(n, size - position));
                    position += skipLength;
                    return (long)skipLength;
                }

                public int available()
                    throws IOException
                {
                    return Math.max(0, size - position);
                }

                public void mark(int i)
                {
                    mark = position;
                }

                public void reset()
                    throws IOException
                {
                    position = mark;
                }

                public boolean markSupported()
                {
                    return true;
                }

                private int position;
                private int mark;
                final int val$offset;
                final MemoryDataStore this$0;

            
            {
                this.this$0 = MemoryDataStore.this;
                offset = i;
                super();
                position = offset;
                mark = offset;
            }
            }
;
    }

    public void close()
        throws IOException
    {
    }

    private byte buf[];
    private int size;



}
