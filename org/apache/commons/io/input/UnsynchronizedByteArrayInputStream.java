// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsynchronizedByteArrayInputStream.java

package org.apache.commons.io.input;

import java.io.InputStream;
import java.util.Objects;

public class UnsynchronizedByteArrayInputStream extends InputStream
{

    public UnsynchronizedByteArrayInputStream(byte data[])
    {
        Objects.requireNonNull(data);
        this.data = data;
        offset = 0;
        eod = data.length;
        markedOffset = offset;
    }

    public UnsynchronizedByteArrayInputStream(byte data[], int offset)
    {
        Objects.requireNonNull(data);
        if(offset < 0)
        {
            throw new IllegalArgumentException("offset cannot be negative");
        } else
        {
            this.data = data;
            this.offset = Math.min(offset, data.length <= 0 ? offset : data.length);
            eod = data.length;
            markedOffset = this.offset;
            return;
        }
    }

    public UnsynchronizedByteArrayInputStream(byte data[], int offset, int length)
    {
        Objects.requireNonNull(data);
        if(offset < 0)
            throw new IllegalArgumentException("offset cannot be negative");
        if(length < 0)
        {
            throw new IllegalArgumentException("length cannot be negative");
        } else
        {
            this.data = data;
            this.offset = Math.min(offset, data.length <= 0 ? offset : data.length);
            eod = Math.min(this.offset + length, data.length);
            markedOffset = this.offset;
            return;
        }
    }

    public int available()
    {
        return offset >= eod ? 0 : eod - offset;
    }

    public int read()
    {
        return offset >= eod ? -1 : data[offset++] & 0xff;
    }

    public int read(byte b[])
    {
        Objects.requireNonNull(b);
        return read(b, 0, b.length);
    }

    public int read(byte b[], int off, int len)
    {
        Objects.requireNonNull(b);
        if(off < 0 || len < 0 || off + len > b.length)
            throw new IndexOutOfBoundsException();
        if(offset >= eod)
            return -1;
        int actualLen = eod - offset;
        if(len < actualLen)
            actualLen = len;
        if(actualLen <= 0)
        {
            return 0;
        } else
        {
            System.arraycopy(data, offset, b, off, actualLen);
            offset += actualLen;
            return actualLen;
        }
    }

    public long skip(long n)
    {
        if(n < 0L)
            throw new IllegalArgumentException("Skipping backward is not supported");
        long actualSkip = eod - offset;
        if(n < actualSkip)
            actualSkip = n;
        offset += actualSkip;
        return actualSkip;
    }

    public boolean markSupported()
    {
        return true;
    }

    public void mark(int readlimit)
    {
        markedOffset = offset;
    }

    public void reset()
    {
        offset = markedOffset;
    }

    public static final int END_OF_STREAM = -1;
    private final byte data[];
    private final int eod;
    private int offset;
    private int markedOffset;
}
